package test.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("tool_call_log")
public class ToolCallLog {


    @TableId(type = IdType.AUTO)
    private Long id;


    private String userId;


    private String toolName;


    private String request;


    private String response;


    private String status;


    private Long costTime;


    private LocalDateTime createTime;

}