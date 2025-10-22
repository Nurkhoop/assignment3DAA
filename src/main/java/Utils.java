import com.google.gson.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Utils {

    public static List<Graph> readGraphs(String path) throws IOException {
        String json = new String(Files.readAllBytes(Paths.get(path)));
        JsonObject root = JsonParser.parseString(json).getAsJsonObject();
        List<Graph> graphs = new ArrayList<>();

        String[] categories = {"small_graphs", "medium_graphs", "large_graphs"};
        int idCounter = 1;

        for (String category : categories) {
            JsonArray arr = root.getAsJsonArray(category);
            if (arr == null) continue;

            for (JsonElement gElem : arr) {
                JsonObject gObj = gElem.getAsJsonObject();

                Graph graph = new Graph();
                graph.graphId = idCounter++;
                graph.name = gObj.has("name") ? gObj.get("name").getAsString() : ("G" + graph.graphId);

                int vertexCount = gObj.get("vertices").getAsInt();
                for (int i = 0; i < vertexCount; i++) {
                    graph.vertices.add("V" + i);
                }

                JsonArray edgesArray = gObj.getAsJsonArray("edges");
                if (edgesArray != null) {
                    for (JsonElement eElem : edgesArray) {
                        JsonObject eObj = eElem.getAsJsonObject();
                        int src = eObj.get("src").getAsInt();
                        int dest = eObj.get("dest").getAsInt();
                        int weight = eObj.get("weight").getAsInt();

                        String from = "V" + src;
                        String to = "V" + dest;
                        graph.edges.add(new Edge(from, to, weight));
                    }
                }

                graphs.add(graph);
            }
        }

        if (graphs.isEmpty()) {
            System.out.println("⚠ No graphs found in input file: " + path);
        }

        return graphs;
    }

    public static void writeResults(List<JsonObject> results) throws IOException {
        JsonObject out = new JsonObject();
        JsonArray arr = new JsonArray();
        for (JsonObject r : results) arr.add(r);
        out.add("results", arr);

        Path outputPath = Paths.get("src/main/resources");
        Files.createDirectories(outputPath);
        Path filePath = outputPath.resolve("assignment_3_output.json");

        Files.write(filePath, new GsonBuilder().setPrettyPrinting().create().toJson(out).getBytes());
        System.out.println("Output saved to: " + filePath.toAbsolutePath());
    }
}
