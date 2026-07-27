package test.memory;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.langchain4j.data.message.*;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import test.dto.MemoryMessage;

import java.util.List;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class RedisChatMemoryStore
        implements ChatMemoryStore {



    private final RedisTemplate<String,Object>
            redisTemplate;



    private static final String PREFIX =
            "travel:memory:";



    private final ObjectMapper mapper =
            new ObjectMapper();



    /**
     * 保存消息
     */
    @Override
    public void updateMessages(
            Object memoryId,
            List<ChatMessage> messages
    ){


        List<MemoryMessage> list =
                messages.stream()

                        /**
                         * SystemMessage 不保存
                         *
                         * 因为:
                         * @SystemMessage 会自动注入
                         */
                        .filter(
                                msg ->
                                        !(msg instanceof SystemMessage)
                        )


                        .map(
                                this::convert
                        )


                        /**
                         * 防止未知消息类型导致null
                         */
                        .filter(
                                Objects::nonNull
                        )


                        .toList();



        redisTemplate.opsForValue()

                .set(
                        PREFIX + memoryId,
                        list
                );

    }




    /**
     * 获取历史消息
     */
    @Override
    public List<ChatMessage> getMessages(
            Object memoryId
    ){


        Object value =
                redisTemplate.opsForValue()
                        .get(
                                PREFIX + memoryId
                        );



        if(value == null){

            return List.of();

        }



        List<MemoryMessage> list =
                mapper.convertValue(

                        value,

                        new TypeReference<
                                List<MemoryMessage>
                                >(){}

                );



        return list.stream()

                .filter(
                        Objects::nonNull
                )

                .map(
                        this::convertBack
                )

                .toList();

    }




    /**
     * 删除记忆
     */
    @Override
    public void deleteMessages(
            Object memoryId
    ){

        redisTemplate.delete(
                PREFIX + memoryId
        );

    }







    /**
     * LangChain4j Message
     *
     * ->
     *
     * 自定义DTO
     */
    private MemoryMessage convert(
            ChatMessage message
    ){



        if(message instanceof UserMessage user){


            return new MemoryMessage(

                    "USER",

                    user.singleText()

            );

        }



        if(message instanceof AiMessage ai){


            if(ai.text() == null
                    ||
                    ai.text().isBlank()){


                return null;

            }


            return new MemoryMessage(
                    "AI",
                    ai.text()
            );

        }



        if(message instanceof ToolExecutionResultMessage tool){


            return new MemoryMessage(

                    "TOOL",

                    tool.text()

            );

        }



        return null;

    }







    /**
     * DTO
     *
     * ->
     *
     * LangChain4j Message
     */
    private ChatMessage convertBack(
            MemoryMessage msg
    ){


        return switch(msg.getType()){


            case "USER" ->

                    UserMessage.from(
                            msg.getContent()
                    );



            case "AI" ->

                    AiMessage.from(
                            msg.getContent()
                    );



            case "TOOL" ->

                    SystemMessage.from(
                            msg.getContent()
                    );



            default ->

                    throw new RuntimeException(
                            "Unknown message type:"
                                    + msg.getType()
                    );

        };


    }


}