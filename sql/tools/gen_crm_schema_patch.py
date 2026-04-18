# -*- coding: utf-8 -*-
"""从 sql/mysql/crm.sql 解析 CREATE TABLE，生成列/索引补齐用的 CALL 语句（stdout）。"""
import re
import sys
from pathlib import Path


def parse_create_tables(sql_text: str):
    pattern = re.compile(
        r"CREATE TABLE IF NOT EXISTS `(\w+)`\s*\((.*?)\)\s*ENGINE\s*=",
        re.DOTALL | re.IGNORECASE,
    )
    for m in pattern.finditer(sql_text):
        table = m.group(1)
        inner = m.group(2)
        columns = []
        keys = []
        for raw in inner.split("\n"):
            line = raw.strip()
            if not line or line.startswith("--"):
                continue
            line = line.rstrip(",").strip()
            if line.startswith("PRIMARY KEY"):
                continue
            if line.startswith("KEY "):
                km = re.match(
                    r"KEY\s+`([^`]+)`\s*\(([^)]+)\)\s*(?:USING\s+\w+)?",
                    line,
                    re.IGNORECASE,
                )
                if km:
                    keys.append((km.group(1), km.group(2).strip()))
                continue
            if line.startswith("`"):
                cm = re.match(r"`([^`]+)`\s+(.+)", line)
                if cm:
                    coldef = cm.group(2).strip()
                    columns.append((cm.group(1), coldef))
        yield table, columns, keys


def escape_call_string(s: str) -> str:
    return s.replace("\\", "\\\\").replace("'", "''")


def main():
    root = Path(__file__).resolve().parents[1]
    crm_sql = root / "mysql" / "crm.sql"
    text = crm_sql.read_text(encoding="utf-8")
    calls_cols = []
    calls_idx = []
    for table, columns, keys in parse_create_tables(text):
        for col, coldef in columns:
            frag = escape_call_string(coldef)
            calls_cols.append(
                f"CALL crm_add_column_if_missing('{table}', '{col}', '{frag}');"
            )
        for idx_name, idx_cols in keys:
            frag = escape_call_string(f"({idx_cols})")
            calls_idx.append(
                f"CALL crm_add_index_if_missing('{table}', '{idx_name}', '{frag}');"
            )
    print("-- 以下由 sql/tools/gen_crm_schema_patch.py 根据 crm.sql 自动生成，勿手改")
    for line in calls_cols:
        print(line)
    for line in calls_idx:
        print(line)


if __name__ == "__main__":
    main()
