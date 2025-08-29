package me.minude.brucemcpserver.dynamic.loader;

import me.minude.brucemcpserver.dynamic.DynamicToolDefinition;

import java.util.List;

/**
 * @author minude
 * @date 2025/08/29 14:36
 */
public interface ToolConfigurationLoader {

    List<DynamicToolDefinition> loadToolDefinitions();

}
