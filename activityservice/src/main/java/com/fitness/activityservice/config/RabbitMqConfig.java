package com.fitness.activityservice.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {
    //Declares a queue names activity.queue in rabbitmq
    //durable means that if rabbitmq restarts the message will be there
    @Bean
    public Queue activityQueue()
    {
        return new Queue("activity.queue",true);
    }

    @Bean
    public DirectExchange activityExchange()
    {
        return new DirectExchange("fitness.exchange");
    }
    //binding the queue to the exchange to exchange messages
    @Bean
    public Binding activityBinding(Queue activityQueue, DirectExchange activityExchange)
    {
        return BindingBuilder.bind(activityQueue).to(activityExchange).with("activity.tracking");
    }
    //convert java objects to json automatically because rabbitmq provides java binaries
    @Bean
    public MessageConverter jsonMessageConverter()
    {
        return new JacksonJsonMessageConverter();
    }
}
