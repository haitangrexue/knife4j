package com.zsir.knife4j.controller;

import com.zsir.knife4j.model.User;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zjj
 * @date 2025年07月30日 9:27
 */
@Api(tags = "用户管理")
@RestController
@RequestMapping("user")
public class UserController {

    @ApiOperation(value = "查询用户", notes = "")
    @GetMapping("getUser")
    public User getUser(@ApiParam(name = "userId", value = "用户ID") Long userId) {
        return new User("zsir", 18);
    }

}
