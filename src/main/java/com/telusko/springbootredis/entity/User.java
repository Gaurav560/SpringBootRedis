package com.telusko.springbootredis.entity;

import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class User implements Serializable {


    public String userId;
    public String userName;
    public String phone;
    public String email;

}
