package obj;

import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите путь к OBJ файлу: ");
        String input = sc.nextLine();

        ObjModel model = ObjReader.read(input);

        System.out.println("Количество вершин: " + model.vertices.size());
        System.out.print("Введите номера вершин для удаления (через пробел): ");

        Set<Integer> toRemove = new HashSet<>();
        for (String s : sc.nextLine().split("\\s+")) {
            toRemove.add(Integer.parseInt(s));
        }

        // Удаляем полигоны, содержащие удаляемые вершины
        List<int[]> newFaces = new ArrayList<>();
        for (int[] face : model.faces) {
            boolean bad = false;
            for (int v : face) {
                if (toRemove.contains(v)) {
                    bad = true;
                    break;
                }
            }
            if (!bad) {
                newFaces.add(face);
            }
        }

        // Перенумерация вершин
        Map<Integer, Integer> indexMap = new HashMap<>();
        List<double[]> newVertices = new ArrayList<>();

        int newIndex = 1;
        for (int i = 0; i < model.vertices.size(); i++) {
            int oldIndex = i + 1;
            if (!toRemove.contains(oldIndex)) {
                indexMap.put(oldIndex, newIndex++);
                newVertices.add(model.vertices.get(i));
            }
        }

        // Обновляем индексы в полигонах
        for (int[] face : newFaces) {
            for (int i = 0; i < face.length; i++) {
                face[i] = indexMap.get(face[i]);
            }
        }

        model.vertices = newVertices;
        model.faces = newFaces;

        System.out.print("Введите имя выходного OBJ файла: ");
        String output = sc.nextLine();

        ObjWriter.write(model, output);
        System.out.println("Готово. Модель сохранена.");
    }
}
