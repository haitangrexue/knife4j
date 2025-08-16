package com.zsir.knife4j.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zjj
 * @date 2025年07月30日 9:27
 */
@Data
@ApiModel(value = "user", description = "用户信息")
public class User {

    @ApiModelProperty(value = "姓名", notes = "")
    private String name;

    @ApiModelProperty(value = "年龄", notes = "")
    private Integer age;

    public User() {
    }

    public User(String name, Integer age) {
        this.name = name;
        this.age = age;
    }
}
