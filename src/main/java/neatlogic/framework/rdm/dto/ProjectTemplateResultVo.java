package neatlogic.framework.rdm.dto;

import com.alibaba.fastjson.annotation.JSONField;
import java.util.List;

/** 记录本次复制的实际结果，供调用者提示商业事件是否跳过。 */
public class ProjectTemplateResultVo {
    private final Long id;
    private final boolean eventsSkipped;
    private final List<AppVo> apps;

    /** 只使用已经创建的项目或模板标识。 */
    public ProjectTemplateResultVo(Long id, boolean eventsSkipped, List<AppVo> apps) {
        this.id = id;
        this.eventsSkipped = eventsSkipped;
        this.apps = apps;
    }

    public Long getId() { return id; }
    public boolean isEventsSkipped() { return eventsSkipped; }

    /** 应用列表仅供后续建表使用，不对客户端暴露。 */
    @JSONField(serialize = false)
    public List<AppVo> getApps() { return apps; }
}
