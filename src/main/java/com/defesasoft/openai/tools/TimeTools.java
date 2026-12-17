package com.defesasoft.openai.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.time.ZoneId;

@Component
public class TimeTools {
    private static final Logger LOGGER = LoggerFactory.getLogger(TimeTools.class);

    @Tool(name="getCurrentLocalTime", description = "Returning current local time user")
    String getCurrentLocalTime() {
        LOGGER.info("Returning current local time user");
        return LocalTime.now().toString();
    }

    @Tool(name="getCurrentTime", description = "Get the current time in the specified zone")
    String getCurrentTime(@ToolParam(
            description = "Value representing the time zone") String timeZone) {
        LOGGER.info("Get the current time in the specified zone {}", timeZone);
        return LocalTime.now(ZoneId.of(timeZone)).toString();
    }
}
