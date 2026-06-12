package cn.iocoder.yudao.module.system.dal.typehandler;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 兼容目标库 sys_menu.menu_type 的 M/C/F 与芋道代码中的 1/2/3。
 */
public class MenuTypeHandler extends BaseTypeHandler<Integer> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, Integer parameter, JdbcType jdbcType)
            throws SQLException {
        ps.setString(i, switch (parameter) {
            case 1 -> "M";
            case 2 -> "C";
            case 3 -> "F";
            default -> String.valueOf(parameter);
        });
    }

    @Override
    public Integer getNullableResult(ResultSet rs, String columnName) throws SQLException {
        return parse(rs.getString(columnName));
    }

    @Override
    public Integer getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        return parse(rs.getString(columnIndex));
    }

    @Override
    public Integer getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        return parse(cs.getString(columnIndex));
    }

    private Integer parse(String value) {
        if (value == null) {
            return null;
        }
        return switch (value) {
            case "M" -> 1;
            case "C" -> 2;
            case "F", "B" -> 3;
            default -> Integer.valueOf(value);
        };
    }

}
