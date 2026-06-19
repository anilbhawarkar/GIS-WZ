package com.anilscript.GetAPIwz.model;

import jakarta.annotation.Nullable;
import lombok.Data;

@Data
public class UserBaseDetailsFilter {
    @Nullable
    public Integer regionid;
    @Nullable
    public Integer circleid;
    @Nullable
    public Integer divisionid;
    @Nullable
    public Integer subdivisionid;
    @Nullable
    public Integer townid;

    public String getUsertype() {
        return usertype;
    }

    public void setUsertype(String usertype) {
        this.usertype = usertype;
    }

    public String usertype;
    public String search_text;


    public Integer getRegionid() {
        return regionid;
    }

    public void setRegionid(Integer regionid) {
        this.regionid = regionid;
    }

    public Integer getCircleid() {
        return circleid;
    }

    public void setCircleid(Integer circleid) {
        this.circleid = circleid;
    }

    public Integer getDivisionid() {
        return divisionid;
    }

    public void setDivisionid(Integer divisionid) {
        this.divisionid = divisionid;
    }

    public Integer getSubdivisionid() {
        return subdivisionid;
    }

    public void setSubdivisionid(Integer subdivisionid) {
        this.subdivisionid = subdivisionid;
    }

    public Integer getTownid() {
        return townid;
    }

    public void setTownid(Integer townid) {
        this.townid = townid;
    }

    public String getSearch_text() {
        return search_text;
    }

    public void setSearch_text(String search_text) {
        this.search_text = search_text;
    }
}
