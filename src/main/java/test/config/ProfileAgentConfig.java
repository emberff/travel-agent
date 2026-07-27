package test.config;


import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import test.agent.planner.ProfileAgent;
import test.listener.ProfileAgentListener;


@Configuration
public class ProfileAgentConfig {


    @Resource
    private ProfileAgentListener listener;

    @Bean
    public ProfileAgent profileAgent(
            ChatModel chatModel
    ){


        return AiServices.builder(ProfileAgent.class)

                .chatModel(chatModel)

                .registerListener(listener)

                .build();

    }

}