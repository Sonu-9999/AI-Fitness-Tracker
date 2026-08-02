package com.fitness.activityservice.service;

import com.fitness.activityservice.ActivityRepository;
import com.fitness.activityservice.dto.ActivityRequest;
import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.model.Activity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ActivityService {
    @Value("${rabbitmq.exchange.name}") //assigns value from config file
    private String exchange;
    @Value("${rabbitmq.routing.key}")
    private String routingkey;

    private final RabbitTemplate rabbitTemplate; //send and receive messages using this. it will get autowired

    private final UserValidationService userValidationService;

    private final ActivityRepository activityRepository;
    public ActivityResponse trackActivity(ActivityRequest request) {
        boolean isValidUser=userValidationService.validateUser(request.getUserId());
        if(!isValidUser)
            throw new RuntimeException("Invalid user"+ request.getUserId());

        Activity activity=Activity.builder()
                .userId(request.getUserId())
                .type(request.getType())
                .duration(request.getDuration())
                .caloriesBurned(request.getCaloriesBurned())
                .startTime(request.getStartTime())
                .additionalMetrics(request.getAdditionalMetrics())
                .build();

        Activity savedActivity=activityRepository.save(activity);

        //publish to rabbitmq for ai processsing
        try
        {
            rabbitTemplate.convertAndSend(exchange,routingkey,savedActivity);
        } catch (Exception e) {
            log.error("Failed to publish activity to rabbitmq" ,e);
        }
        return mapToResponse(savedActivity);
    }
    private ActivityResponse mapToResponse(Activity activity) //take object of type activity and convert to type ActivityResponose
    {
        ActivityResponse response=new ActivityResponse();
        response.setId(activity.getId());
        response.setDuration(activity.getDuration());
        response.setCaloriesBurned(activity.getCaloriesBurned());
        response.setCreatedAt(activity.getCreatedAt());
        response.setUserId(activity.getUserId());
        response.setAdditionalMetrics(activity.getAdditionalMetrics());
        response.setUpdateAt(activity.getUpdateAt());
        response.setType(activity.getType());
        response.setStartTime(activity.getStartTime());
        return response;

    }

    public List<ActivityResponse> getUserActivities(String userId) {
        List<Activity>activities= activityRepository.findByUserId(userId);

        //we need to convert the list of activity object into a list of ActivityResponse object
        //we stream it and feed it to the mepToResponse function and collect it
        return activities.stream().map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ActivityResponse getActivitybyId(String activityId) {
        return activityRepository.findById(activityId)
                .map(this::mapToResponse)
                .orElseThrow(()-> new RuntimeException("Activity not found with id"+ activityId));
    }
}
