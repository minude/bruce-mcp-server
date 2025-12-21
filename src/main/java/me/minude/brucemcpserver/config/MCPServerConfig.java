package me.minude.brucemcpserver.config;

import me.minude.brucemcpserver.sevice.EnvService;
import me.minude.brucemcpserver.sevice.TrainOrderService;
import me.minude.brucemcpserver.sevice.WeatherService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * @author minude
 * @version 1.0
 * @date 2025/8/24 14:51
 */
@Configuration
public class MCPServerConfig {

    @Bean
    public ToolCallbackProvider weatherTools(WeatherService weatherService,
                                             TrainOrderService trainOrderService,
                                             EnvService envService) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(weatherService, trainOrderService, envService)
                .build();
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}
