package me.minude.brucemcpserver.dynamic;

import lombok.RequiredArgsConstructor;
import me.minude.brucemcpserver.dynamic.loader.ToolConfigurationLoader;
import me.minude.brucemcpserver.dynamic.loader.executor.ToolExecutorContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.support.ToolUtils;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 动态工具发现，支持从数据库、配置文件、远程服务等非硬编码方式中获取接口元数据并完成工具注册
 *
 * @author minude
 * @date 2025/08/29 14:11
 */
@RequiredArgsConstructor
public class DynamicToolCallbackProvider implements ToolCallbackProvider {

    private static final Logger logger = LoggerFactory.getLogger(DynamicToolCallbackProvider.class);

    private final ToolConfigurationLoader configurationLoader;

    private final ToolExecutorContext executorContext;

    @Override
    public ToolCallback[] getToolCallbacks() {
        List<DynamicToolDefinition> toolDefinitions = configurationLoader.loadToolDefinitions();
        ToolCallback[] toolCallbacks = toolDefinitions.stream()
                .map(toolDefinition -> new DynamicToolCallback(toolDefinition, executorContext))
                .collect(Collectors.toList()).toArray(new ToolCallback[toolDefinitions.size()]);
        validateToolCallbacks(toolCallbacks);
        return toolCallbacks;
    }

    private void validateToolCallbacks(ToolCallback[] toolCallbacks) {
        List<String> duplicateToolNames = ToolUtils.getDuplicateToolNames(toolCallbacks);
        if (!duplicateToolNames.isEmpty()) {
            throw new IllegalStateException("Multiple tools with the same name (%s) found in sources: %s".formatted(
                    String.join(", ", duplicateToolNames),
                    Stream.of(toolCallbacks).map(o -> o.getToolDefinition().name()).collect(Collectors.joining(", "))));
        }
    }

}
