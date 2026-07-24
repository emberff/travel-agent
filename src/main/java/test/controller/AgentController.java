package test.controller;

import test.agent.planner.TravelAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/agent")
public class AgentController {


    private final TravelAgent travelAgent;


    public AgentController(
            TravelAgent travelAgent
    ){
        this.travelAgent = travelAgent;
    }


    @GetMapping("/chat")
    public String chat(
            @RequestParam String message
    ){

        return travelAgent.travelChat("001", message);

    }

}