package org.example.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TrackBean {
    private Long id;   //主键id
    private String trackName;
    private String trackIp;
    private String trackAddress;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
