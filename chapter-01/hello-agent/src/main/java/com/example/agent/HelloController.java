package com.example.agent;

import com.embabel.agent.api.invocation.AgentInvocation;
import com.embabel.agent.core.AgentPlatform;
import com.example.agent.model.Greeting;
import com.example.agent.model.GreetingRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final AgentPlatform agentPlatform;

    public HelloController(AgentPlatform agentPlatform) {
        this.agentPlatform = agentPlatform;
    }

    @GetMapping("/greet")
    public Greeting greet(@RequestParam String name) {
        return AgentInvocation
                .create(agentPlatform, Greeting.class)
                .invoke(new GreetingRequest(name));
    }
}
