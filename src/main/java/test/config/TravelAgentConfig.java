package test.config;


import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.tool.ToolProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import test.agent.planner.TravelAgent;


@Configuration
public class TravelAgentConfig {


    @Bean
    public TravelAgent travelAgent(
            ChatModel chatModel, ToolProvider mcpToolProvider
    ){


        return AiServices.builder(TravelAgent.class)
                .chatModel(chatModel)
                .toolProvider(mcpToolProvider)
                .build();

    }

}