package obj;

import java.io.*;
import java.util.*;

public class ObjReader {

    public static ObjModel read(String filename) throws IOException {
        ObjModel model = new ObjModel();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.startsWith("v ")) {
                    String[] parts = line.split("\\s+");
                    double x = Double.parseDouble(parts[1]);
                    double y = Double.parseDouble(parts[2]);
                    double z = Double.parseDouble(parts[3]);
                    model.vertices.add(new double[]{x, y, z});
                }

                if (line.startsWith("f ")) {
                    String[] parts = line.split("\\s+");
                    int[] face = new int[parts.length - 1];
                    for (int i = 1; i < parts.length; i++) {
                        String[] idx = parts[i].split("/");
                        face[i - 1] = Integer.parseInt(idx[0]);
                    }
                    model.faces.add(face);
                }
            }
        }
        return model;
    }
}
