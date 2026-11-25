package neatlogic.framework.rdm.app;

import neatlogic.framework.rdm.dto.AppStatusVo;

/** 价值流统计使用的状态归类，与工作流流转规则独立。 */
public enum RdmFlowStatus {
    PENDING("pending"), ACTIVE("active"), DELIVERED("delivered");

    private final String code;

    RdmFlowStatus(String code) {
        this.code = code;
    }

    /** 返回接口和配置使用的值。 */
    public String getCode() {
        return code;
    }

    /** 返回项目定义的默认分类，结束标记优先。 */
    public static RdmFlowStatus fromProjectStatus(AppStatusVo status) {
        if (Integer.valueOf(1).equals(status.getIsEnd())) {
            return DELIVERED;
        }
        if (Integer.valueOf(1).equals(status.getIsStart())) {
            return PENDING;
        }
        return ACTIVE;
    }

    /** 只接受定义的覆写值。 */
    public static RdmFlowStatus fromCode(String code) {
        for (RdmFlowStatus status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        return null;
    }
}
