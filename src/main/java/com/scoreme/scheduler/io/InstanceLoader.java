package com.scoreme.scheduler.io;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.scoreme.scheduler.model.Instance;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


public final class InstanceLoader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private InstanceLoader() {
    }

    public static Instance load(Path jsonFile) throws IOException {
        JsonNode root = MAPPER.readTree(Files.readAllBytes(jsonFile));
        return fromJson(root);
    }

    public static Instance parse(String json) throws IOException {
        return fromJson(MAPPER.readTree(json));
    }

    private static Instance fromJson(JsonNode root) {
        List<String> tasks = new ArrayList<>();
        for (JsonNode t : root.get("tasks")) {
            tasks.add(t.asText());
        }

        List<int[]> conflicts = new ArrayList<>();
        for (JsonNode edge : root.get("conflicts")) {
            conflicts.add(new int[]{edge.get(0).asInt(), edge.get(1).asInt()});
        }

        double[][] resources = readMatrix(root.get("resources"));
        double[][] capacities = readMatrix(root.get("capacities"));

        JsonNode windowsNode = root.get("windows");
        int[][] windows = new int[windowsNode.size()][2];
        for (int i = 0; i < windowsNode.size(); i++) {
            windows[i][0] = windowsNode.get(i).get(0).asInt();
            windows[i][1] = windowsNode.get(i).get(1).asInt();
        }

        JsonNode weightsNode = root.get("weights");
        double[] weights = new double[weightsNode.size()];
        for (int i = 0; i < weightsNode.size(); i++) {
            weights[i] = weightsNode.get(i).asDouble();
        }

        int k = root.get("K").asInt();

        return new Instance(tasks, conflicts, resources, capacities, windows, weights, k);
    }

    private static double[][] readMatrix(JsonNode node) {
        double[][] out = new double[node.size()][];
        for (int i = 0; i < node.size(); i++) {
            JsonNode row = node.get(i);
            out[i] = new double[row.size()];
            for (int j = 0; j < row.size(); j++) {
                out[i][j] = row.get(j).asDouble();
            }
        }
        return out;
    }
}
