//package me.minude.brucemcpserver.dynamic.loader.executor;
//
//import org.springframework.boot.web.client.RestTemplateBuilder;
//import org.springframework.http.HttpEntity;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.client.RestTemplate;
//import org.springframework.web.util.UriComponentsBuilder;
//
//import java.util.HashMap;
//import java.util.Map;
//
///**
// * @author minude
// * @date 2025/08/29 16:03
// */
//public class HttpToolExecutor implements ToolExecutor {
//
//    private final RestTemplate restTemplate;
//
//    public HttpToolExecutor(RestTemplateBuilder restTemplateBuilder) {
//        this.restTemplate = restTemplateBuilder.build();
//    }
//
//    @Override
//    public Object execute(Map<String, Object> parameters, Map<String, Object> executorConfig) throws Exception {
//
//        String url = (String) executorConfig.get("url");
//        String method = (String) executorConfig.getOrDefault("method", "GET");
//        Map<String, String> headers = (Map<String, String>) executorConfig.getOrDefault("headers", new HashMap<>());
//
//        // 1. 构建URL（替换路径参数和查询参数）
//        UriComponentsBuilder uriBuilder = UriComponentsBuilder.fromHttpUrl(url);
//        for (Map.Entry<String, Object> entry : parameters.entrySet()) {
//            String key = entry.getKey();
//            Object value = entry.getValue();
//            if (url.contains("{" + key + "}")) {
//                // 路径参数
//                url = url.replace("{" + key + "}", value.toString());
//            } else {
//                // 查询参数
//                uriBuilder.queryParam(key, value);
//            }
//        }
//
//        // 2. 设置请求头
//        HttpHeaders httpHeaders = new HttpHeaders();
//        headers.forEach(httpHeaders::set);
//
//        // 3. 处理请求体（如果是POST/PUT且content-type为application/json）
//        HttpEntity<?> requestEntity = HttpEntity.EMPTY;
//        if ("POST".equalsIgnoreCase(method) || "PUT".equalsIgnoreCase(method)) {
//            String contentType = headers.getOrDefault("Content-Type", "");
//            if ("application/json".equalsIgnoreCase(contentType)) {
//                requestEntity = new HttpEntity<>(parameters, httpHeaders);
//            }
//        } else {
//            requestEntity = new HttpEntity<>(httpHeaders);
//        }
//
//        // 4. 执行请求
//        ResponseEntity<String> response = restTemplate.exchange(
//                uriBuilder.build().toUri(),
//                HttpMethod.valueOf(method),
//                requestEntity,
//                String.class
//        );
//
//        return response.getBody();
//    }
//}
