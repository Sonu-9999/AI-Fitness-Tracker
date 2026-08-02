package com.fitness.aiservice.model;


import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;


//we are adding this just so activitymessagelistener can get the structure of activity message that it will listen to

@Data
public class Activity {
    private String id;
    private String userId;
    private String type;
    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime startTime;
    private Map<String,Object> additionalMetrics;
    private LocalDateTime createdAt;
    private LocalDateTime updateAt;
}
