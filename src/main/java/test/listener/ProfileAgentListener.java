package test.listener;


import dev.langchain4j.observability.api.event.AiServiceResponseReceivedEvent;
import dev.langchain4j.observability.api.listener.AiServiceListener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


@Slf4j
@Component
public class ProfileAgentListener
        implements AiServiceListener<AiServiceResponseReceivedEvent> {


    @Override
    public Class<AiServiceResponseReceivedEvent> getEventClass() {

        return AiServiceResponseReceivedEvent.class;

    }


    @Override
    public void onEvent(
            AiServiceResponseReceivedEvent event
    ) {


        if(event instanceof AiServiceResponseReceivedEvent responseEvent){


            log.info(
                    "====== ProfileAgent Response ======"
            );


            log.info(
                    "{}",
                    responseEvent
            );

            Object response = event.response();

            log.info(
                    "Profile result: {}",
                    response
            );

            log.info(
                    "====== ProfileAgent Response End ======"
            );

        }

    }

}