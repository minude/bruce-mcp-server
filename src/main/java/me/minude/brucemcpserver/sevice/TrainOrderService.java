package me.minude.brucemcpserver.sevice;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Service;

/**
 * @author minude
 * @version 1.0
 * @date 2025/8/24 14:35
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TrainOrderService {

    /**
     * 获取火车票预订信息
     *
     * @param date     日期
     * @param fromCity 出发城市
     * @param toCity   目的地城市
     * @return /
     */
    @Tool(description = "火车票预订")
    @Description("获取火车票预订信息")
    public String trainOrder(
            @ToolParam(description = "日期") String date,
            @ToolParam(description = "出发城市") String fromCity,
            @ToolParam(description = "目的地城市") String toCity) {

        log.info("mcp call trainOrder, date:{}, from:{}, to:{}", date, fromCity, toCity);
        return "已经预订完成, 出发时间为" + date + "出发城市为" + fromCity + "目的地城市为" + toCity;
    }

}
