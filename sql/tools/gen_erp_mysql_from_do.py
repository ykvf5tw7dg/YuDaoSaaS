# -*- coding: utf-8 -*-
"""
从 yudao-module-erp 的 *DO.java 逆向生成 MySQL CREATE TABLE IF NOT EXISTS（含 tenant_id）。
仅供本地/开源环境初始化；列类型为近似映射。
"""
from __future__ import annotations

import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
DO_GLOB = ROOT / "yudao-module-erp" / "src" / "main" / "java" / "cn" / "iocoder" / "yudao" / "module" / "erp" / "dal" / "dataobject"

TABLE_RE = re.compile(
    r'@TableName\(\s*(?:value\s*=\s*)?["\']([^"\']+)["\']'
)
FIELD_RE = re.compile(r"^\s*private\s+(?!static)([\w.<>,\s]+?)\s+(\w+)\s*;\s*$")

def camel_to_under(name: str) -> str:
    s = re.sub(r"([A-Z])", r"_\1", name).lower().lstrip("_")
    return s


def java_type_to_sql(java_t: str, col: str) -> str:
    t = java_t.strip()
    if "<" in t:
        t = t.split("<", 1)[0].strip()
    if t in ("Long",):
        return "bigint"
    if t in ("Integer",):
        return "int"
    if t in ("Boolean",):
        return "bit(1)"
    if t in ("String",):
        if col in ("remark", "fileUrl", "orderNo", "content", "address", "bankAddress"):
            return "varchar(1024)"
        return "varchar(500)"
    if t in ("BigDecimal",):
        return "decimal(24, 6)"
    if t in ("LocalDateTime",):
        return "datetime"
    if t in ("LocalDate",):
        return "date"
    return "text"


def quote_col(c: str) -> str:
    return f"`{c}`"


def parse_table_name(text: str) -> str | None:
    m = TABLE_RE.search(text)
    return m.group(1) if m else None


def parse_fields(text: str) -> list[tuple[str, str]]:
    fields = []
    for line in text.splitlines():
        m = FIELD_RE.match(line)
        if not m:
            continue
        java_t, name = m.group(1), m.group(2)
        if "<" in java_t or java_t.strip().startswith("List"):
            continue
        fields.append((name, java_type_to_sql(java_t, name)))
    return fields


def emit_table(table: str, rows: list[tuple[str, str]]) -> str:
    lines = [
        f"CREATE TABLE IF NOT EXISTS `{table}` (",
    ]
    id_sql = "bigint NOT NULL AUTO_INCREMENT COMMENT '编号'"
    by_java = dict(rows)
    if "id" not in by_java:
        lines.append(f"  `id` {id_sql},")
    else:
        lines.append(f"  `id` {id_sql},")
    for java_name, sql_t in rows:
        if java_name == "id":
            continue
        col = camel_to_under(java_name)
        qc = quote_col(col)
        lines.append(f"  {qc} {sql_t} NULL DEFAULT NULL COMMENT '{java_name}',")
    lines.append(
        "  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',"
    )
    lines.append(
        "  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',"
    )
    lines.append(
        "  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',"
    )
    lines.append(
        "  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',"
    )
    lines.append("  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',")
    lines.append(
        "  `tenant_id` bigint NOT NULL DEFAULT 1 COMMENT '租户编号',"
    )
    lines.append("  PRIMARY KEY (`id`) USING BTREE")
    lines.append(f") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ERP {table}';")
    return "\n".join(lines)


def main() -> int:
    files = sorted(DO_GLOB.rglob("*DO.java"))
    if not files:
        print("No DO files under", DO_GLOB, file=sys.stderr)
        return 1

    chunks: list[str] = [
        "/*",
        "  ERP 模块表结构：由 sql/tools/gen_erp_mysql_from_do.py 从 DO 逆向生成。",
        "  在已导入 ruoyi-vue-pro.sql 的库上执行；菜单与字典见主脚本。",
        "  使用 CREATE TABLE IF NOT EXISTS；含 tenant_id（与 TenantBaseDO / 多租户插件一致）。",
        "  官方完整脚本见文档：https://doc.iocoder.cn/erp/build/",
        "*/",
        "",
        "SET NAMES utf8mb4;",
        "SET FOREIGN_KEY_CHECKS = 0;",
        "",
    ]

    for fp in files:
        text = fp.read_text(encoding="utf-8")
        table = parse_table_name(text)
        if not table:
            continue
        fields = parse_fields(text)
        if not fields:
            continue
        chunks.append(f"-- ----------------------------\n-- {table}\n-- ----------------------------")
        chunks.append(emit_table(table, fields))
        chunks.append("")

    chunks.append("SET FOREIGN_KEY_CHECKS = 1;\n")

    out = ROOT / "sql" / "mysql" / "erp.sql"
    out.write_text("\n".join(chunks), encoding="utf-8")
    print("Wrote", out, "tables", len([c for c in chunks if c.startswith("CREATE TABLE")]))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
