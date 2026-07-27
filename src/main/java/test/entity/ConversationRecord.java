package test.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("conversation_record")
public class ConversationRecord {


    @TableId(type = IdType.AUTO)
    private Long id;


    private String userId;


    private String sessionId;


    private String role;


    private String content;


    private LocalDateTime createTime;

}