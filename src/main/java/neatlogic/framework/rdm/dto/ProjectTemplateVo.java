/*
 *
 * Copyright (C) 2025  TechSure Co., Ltd.  All Rights Reserved.
 * This file is part of the NeatLogic software.
 * Licensed under the NeatLogic Sustainable Use License (NSUL), Version 4.x – 2025.
 * You may use this file only in compliance with the License.
 * See the LICENSE file distributed with this work for the full license text.
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 */

package neatlogic.framework.rdm.dto;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import neatlogic.framework.common.constvalue.ApiParamType;
import neatlogic.framework.rdm.enums.core.AppTypeManager;
import neatlogic.framework.restful.annotation.EntityField;
import neatlogic.framework.util.SnowflakeUtil;
import org.apache.commons.collections4.CollectionUtils;

import java.util.List;

public class ProjectTemplateVo {
    @EntityField(name = "id", type = ApiParamType.LONG)
    private Long id;
    @EntityField(name = "common.name", type = ApiParamType.STRING)
    private String name;
    @EntityField(name = "common.isactive", type = ApiParamType.INTEGER)
    private Integer isActive;
    @EntityField(name = "nfrd.projecttemplatevo.entityfield.name.apptypelist", type = ApiParamType.JSONARRAY)
    private List<ProjectTemplateAppTypeVo> appTypeList;

    @EntityField(name = "common.config", type = ApiParamType.JSONOBJECT)
    private JSONObject config;

    /** 旧模板没有项目级扩展配置，读取时提供空对象。 */
    public JSONObject getConfig() {
        if (config == null) {
            config = new JSONObject();
        }
        return config;
    }

    public void setConfig(JSONObject config) {
        this.config = config;
    }

    /** 没有配置时保持数据库空值，避免旧模板被无意义地改写。 */
    @JSONField(serialize = false)
    public String getConfigStr() {
        if (config == null || config.isEmpty()) {
            return null;
        }
        return config.toJSONString();
    }

    /** 仅供数据库映射使用，接口使用结构化的 config。 */
    @JSONField(deserialize = false)
    public void setConfigStr(String configStr) {
        this.config = JSONObject.parseObject(configStr);
    }

    public Long getId() {
        if (id == null) {
            id = SnowflakeUtil.uniqueLong();
        }
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getIsActive() {
        return isActive;
    }

    public void setIsActive(Integer isActive) {
        this.isActive = isActive;
    }

    /** 持久化时保留未安装模块的应用，禁止接口直接读写未过滤的列表。 */
    @JSONField(serialize = false, deserialize = false)
    public List<ProjectTemplateAppTypeVo> getStoredApps() {
        return appTypeList;
    }

    public void setStoredApps(List<ProjectTemplateAppTypeVo> storedApps) {
        this.appTypeList = storedApps;
    }

    public List<ProjectTemplateAppTypeVo> getAppTypeList() {
        if (CollectionUtils.isNotEmpty(appTypeList)) {
            appTypeList.removeIf(d -> !AppTypeManager.isContain(d.getAppType()));
        }
        return appTypeList;
    }

    public void setAppTypeList(List<ProjectTemplateAppTypeVo> appTypeList) {
        this.appTypeList = appTypeList;
    }
}
