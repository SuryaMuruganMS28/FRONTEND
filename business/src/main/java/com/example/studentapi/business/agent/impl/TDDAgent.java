package com.example.studentapi.business.agent.impl;

import com.example.studentapi.business.agent.Agent;
import com.example.studentapi.business.agent.AgentType;

public class TDDAgent implements Agent {

    @Override
    public String getName() {
        return AgentType.TDD_AGENT.getAgentName();
    }

    @Override
    public int getSequence() {
        return AgentType.TDD_AGENT.getSequence();
    }

    @Override
    public String process(String inputFilePath) {
        return "tdd-output";
    }
}
