package com.example.agent;

import com.embabel.agent.api.annotation.AchievesGoal;
import com.embabel.agent.api.annotation.Action;
import com.embabel.agent.api.annotation.Agent;
import com.embabel.agent.api.common.OperationContext;
import com.example.agent.model.Greeting;
import com.example.agent.model.GreetingRequest;

@Agent(description = "A minimal agent that greets a named person")
public class HelloAgent {

    @Action
    @AchievesGoal(description = "Produce a one-sentence greeting for the named person")
    public Greeting greet(GreetingRequest request, OperationContext context) {
        String message = context.ai()
                .withDefaultLlm()
                .generateText("Write a one-sentence greeting for someone named "
                        + request.name() + ". Return only the greeting text.");
        return new Greeting(request.name(), message);
    }
}
