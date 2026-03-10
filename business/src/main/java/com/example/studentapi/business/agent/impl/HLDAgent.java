package com.example.studentapi.business.agent.impl;

import com.example.studentapi.business.agent.Agent;
import com.example.studentapi.business.agent.AgentType;

public class HLDAgent implements Agent {

    @Override
    public String getName() {
        return AgentType.HLD_AGENT.getAgentName();
    }

    @Override
    public int getSequence() {
        return AgentType.HLD_AGENT.getSequence();
    }

    @Override
    public String process(String inputFilePath) {
        return "hld-output";
    }
}
