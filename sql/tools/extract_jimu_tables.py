# -*- coding: utf-8 -*-
"""
从 JimuReport 官方 db/jimureport.mysql5.7.create.sql 全量 dump 中提取
积木报表/仪表盘相关表（jimu_* / onl_* / jimubi_*）的 CREATE TABLE，
生成仅结构、CREATE TABLE IF NOT EXISTS 的脚本，便于与 ruoyi-vue-pro 同库部署。
用法：
  curl.exe -L .../jimureport.mysql5.7.create.sql -o sql/mysql/jimureport.mysql5.7.create.full.sql
  python sql/tools/extract_jimu_tables.py sql/mysql/jimureport.mysql5.7.create.full.sql
"""
import re
import sys
from pathlib import Path

PREFIXES = ("jimu_", "onl_", "jimubi_")


def main():
    dump_path = Path(sys.argv[1]) if len(sys.argv) > 1 else None
    if not dump_path or not dump_path.is_file():
        print("Usage: python extract_jimu_tables.py <path-to-jimureport.mysql5.7.create.full.sql>", file=sys.stderr)
        sys.exit(1)
    text = dump_path.read_text(encoding="utf-8", errors="replace")
    # 非贪婪匹配表体，结尾 ENGINE=InnoDB ... ;
    pattern = re.compile(
        r"CREATE TABLE `((?:" + "|".join(re.escape(p) for p in PREFIXES) + r")[^`]+)`\s*(\(.*?\))\s*ENGINE=InnoDB[^;]*;",
        re.DOTALL | re.IGNORECASE,
    )
    found = []
    for m in pattern.finditer(text):
        tname = m.group(1)
        body = m.group(2)  # 含外层括号
        # 统一表选项为 utf8mb4_unicode_ci，避免 dump 里 utf8 / utf8mb4 混用
        stmt = (
            f"CREATE TABLE IF NOT EXISTS `{tname}` {body} "
            f"ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC;"
        )
        found.append((tname.lower(), stmt))
    found.sort(key=lambda x: x[0])
    out_path = Path(__file__).resolve().parents[1] / "mysql" / "jimureport.mysql.create.sql"
    lines = [
        "/* 积木报表 + 积木 BI 表结构（由官方 jimureport.mysql5.7.create.sql 提取，仅 CREATE IF NOT EXISTS） */",
        "/* 来源: https://github.com/jeecgboot/jimureport/tree/master/db */",
        "SET NAMES utf8mb4;",
        "SET FOREIGN_KEY_CHECKS = 0;",
        "",
    ]
    for _, stmt in found:
        lines.append(stmt)
        lines.append("")
    lines.append("SET FOREIGN_KEY_CHECKS = 1;")
    out_path.write_text("\n".join(lines), encoding="utf-8")
    print("OK:", out_path)
    print("tables:", len(found))


if __name__ == "__main__":
    main()
