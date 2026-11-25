package neatlogic.framework.rdm.app;

import neatlogic.framework.rdm.dto.AppStatusVo;

import java.util.Collection;
import java.util.Map;

/** 为已经校验项目访问权限的业务场景提供一次查询内的有效状态映射。 */
public interface RdmFlowStatusMapping {
    /** 读取指定项目应用的映射，状态集合须来自该应用。 */
    Map<Long, RdmFlowStatus> resolve(Long projectId, Long workItemAppId, Collection<AppStatusVo> statuses);
}
