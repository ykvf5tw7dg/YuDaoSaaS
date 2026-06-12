package cn.iocoder.yudao.module.system.dal.typehandler;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 兼容目标库 1=启用、0=禁用 与芋道代码中的 0=启用、1=禁用。
 */
public class TargetEnableStatusHandler extends BaseTypeHandler<Integer> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, Integer parameter, JdbcType jdbcType)
            throws SQLException {
        ps.setInt(i, parameter == 0 ? 0 : 1);
    }

    @Override
    public Integer getNullableResult(ResultSet rs, String columnName) throws SQLException {
        return parse(rs.getObject(columnName));
    }

    @Override
    public Integer getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        return parse(rs.getObject(columnIndex));
    }

    @Override
    public Integer getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        return parse(cs.getObject(columnIndex));
    }

    private Integer parse(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Boolean boolValue) {
            return boolValue ? 1 : 0;
        }
        String statusValue = String.valueOf(value);
        if ("true".equalsIgnoreCase(statusValue)) {
            return 1;
        }
        if ("false".equalsIgnoreCase(statusValue)) {
            return 0;
        }
        int status = Integer.parseInt(statusValue);
        return status == 1 ? 1 : 0;
    }

}
