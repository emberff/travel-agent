package test.memory;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TravelMemoryProvider 
        implements ChatMemoryProvider {



    private final RedisChatMemoryStore store;



    @Override
    public ChatMemory get(
            Object memoryId
    ){


        return MessageWindowChatMemory.builder()

                // 用户唯一ID
                .id(memoryId)

                // 保留最近20条消息
                .maxMessages(20)

                // Redis存储
                .chatMemoryStore(store)

                .build();

    }

}