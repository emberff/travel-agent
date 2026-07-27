package test.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemoryMessage {



    /**
     * USER
     * AI
     * TOOL
     */
    private String type;


    /**
     * 消息内容
     */
    private String content;

}