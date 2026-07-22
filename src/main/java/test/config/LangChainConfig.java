package config;


import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class LangChainConfig {


    @Bean
    public ChatModel chatModel(){


        return OpenAiChatModel.builder()
                .apiKey("xxxxx")
                .baseUrl("https://ws-j13guz0yiqohx47y.cn-beijing.maas.aliyuncs.com/compatible-mode/v1")
                .modelName("deepseek-v4-pro")
                .build();

    }

}