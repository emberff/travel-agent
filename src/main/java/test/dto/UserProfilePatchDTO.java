package test.dto;


import lombok.Data;

import java.math.BigDecimal;


@Data
public class UserProfilePatchDTO {


    /**
     * 预算
     */
    private BigDecimal budget;


    /**
     * 交通偏好
     */
    private String transport;



    /**
     * 旅游偏好
     */
    private String preference;



    /**
     * 喜欢目的地
     */
    private String favoriteDestination;



    /**
     * 旅游风格
     */
    private String travelStyle;



    /**
     * 避免类型
     */
    private String avoidPlaces;



    /**
     * 饮食偏好
     */
    private String favoriteFood;



    /**
     * 同行类型
     */
    private String familyType;

}