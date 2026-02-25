package com.scaffold.springbootscaffold.util;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class DateTimeUtilTest {

    @Test
    void testDateTimeUtil() {
        // 获取当前时间
        LocalDateTime now = DateTimeUtil.now();
        System.out.println("当前时间：" + DateTimeUtil.format(now, DateTimeUtil.YYYY_MM_DD_HH_MM_SS));

        // 字符串转日期
        LocalDateTime dateTime = DateTimeUtil.parse("2024-01-01 12:00:00", DateTimeUtil.YYYY_MM_DD_HH_MM_SS);
        System.out.println("解析的日期：" + dateTime);

        // 日期加减
        LocalDateTime tomorrow = DateTimeUtil.plusDays(now, 1);
        System.out.println("明天：" + DateTimeUtil.format(tomorrow, DateTimeUtil.YYYY_MM_DD));

        // 获取工作日
        boolean isWorkDay = DateTimeUtil.isWorkDay(now);
        System.out.println("是否为工作日：" + isWorkDay);

        // 获取星期几
        String dayOfWeek = DateTimeUtil.getDayOfWeek(now);
        System.out.println("星期几：" + dayOfWeek);

        // 计算日期差
        long days = DateTimeUtil.daysBetween(dateTime, now);
        System.out.println("相差天数：" + days);

        // 获取时间戳
        long timestamp = DateTimeUtil.toTimestamp(now);
        System.out.println("时间戳：" + timestamp);

        // 时间戳转日期
        LocalDateTime fromTimestamp = DateTimeUtil.fromTimestamp(timestamp);
        System.out.println("时间戳转日期：" + fromTimestamp);
    }
} 