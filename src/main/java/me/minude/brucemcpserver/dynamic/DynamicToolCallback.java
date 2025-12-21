package me.minude.brucemcpserver.dynamic;

import lombok.AllArgsConstructor;
import me.minude.brucemcpserver.dynamic.loader.executor.ToolExecutor;
import me.minude.brucemcpserver.dynamic.loader.executor.ToolExecutorContext;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.definition.ToolDefinition;
import org.springframework.ai.tool.execution.DefaultToolCallResultConverter;
import org.springframework.ai.tool.execution.ToolCallResultConverter;

/**
 * @author minude
 * @date 2025/08/29 14:19
 */
@AllArgsConstructor
public class DynamicToolCallback implements ToolCallback {

    private DynamicToolDefinition toolDefinition;
    private ToolExecutorContext executorContext;

    @Override
    public ToolDefinition getToolDefinition() {
        return null;
    }

    @Override
    public String call(String toolInput) {

        // 此处需要优化自定义配置转换器
        ToolCallResultConverter toolCallResultConverter = new DefaultToolCallResultConverter();
        ToolExecutor executor = executorContext.getExecutor(toolDefinition.getExecutorType());
        Object result = executor.execute(toolInput, toolDefinition.getExecutorConfig());
        return toolCallResultConverter.convert(result, result.getClass());
    }

    @Override
    public String call(String toolInput, ToolContext toolContext) {

        return this.call(toolInput);
    }
}
