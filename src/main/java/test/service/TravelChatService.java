package test.service;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import test.agent.planner.TravelAgent;

@Service
public class TravelChatService {


    @Resource
    private TravelAgent travelAgent;


    @Resource
    private ProfileExtractorService profileExtractorService;



    public String chat(
            String userId,
            String message
    ){


        // 1. 调用旅游Agent
        String answer =
                travelAgent.travelChat(
                        userId,
                        message
                );



        // 2. 异步更新用户画像
        profileExtractorService.extractAndSave(
                userId,
                message
        );



        return answer;

    }

}