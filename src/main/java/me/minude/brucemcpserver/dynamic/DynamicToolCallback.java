package me.minude.brucemcpserver.dynamic;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import me.minude.brucemcpserver.dynamic.loader.executor.ToolExecutor;
import me.minude.brucemcpserver.dynamic.loader.executor.ToolExecutorContext;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.definition.ToolDefinition;

import java.util.HashMap;
import java.util.Map;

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

        ToolExecutor executor = executorContext.getExecutor(toolDefinition.getExecutorType());
        return executor.execute(toolInput, toolDefinition.getExecutorConfig()).toString();
    }

    private Map<String, Object> parseJson(String jsonString) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(jsonString, new TypeReference<Map<String, Object>>(){});
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to parse JSON config", e);
        }
    }

}
