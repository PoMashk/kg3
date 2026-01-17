package obj;

import java.util.*;

public class ModelProcessor {

    public static ObjModel removeVertices(ObjModel model, Set<Integer> toRemove) {
        ObjModel result = new ObjModel();

        // Удаляем плохие полигоны
        for (int[] face : model.faces) {
            boolean bad = false;
            for (int v : face) {
                if (toRemove.contains(v)) {
                    bad = true;
                    break;
                }
            }
            if (!bad) {
                result.faces.add(face.clone());
            }
        }

        // Перенумерация вершин
        Map<Integer, Integer> map = new HashMap<>();
        int newIndex = 1;

        for (int i = 0; i < model.vertices.size(); i++) {
            int oldIndex = i + 1;
            if (!toRemove.contains(oldIndex)) {
                map.put(oldIndex, newIndex++);
                result.vertices.add(model.vertices.get(i));
            }
        }

        // Обновление индексов в полигонах
        for (int[] face : result.faces) {
            for (int i = 0; i < face.length; i++) {
                face[i] = map.get(face[i]);
            }
        }

        return result;
    }
}
