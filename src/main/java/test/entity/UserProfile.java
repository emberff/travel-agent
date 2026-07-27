package test.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("user_profile")
public class UserProfile {


    /**
     * 主键
     */
    @TableId(
            type = IdType.AUTO
    )
    private Long id;


    /**
     * 用户ID
     */
    private String userId;


    /**
     * 昵称
     */
    private String nickname;


    /**
     * 旅游偏好
     * <p>
     * 例如:
     * 喜欢自然景观，不喜欢商业景区
     */
    private String preference;


    /**
     * 预算
     */
    private BigDecimal budget;


    /**
     * 交通偏好
     * <p>
     * 自驾、高铁、飞机
     */
    private String transport;


    /**
     * 喜欢目的地
     */
    private String favoriteDestination;


    /**
     * 旅游风格
     * <p>
     * 慢节奏
     * 深度游
     * 特种兵旅游
     */
    private String travelStyle;


    /**
     * 避免类型
     * <p>
     * 不喜欢爬山
     * 不喜欢商业街
     */
    private String avoidPlaces;


    /**
     * 饮食偏好
     */
    private String favoriteFood;


    /**
     * 同行类型
     * <p>
     * 独自
     * 情侣
     * 家庭
     */
    private String familyType;


    /**
     * 扩展信息JSON
     * <p>
     * {
     * "hotel":"民宿",
     * "pace":"慢"
     * }
     */
    private String profileJson;


    @TableField(
            fill = FieldFill.INSERT
    )
    private LocalDateTime createTime;


    @TableField(
            fill = FieldFill.INSERT_UPDATE
    )
    private LocalDateTime updateTime;

}
