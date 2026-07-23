package test.mcp;

import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.service.tool.ToolProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class MCPProvider {

    @Bean
    public ToolProvider mcpToolProvider(
            McpClient amapMcpClient
    ){


        return McpToolProvider.builder()
                .mcpClients(
                        List.of(amapMcpClient)
                )
                .build();

    }
}
