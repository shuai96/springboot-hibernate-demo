package com.shuai.hibernate.demo.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Data
public class Organization {
    private Long id;
    private String orgCode;
    private String orgName;
    private String address;
    private Short status;
    private Date createTime;
    private Date updateTime;
    private Date deleteTime;
    private Long createBy;
    private Long updateBy;
    private String remark;

    public Organization() {
    }


}


