package com.example.studentapi.business.agent.impl;

import com.example.studentapi.business.agent.Agent;
import com.example.studentapi.business.agent.AgentType;

public class LLDAgent implements Agent {

    @Override
    public String getName() {
        return AgentType.LLD_AGENT.getAgentName();
    }

    @Override
    public int getSequence() {
        return AgentType.LLD_AGENT.getSequence();
    }

    @Override
    public String process(String inputFilePath) {
        return "lld-output";
    }
}
