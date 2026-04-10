package com.mda.staffsystem.dto;

public class PageDTO {

    private Integer pageId;
    private Integer pageModule;
    private String mappingPath;
    private String pageSources;
    private String titlePage;
    private Integer status;

    public Integer getPageId() {
        return pageId;
    }
    public void setPageId(Integer pageId) {
        this.pageId = pageId;
    }
    public Integer getPageModule() {
        return pageModule;
    }
    public void setPageModule(Integer pageModule) {
        this.pageModule = pageModule;
    }
    public String getMappingPath() {
        return mappingPath;
    }
    public void setMappingPath(String mappingPath) {
        this.mappingPath = mappingPath;
    }
    public String getPageSources() {
        return pageSources;
    }
    public void setPageSources(String pageSources) {
        this.pageSources = pageSources;
    }
    public String getTitlePage() {
        return titlePage;
    }
    public void setTitlePage(String titlePage) {
        this.titlePage = titlePage;
    }
    public Integer getStatus() {
        return status;
    }
    public void setStatus(Integer status) {
        this.status = status;
    }

    // getters & setters

    
}