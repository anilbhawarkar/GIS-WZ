package com.anilscript.GetAPIwz.model;

import lombok.Data;

import java.util.List;


@Data
public class UserBaseDetailsModel {
    public String username;
    public Integer regionid;
    public Integer circleid;
    public Integer subdivisionid;
    public Integer divisionid;
    public Integer townid;
    public Integer usertypeid;
    public String search_text;
    public String mobile_number;
    public String regioncode;
    public String circlecode;
    public String divisioncode;
    public String subdivisioncode;
    public String firstname;
    public String lastname;
    public String Email;
    public String userrole;
    public String id;
    public Boolean enabled;
    public String office_name;
    public String created_by;
    public List<FeederSubstation> feederSubstationList;
    public String regionname;
    public String circlename;
    public String divisionname;
    public String subdivisionname;
    public String user_type;

    public String getUsertype() {
        return usertype;
    }

    public void setUsertype(String usertype) {
        this.usertype = usertype;
    }

    public String usertype;

    public String getRegionname() {
        return regionname;
    }

    public void setRegionname(String regionname) {
        this.regionname = regionname;
    }

    public String getCirclename() {
        return circlename;
    }

    public void setCirclename(String circlename) {
        this.circlename = circlename;
    }

    public String getDivisionname() {
        return divisionname;
    }

    public void setDivisionname(String divisionname) {
        this.divisionname = divisionname;
    }

    public String getSubdivisionname() {
        return subdivisionname;
    }

    public void setSubdivisionname(String subdivisionname) {
        this.subdivisionname = subdivisionname;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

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

    public void setUsertypeid(Integer usertypeid) {
        this.usertypeid = usertypeid;
    }

    public String getSearch_text() {
        return search_text;
    }

    public void setSearch_text(String search_text) {
        this.search_text = search_text;
    }

    public Integer getUsertypeid() {
        return usertypeid;
    }

    public String getMobile_number() {
        return mobile_number;
    }

    public void setMobile_number(String mobile_number) {
        this.mobile_number = mobile_number;
    }

    public String getRegioncode() {
        return regioncode;
    }

    public void setRegioncode(String regioncode) {
        this.regioncode = regioncode;
    }

    public String getCirclecode() {
        return circlecode;
    }

    public void setCirclecode(String circlecode) {
        this.circlecode = circlecode;
    }

    public String getDivisioncode() {
        return divisioncode;
    }

    public void setDivisioncode(String divisioncode) {
        this.divisioncode = divisioncode;
    }

    public String getSubdivisioncode() {
        return subdivisioncode;
    }

    public void setSubdivisioncode(String subdivisioncode) {
        this.subdivisioncode = subdivisioncode;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getUserrole() {
        return userrole;
    }

    public void setUserrole(String userrole) {
        this.userrole = userrole;
    }

    public String getOffice_name() {
        return office_name;
    }

    public void setOffice_name(String office_name) {
        this.office_name = office_name;
    }

    public List<FeederSubstation> getFeederSubstationList() {
        return feederSubstationList;
    }

    public void setFeederSubstationList(List<FeederSubstation> feederSubstationList) {
        this.feederSubstationList = feederSubstationList;
    }

    public String getCreated_by() {
        return created_by;
    }

    public void setCreated_by(String created_by) {
        this.created_by = created_by;
    }

    public String getUser_type() {
        return user_type;
    }

    public void setUser_type(String user_type) {
        this.user_type = user_type;
    }
}
