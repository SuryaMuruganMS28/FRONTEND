package com.example.studentapi.business.service;

import com.example.studentapi.persistence.entity.Workspace;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class FileStorageService {

    private final String BASE_PATH = "workspaces";

    public void createWorkspaceStructure(Workspace workspace) throws Exception {

        int workspaceNumber = getNextWorkspaceNumber();

        String workspaceFolder =
                BASE_PATH + "/workspace-" + workspaceNumber + "_" + workspace.getProjectName();

        Path workspacePath = Paths.get(workspaceFolder);

        Files.createDirectories(workspacePath);

        Files.createDirectories(workspacePath.resolve("logs"));
        Files.createDirectories(workspacePath.resolve("events"));
        Files.createDirectories(workspacePath.resolve("requirements"));
        Files.createDirectories(workspacePath.resolve("workflows"));

        createMetadata(workspacePath, workspace);
    }

    private int getNextWorkspaceNumber() {

        File base = new File(BASE_PATH);

        if (!base.exists()) {
            base.mkdirs();
            return 1;
        }

        File[] folders = base.listFiles(File::isDirectory);

        if (folders == null || folders.length == 0) {
            return 1;
        }

        return folders.length + 1;
    }

    private void createMetadata(Path workspacePath, Workspace workspace) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        File metadataFile = workspacePath.resolve("metadata.json").toFile();

        mapper.writerWithDefaultPrettyPrinter().writeValue(metadataFile, workspace);
    }
}
