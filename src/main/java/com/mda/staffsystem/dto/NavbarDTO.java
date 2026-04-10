package com.mda.staffsystem.dto;

public class NavbarDTO {

    private Integer navbarId;
    private String navbarName;
    private Integer parentId;
    private String mappingPath;
    private String icon;
    private Integer seq;
    private Integer status;

    // GETTER & SETTER
    public Integer getNavbarId() {
        return navbarId;
    }

    public void setNavbarId(Integer navbarId) {
        this.navbarId = navbarId;
    }

    public String getNavbarName() {
        return navbarName;
    }

    public void setNavbarName(String navbarName) {
        this.navbarName = navbarName;
    }

    public Integer getParentId() {
        return parentId;
    }

    public void setParentId(Integer parentId) {
        this.parentId = parentId;
    }

    public String getMappingPath() {
        return mappingPath;
    }

    public void setMappingPath(String mappingPath) {
        this.mappingPath = mappingPath;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public Integer getSeq() {
        return seq;
    }

    public void setSeq(Integer seq) {
        this.seq = seq;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
