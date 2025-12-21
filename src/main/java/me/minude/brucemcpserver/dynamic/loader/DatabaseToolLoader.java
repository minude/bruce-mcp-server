//package me.minude.brucemcpserver.dynamic.loader;
//
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import lombok.RequiredArgsConstructor;
//import me.minude.brucemcpserver.dynamic.DynamicToolDefinition;
//import org.springframework.jdbc.core.JdbcTemplate;
//
//import java.util.List;
//import java.util.Map;
//
///**
// * @author minude
// * @date 2025/08/29 15:47
// */
//@RequiredArgsConstructor
//public class DatabaseToolLoader implements ToolConfigurationLoader {
//
//    private final JdbcTemplate jdbcTemplate;
//
//    @Override
//    public List<DynamicToolDefinition> loadToolDefinitions() {
//
//        String sql = "SELECT name, description, input_schema, executor_type, executor_config FROM mcp_tools WHERE enabled = true";
//        return jdbcTemplate.query(sql, (rs, rowNum) -> {
//            DynamicToolDefinition definition = new DynamicToolDefinition();
//            definition.setName(rs.getString("name"));
//            definition.setDescription(rs.getString("description"));
//
//            // 解析存储为JSON字符串的字段
//            definition.setInputSchema(rs.getString("input_schema"));
//            definition.setExecutorType(rs.getString("executor_type"));
//            definition.setExecutorConfig(rs.getString("executor_config"));
//
//            return definition;
//        });
//    }
//
//    private Map<String, Object> parseJson(String jsonString) {
//        ObjectMapper mapper = new ObjectMapper();
//        try {
//            return mapper.readValue(jsonString, new TypeReference<Map<String, Object>>(){});
//        } catch (JsonProcessingException e) {
//            throw new RuntimeException("Failed to parse JSON config", e);
//        }
//    }
//}
