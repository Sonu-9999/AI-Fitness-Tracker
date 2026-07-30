package com.fitness.activityservice.controller;


import com.fitness.activityservice.dto.ActivityRequest;
import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.service.ActivityService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@AllArgsConstructor
public class ActivityController {

    private ActivityService activityservice;
    @PostMapping
    public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequest request)
    {
        return ResponseEntity.ok(activityservice.trackActivity(request));
    }
    //fetch activity by userId
    @GetMapping
    //one user can have many activity logs return all of them in a list
    public ResponseEntity<List<ActivityResponse>> getUserActivities(@RequestHeader("X-User-ID")String userId)
    {
        return ResponseEntity.ok(activityservice.getUserActivities(userId));
    }
    //get activity by unique id
    @GetMapping("/{activityId}")
    //one user can have many activity logs return all of them in a list
    public ResponseEntity <ActivityResponse> getActivity(@PathVariable String activityId)
    {
        return ResponseEntity.ok(activityservice.getActivitybyId(activityId));
    }
}
