package obj;

import java.io.*;

public class ObjWriter {

    public static void write(ObjModel model, String filename) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {

            for (double[] v : model.vertices) {
                pw.printf("v %f %f %f%n", v[0], v[1], v[2]);
            }

            for (int[] face : model.faces) {
                pw.print("f");
                for (int idx : face) {
                    pw.print(" " + idx);
                }
                pw.println();
            }
        }
    }
}
