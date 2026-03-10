package com.example.studentapi.business.agent.impl;

import com.example.studentapi.business.agent.Agent;
import com.example.studentapi.business.agent.AgentType;

public class BDDAgent implements Agent {

    @Override
    public String getName() {
        return AgentType.BDD_AGENT.getAgentName();
    }

    @Override
    public int getSequence() {
        return AgentType.BDD_AGENT.getSequence();
    }

    @Override
    public String process(String inputFilePath) {
        return "bdd-output";
    }
}
