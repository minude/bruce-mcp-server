package me.minude.brucemcpserver.dynamic;

import lombok.Data;

/**
 * @author liuyi
 * @date 2025/08/29 15:12
 */
@Data
public class DynamicToolDefinition {

    /**
     * 工具唯一标识，如 "get_weather"
     */
    private String name;
    /**
     * 给AI看的描述
     */
    private String description;
    /**
     * 输入参数的JSON Schema
     */
    private String inputSchema;

    /**
     * 执行器类型： "HTTP", "GRPC", "SQL" 等，用于路由到正确的执行器
     */
    private String executorType;

    // 执行器配置：是一个灵活的Map，不同执行器需要不同的配置
    // 对于HTTP执行器，可能包含: { "url": "https://...", "method": "GET", "headers": {...} }
    // 对于gRPC执行器，可能包含: { "serviceName": "...", "methodName": "...", "protoFile": "..." }
    private String executorConfig;

}
