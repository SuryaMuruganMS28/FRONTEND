package com.example.studentapi.business.agent.impl;

import com.example.studentapi.business.agent.Agent;
import com.example.studentapi.business.agent.AgentType;

public class HLSAgent implements Agent {

    @Override
    public String getName() {
        return AgentType.HLS_AGENT.getAgentName();
    }

    @Override
    public int getSequence() {
        return AgentType.HLS_AGENT.getSequence();
    }

    @Override
    public String process(String inputFilePath) {
        return "hls-output";
    }
}
