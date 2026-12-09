package engine.scene;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import engine.mesh.Mesh;
import engine.mesh.MeshMaker;
import engine.mesh.Vertex;

public class ObjLoader {

    public static List<MeshCombo> load(String path) {
        try {
            return parse(path);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load model: " + path, e);
        }
    }

    private static List<MeshCombo> parse(String path) throws IOException {
        List<float[]> v = new ArrayList<>(), vn = new ArrayList<>(), vt = new ArrayList<>();
        List<Vertex> vertices = new ArrayList<>();
        List<Integer> indices = new ArrayList<>();
        Map<String, Integer> cache = new HashMap<>();

        List<MeshCombo> result = new ArrayList<>();
        String name;
        boolean firstMesh = true;

        for (String line : Files.readAllLines(Path.of(path))) {
            line = line.trim();
            if (line.length() == 0 || line.startsWith("#")) {
                continue;
            }
            String[] segments = line.split("\\s+");
            switch (segments[0]) {
                case "v":
                    v.add(new float[] {
                            Float.parseFloat(segments[1]),
                            Float.parseFloat(segments[2]),
                            Float.parseFloat(segments[3])
                    });
                    break;
                case "vt":
                    vt.add(new float[] {
                            Float.parseFloat(segments[1]),
                            Float.parseFloat(segments[2])
                    });
                    break;
                case "vn":
                    vn.add(new float[] {
                            Float.parseFloat(segments[1]),
                            Float.parseFloat(segments[2]),
                            Float.parseFloat(segments[3])
                    });
                    break;
                case "f":
                    for (int i = 1; i < segments.length; i++) {
                        Integer vertexId = cache.get(segments[i]);
                        if (vertexId == null) {
                            vertexId = vertices.size();

                            String[] split = segments[i].split("/", -1);
                            float[] pos = v.get(Integer.parseInt(split[0]) - 1);
                            float[] uv = vt.get(Integer.parseInt(split[1]) - 1);
                            float[] normal = vn.get(Integer.parseInt(split[2]) - 1);

                            vertices.add(new Vertex(
                                    pos[0], pos[1], pos[2],
                                    1.0f, 1.0f, 1.0f,
                                    normal[0], normal[1], normal[2],
                                    uv[0], uv[1]));

                            cache.put(segments[i], vertexId);
                        }
                        indices.add(vertexId);
                    }
                    break;
                case "o":
                    System.out.print("found o, name is: ");
                    name = segments[1];
                    if (firstMesh) {
                        firstMesh = false;
                        break;
                    }
                    System.out.print(name + "\n");
                    Vertex[] vertexArray = vertices.toArray(new Vertex[0]);
                    int[] indexArray = indices.stream().mapToInt(i -> i).toArray();
                    Mesh mesh = MeshMaker.createMesh(vertexArray, indexArray);
                    vertices.clear();
                    indices.clear();

                    result.add(new MeshCombo(name, mesh));
                    break;
                default:
                    break;
            }
        }
        return result;
    }
}
