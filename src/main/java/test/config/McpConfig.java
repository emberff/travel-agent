package test.config;


import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.mcp.client.DefaultMcpClient;
import dev.langchain4j.mcp.client.transport.McpTransport;
import dev.langchain4j.mcp.client.transport.http.StreamableHttpMcpTransport;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class McpConfig {


    @Value("${amap.key}")
    private String amapKey;



    @Bean
    public McpClient amapMcpClient() {


        McpTransport transport =
                new StreamableHttpMcpTransport.Builder()
                        .url(
                                "https://mcp.amap.com/mcp?key="
                                        + amapKey
                        )
                        .logRequests(true)
                        .logResponses(true)
                        .build();


        return new DefaultMcpClient.Builder()
                .transport(transport)
                .build();

    }

}