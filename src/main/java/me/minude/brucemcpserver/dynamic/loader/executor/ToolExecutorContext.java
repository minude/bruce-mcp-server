package me.minude.brucemcpserver.dynamic.loader.executor;

import lombok.AllArgsConstructor;

import java.util.Map;
import java.util.Objects;

/**
 * @author liuyi
 * @date 2025/08/29 16:31
 */
@AllArgsConstructor
public class ToolExecutorContext {

    private final Map<String, ToolExecutor> executors;
    public ToolExecutor getExecutor(String executorType) {

        ToolExecutor toolExecutor = executors.get(executorType);
        if (Objects.isNull(toolExecutor)) {
            throw new IllegalArgumentException("unknow ToolExecutor: " + executorType);
        }
        return toolExecutor;
    }

}
