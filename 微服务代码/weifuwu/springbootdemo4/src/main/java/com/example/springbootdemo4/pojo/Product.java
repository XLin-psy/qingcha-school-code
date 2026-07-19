package com.example.springbootdemo4.pojo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "商品实体类")
public class Product {

    @ApiModelProperty(value = "商品id")
    private Integer id;
    @ApiModelProperty(value = "商品名")
    private String pName;
}
