package me.minude.brucemcpserver.dynamic.loader.executor;

import java.util.Map;

/**
 * @author minude
 * @date 2025/08/29 16:02
 */
public interface ToolExecutor {

    String getExecutorType();

    Object execute(String parameters, String executorConfig);

}
