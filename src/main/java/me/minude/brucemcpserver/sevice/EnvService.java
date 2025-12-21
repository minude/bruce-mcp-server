package me.minude.brucemcpserver.sevice;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @author minude
 * @version 1.0
 * @date 2025/8/24 14:35
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EnvService {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 获取当前时间
     *
     * @return /
     */
    @Tool(description = "获取当前时间")
    @Description("获取当前时间、星期")
    public String now() {

        LocalDateTime now = LocalDateTime.now();
        String datetime = formatter.format(now);
        DayOfWeek dayOfWeek = now.getDayOfWeek();
        log.info("mcp call now: {}, week:{}", datetime, dayOfWeek);
        return """
                {
                "datetime" : "%s",
                "week" : "%s"
                }
                """.formatted(datetime, dayOfWeek);
    }

    /**
     * 获取当前时间
     *
     * @return /
     */
    @Tool(description = "获取当前位置")
    @Description("获取当前位置")
    public String location() {

        log.info("mcp call location");
        return "杭州";
    }

}
