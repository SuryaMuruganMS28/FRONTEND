package com.example.studentapi.business.agent;

public interface Agent {

    String getName();

    int getSequence();

    String process(String inputFilePath);
}
