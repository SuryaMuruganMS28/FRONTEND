package com.example.studentapi.business.agent.impl;

import com.example.studentapi.business.agent.Agent;
import com.example.studentapi.business.agent.AgentType;

public class RequirementAnalysisAgent implements Agent {

    @Override
    public String getName() {
        return AgentType.REQUIREMENT_ANALYSIS_AGENT.getAgentName();
    }

    @Override
    public int getSequence() {
        return AgentType.REQUIREMENT_ANALYSIS_AGENT.getSequence();
    }

    @Override
    public String process(String inputFilePath) {
        return "requirement-analysis-output";
    }
}
