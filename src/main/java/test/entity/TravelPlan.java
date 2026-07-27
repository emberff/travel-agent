package test.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("travel_plan")
public class TravelPlan {


    @TableId(type = IdType.AUTO)
    private Long id;


    private String userId;


    private String title;


    private String destination;


    private Integer days;


    private LocalDate startDate;


    private String travelType;


    private String content;


    private LocalDateTime createTime;

}