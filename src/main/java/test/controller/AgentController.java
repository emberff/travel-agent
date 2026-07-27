package test.controller;

import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import test.service.TravelChatService;

@RestController
@RequestMapping("/agent")
public class AgentController {


    @Resource
    private TravelChatService travelChatService;




    @GetMapping("/chat")
    public String chat(
            String userId,
            String message
    ){


        return travelChatService.chat(
                userId,
                message
        );

    }

}