package test.config;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.tool.ToolProvider;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import test.agent.planner.TravelAgent;
import test.entity.UserProfile;
import test.memory.TravelMemoryProvider;
import test.service.PromptService;
import test.service.UserProfileService;

@Slf4j
@Configuration
public class TravelAgentConfig {

    @Resource
    private  TravelMemoryProvider memoryProvider;
    @Resource
    private UserProfileService userProfileService;
    @Resource
    private ObjectMapper objectMapper;


    @Bean
    public TravelAgent travelAgent(
            ChatModel chatModel, ToolProvider mcpToolProvider, PromptService promptService
    ){


        return AiServices.builder(test.agent.planner.TravelAgent.class)
                .chatModel(chatModel)
//                .toolProvider(mcpToolProvider)
                .chatMemoryProvider(memoryProvider)
                .systemMessageProvider(
                        userId -> {

                            UserProfile profile = userProfileService.getByUserId(userId.toString());

                            String profileJson;

                            try {
                                profileJson =
                                        objectMapper
                                                .writeValueAsString(profile);
                            } catch (JsonProcessingException e) {
                                profileJson =
                                        "{}";
                            }

                            String finalPrompt =  """

                                        %s
            
            
                                        ====================
            
                                        用户历史画像:
            
                                        %s
            
            
                                        ====================
            
                                        """
                                    .formatted(
                                            promptService.loadTravelPrompt(),
                                            profileJson
                                    );

                            log.info(
                                    "\n========== FINAL SYSTEM PROMPT ==========\n{}",
                                    finalPrompt
                            );

                            return finalPrompt;

                        }
                )
                .build();

    }

}