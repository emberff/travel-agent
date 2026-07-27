package test.config;


import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.tool.ToolProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import test.agent.planner.TravelAgent;
import test.memory.TravelMemoryProvider;

@Configuration
@RequiredArgsConstructor
public class TravelAgentConfig {

    private final TravelMemoryProvider memoryProvider;

    @Bean
    public TravelAgent travelAgent(
            ChatModel chatModel, ToolProvider mcpToolProvider
    ){


        return AiServices.builder(test.agent.planner.TravelAgent.class)
                .chatModel(chatModel)
//                .toolProvider(mcpToolProvider)
                .chatMemoryProvider(memoryProvider)
                .build();

    }

}