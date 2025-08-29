package me.minude.brucemcpserver.dynamic.loader;

import me.minude.brucemcpserver.dynamic.DynamicToolDefinition;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author minude
 * @date 2025/08/29 15:58
 */
public class YamlFileToolLoader implements ToolConfigurationLoader {

    @Value("classpath:tools-config.yaml")
    private Resource configFile;

    @Override
    public List<DynamicToolDefinition> loadToolDefinitions() {
        Yaml yaml = new Yaml(new Constructor(new LoaderOptions()));
        try (InputStream inputStream = configFile.getInputStream()) {
            // 假设YAML文件顶层是一个名为`tools`的列表
            Map<String, Object> data = yaml.load(inputStream);
            List<Map<String, Object>> toolMaps = (List<Map<String, Object>>) data.get("tools");
            return toolMaps.stream().map(map -> {
                DynamicToolDefinition definition = new DynamicToolDefinition();
                definition.setName((String) map.get("name"));
                definition.setDescription((String) map.get("description"));
                definition.setInputSchema((String) map.get("inputSchema"));
                definition.setExecutorType((String) map.get("executorType"));
                definition.setExecutorConfig((String) map.get("executorConfig"));
                return definition;
            }).collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException("Failed to load YAML config", e);
        }
    }
}
