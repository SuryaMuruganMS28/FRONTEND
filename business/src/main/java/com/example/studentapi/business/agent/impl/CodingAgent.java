package com.example.studentapi.business.agent.impl;

import com.example.studentapi.business.agent.Agent;
import com.example.studentapi.business.agent.AgentType;

public class CodingAgent implements Agent {

    @Override
    public String getName() {
        return AgentType.CODING_AGENT.getAgentName();
    }

    @Override
    public int getSequence() {
        return AgentType.CODING_AGENT.getSequence();
    }

    @Override
    public String process(String inputFilePath) {
        return "coding-output";
    }
}
