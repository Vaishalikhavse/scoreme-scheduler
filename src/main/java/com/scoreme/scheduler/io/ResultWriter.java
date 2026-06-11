package com.scoreme.scheduler.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.scoreme.scheduler.model.SchedulingResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ResultWriter {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private ResultWriter() {
    }

    public static String toJson(SchedulingResult result) throws IOException {
        return MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(result);
    }

    public static void write(Path outFile, SchedulingResult result) throws IOException {
        Files.writeString(outFile, toJson(result));
    }
}
