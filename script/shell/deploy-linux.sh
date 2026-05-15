#!/usr/bin/env bash
set -euo pipefail

REPO_DIR="${REPO_DIR:-/home/phams/code}"
BRANCH="${BRANCH:-dev}"
DEPLOY_ROOT="${DEPLOY_ROOT:-/home/phams/deploy/release}"
FRONTEND_MODE="${FRONTEND_MODE:-dev}"
BACKEND_PROFILE="${BACKEND_PROFILE:-dev}"
KEEP_BACKUPS="${KEEP_BACKUPS:-10}"
SKIP_FRONTEND="${SKIP_FRONTEND:-0}"
SKIP_BACKEND="${SKIP_BACKEND:-0}"
RESTART_BACKEND="${RESTART_BACKEND:-1}"
JAVA_CMD="${JAVA_CMD:-java}"
DEPLOY_TARGET="${DEPLOY_TARGET:-all}" # all|frontend|backend

timestamp="$(date +%Y%m%d-%H%M%S)"
release_dir="$DEPLOY_ROOT/releases/$timestamp"
current_dir="$DEPLOY_ROOT/current"
backup_dir="$DEPLOY_ROOT/backups"
frontend_live="$current_dir/frontend"
backend_live="$current_dir/backend"
repo_frontend="$REPO_DIR/yudao-ui/yudao-ui-admin-vue3"
repo_backend="$REPO_DIR/yudao-server"

log() { echo "[$(date +'%F %T')] $*"; }

ensure_dir() { mkdir -p "$1"; }

sync_repo() {
  log "sync repo branch=$BRANCH"
  git -C "$REPO_DIR" fetch origin "$BRANCH"
  git -C "$REPO_DIR" checkout "$BRANCH"
  git -C "$REPO_DIR" pull --ff-only origin "$BRANCH"
}

build_frontend() {
  log "build frontend mode=$FRONTEND_MODE"
  (cd "$repo_frontend" && pnpm install --frozen-lockfile && pnpm "build:$FRONTEND_MODE")
  ensure_dir "$release_dir/frontend"
  cp -a "$repo_frontend/dist/." "$release_dir/frontend/"
}

build_backend() {
  log "build backend"
  (cd "$REPO_DIR" && mvn -T 1C -DskipTests clean package)
  ensure_dir "$release_dir/backend"
  cp -f "$repo_backend/target/yudao-server.jar" "$release_dir/backend/yudao-server.jar"
}

backup_current() {
  ensure_dir "$backup_dir"
  local meta="$backup_dir/links-$timestamp.txt"
  {
    echo "timestamp=$timestamp"
    echo "branch=$BRANCH"
    echo "frontend_target=$(readlink -f "$frontend_live" 2>/dev/null || true)"
    echo "backend_target=$(readlink -f "$backend_live" 2>/dev/null || true)"
  } > "$meta"
}

switch_link() {
  local link_path="$1"
  local target_path="$2"
  ln -sfn "$target_path" "$link_path"
}

stop_backend() {
  local pid_file="$backend_live/run.pid"
  if [[ -f "$pid_file" ]]; then
    local pid
    pid="$(cat "$pid_file")"
    if [[ -n "${pid:-}" ]] && kill -0 "$pid" 2>/dev/null; then
      log "stop backend pid=$pid"
      kill -15 "$pid"
      for _ in $(seq 1 120); do
        if ! kill -0 "$pid" 2>/dev/null; then
          break
        fi
        sleep 1
      done
      kill -9 "$pid" 2>/dev/null || true
    fi
  fi
}

start_backend() {
  local jar="$backend_live/yudao-server.jar"
  local log_file="$backend_live/nohup.out"
  log "start backend profile=$BACKEND_PROFILE"
  mkdir -p "$backend_live"
  nohup "$JAVA_CMD" -server -jar "$jar" --spring.profiles.active="$BACKEND_PROFILE" > "$log_file" 2>&1 &
  echo $! > "$backend_live/run.pid"
  sleep 3
}

health_check() {
  local url="${HEALTH_URL:-http://127.0.0.1:48080/actuator/health/}"
  log "health check url=$url"
  for _ in $(seq 1 120); do
    if curl -fsS --max-time 10 "$url" >/dev/null; then
      return 0
    fi
    sleep 1
  done
  return 1
}

cleanup_backups() {
  local count
  count="$(find "$backup_dir" -maxdepth 1 -type f -name 'links-*.txt' | wc -l | tr -d ' ')"
  if [[ "$count" -gt "$KEEP_BACKUPS" ]]; then
    find "$backup_dir" -maxdepth 1 -type f -name 'links-*.txt' | sort | head -n "$((count - KEEP_BACKUPS))" | xargs -r rm -f
  fi
}

main() {
  case "$DEPLOY_TARGET" in
    all)
      SKIP_FRONTEND=0
      SKIP_BACKEND=0
      ;;
    frontend)
      SKIP_FRONTEND=0
      SKIP_BACKEND=1
      ;;
    backend)
      SKIP_FRONTEND=1
      SKIP_BACKEND=0
      ;;
    *)
      echo "invalid DEPLOY_TARGET=$DEPLOY_TARGET, expected: all|frontend|backend"
      exit 1
      ;;
  esac

  ensure_dir "$DEPLOY_ROOT"
  ensure_dir "$DEPLOY_ROOT/releases"
  ensure_dir "$current_dir"

  sync_repo
  backup_current

  if [[ "$SKIP_FRONTEND" != "1" ]]; then
    build_frontend
    switch_link "$frontend_live" "$release_dir/frontend"
  fi

  if [[ "$SKIP_BACKEND" != "1" ]]; then
    build_backend
    stop_backend
    switch_link "$backend_live" "$release_dir/backend"
    start_backend
    health_check || { log "backend health failed"; exit 1; }
  fi

  cleanup_backups
  log "deploy done release=$release_dir branch=$BRANCH"
}

main "$@"
