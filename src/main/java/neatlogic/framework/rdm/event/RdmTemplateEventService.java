package neatlogic.framework.rdm.event;

import com.alibaba.fastjson.JSONObject;
import neatlogic.framework.rdm.dto.AppVo;

/** 商业模块提供的模板事件适配契约，公共模块不解析插件配置。 */
public interface RdmTemplateEventService {
    /** 按模板草稿校验引用，标记需要项目管理员补齐的规则。 */
    void validate(String appType, JSONObject config);

    /** 从项目提取规则树，将项目资源转换为模板引用。 */
    void exportEvents(AppVo app, JSONObject config);

    /** 应用属性和状态写入后，创建独立的项目规则树。 */
    void importEvents(AppVo app, JSONObject config);
    /** 按顶层插件预览或执行同步，未提供同步能力的旧实现不能忽略用户的事件选择。 */
    default void syncEvents(AppVo app, JSONObject templateConfig, JSONObject finalConfig, JSONObject plan, boolean execute) {
        throw new neatlogic.framework.rdm.exception.event.RdmEventCapabilityUnavailableException();
    }
}
