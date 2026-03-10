package com.example.studentapi.business.agent.impl;

import com.example.studentapi.business.agent.Agent;
import com.example.studentapi.business.agent.AgentType;

public class SecurityAgent implements Agent {

    @Override
    public String getName() {
        return AgentType.SECURITY_AGENT.getAgentName();
    }

    @Override
    public int getSequence() {
        return AgentType.SECURITY_AGENT.getSequence();
    }

    @Override
    public String process(String inputFilePath) {
        return "security-output";
    }
}
