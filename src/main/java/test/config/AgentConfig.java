package com.example.travelagent.config;


import agent.planner.TravelAgent;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class AgentConfig {


    @Bean
    public TravelAgent travelAgent(
            ChatModel chatModel
    ){


        return AiServices.builder(TravelAgent.class)
                .chatModel(chatModel)
                .build();

    }

}