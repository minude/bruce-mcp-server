package me.minude.brucemcpserver.sevice;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * @author minude
 * @version 1.0
 * @date 2025/8/24 14:35
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WeatherService {

    private static final String OPEN_METEO_URL = "https://api.open-meteo.com/v1";

    private final RestTemplate restTemplate;

    /**
     * 根据经纬度获取天气预报
     * 外部接口 json 返回结构较为清晰，大模型可以理解。如果遇到复杂 API，可在description中写明 json 的返回结构
     *
     * @param latitude  纬度
     * @param longitude 经度
     * @return /
     */
    @Tool(description = "根据经纬度获取天气预报")
    public String getWeatherForecastByLocation(
            @ToolParam(description = "纬度，例如：39.9042") String latitude,
            @ToolParam(description = "经度，例如：116.4074") String longitude) {

        try {
            String url = OPEN_METEO_URL + "/forecast?latitude=" + latitude + "&longitude="
                    + longitude + "&current=temperature_2m,wind_speed_10m" + "&timezone=auto";
            String response = restTemplate.getForObject(url, String.class);
            // 解析响应并返回格式化的天气信息
            String result = "当前位置（纬度：" + latitude + "，经度：" + longitude + "）的天气信息：\n" + response;
            log.info("mcp call result : {}", result);
            return result;
        } catch (Exception e) {
            return "获取天气信息失败：" + e.getMessage();
        }
    }

    @Tool(description = "根据经纬度获取空气质量信息")
    public String getAirQuality(
            @ToolParam(description = "纬度，例如：39.9042") String latitude,
            @ToolParam(description = "经度，例如：116.4074") String longitude) {

        // 模拟数据，实际应用中应调用真实API
        String result = "当前位置（纬度：" + latitude + "，经度：" + longitude + "）的空气质量：\n" +
                "- PM2.5: 15 μg/m³ (优)\n" +
                "- PM10: 28 μg/m³ (良)\n" +
                "- 空气质量指数(AQI): 42 (优)\n" +
                "- 主要污染物: 无";
        log.info("mcp call result : {}", result);
        return result;
    }

}
