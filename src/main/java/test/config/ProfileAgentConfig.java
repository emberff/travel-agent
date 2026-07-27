package test.config;


import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import test.agent.planner.ProfileAgent;


@Configuration
@RequiredArgsConstructor
public class ProfileAgentConfig {


    @Bean
    public ProfileAgent profileAgent(
            ChatModel chatModel
    ){


        return AiServices.builder(ProfileAgent.class)

                .chatModel(chatModel)

                .build();

    }

}