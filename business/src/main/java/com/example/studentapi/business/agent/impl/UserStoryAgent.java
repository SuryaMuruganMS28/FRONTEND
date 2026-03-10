package com.example.studentapi.business.agent.impl;

import com.example.studentapi.business.agent.Agent;
import com.example.studentapi.business.agent.AgentType;

public class UserStoryAgent implements Agent {

    @Override
    public String getName() {
        return AgentType.USER_STORY_AGENT.getAgentName();
    }

    @Override
    public int getSequence() {
        return AgentType.USER_STORY_AGENT.getSequence();
    }

    @Override
    public String process(String inputFilePath) {
        return "userstory-output";
    }
}
