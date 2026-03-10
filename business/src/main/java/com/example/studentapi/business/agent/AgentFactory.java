package com.example.studentapi.business.agent;

import com.example.studentapi.business.agent.impl.*;
import org.springframework.stereotype.Component;

@Component
public class AgentFactory {

    public Agent createAgent(String agentName) {
        AgentType type = AgentType.fromName(agentName);
        return createAgentByType(type);
    }

    public Agent createAgentBySequence(int sequence) {
        AgentType type = AgentType.fromSequence(sequence);
        return createAgentByType(type);
    }

    public Agent getNextAgent(String currentAgentName) {
        AgentType current = AgentType.fromName(currentAgentName);
        AgentType next = AgentType.getNext(current);
        if (next == null) {
            return null;
        }
        return createAgentByType(next);
    }

    private Agent createAgentByType(AgentType type) {
        switch (type) {
            case REQUIREMENT_ANALYSIS_AGENT: return new RequirementAnalysisAgent();
            case HLS_AGENT: return new HLSAgent();
            case HLD_AGENT: return new HLDAgent();
            case USER_STORY_AGENT: return new UserStoryAgent();
            case TDD_AGENT: return new TDDAgent();
            case LLD_AGENT: return new LLDAgent();
            case CODING_AGENT: return new CodingAgent();
            case BDD_AGENT: return new BDDAgent();
            case STATIC_CODE_ANALYSIS_AGENT: return new StaticCodeAnalysisAgent();
            case SECURITY_AGENT: return new SecurityAgent();
            default: throw new IllegalArgumentException("Unknown agent type: " + type);
        }
    }
}
