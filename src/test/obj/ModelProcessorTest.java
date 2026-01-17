package obj;

import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ModelProcessorTest {

    private ObjModel createSimpleModel() {
        ObjModel m = new ObjModel();
        m.vertices.add(new double[]{0, 0, 0}); // 1
        m.vertices.add(new double[]{1, 0, 0}); // 2
        m.vertices.add(new double[]{1, 1, 0}); // 3
        m.vertices.add(new double[]{0, 1, 0}); // 4

        m.faces.add(new int[]{1, 2, 3});
        m.faces.add(new int[]{1, 3, 4});
        return m;
    }

    @Test
    void removeOneVertex_removesFaces() {
        ObjModel model = createSimpleModel();
        Set<Integer> remove = Set.of(1);

        ObjModel result = ModelProcessor.removeVertices(model, remove);

        assertEquals(3, result.vertices.size());
        assertEquals(0, result.faces.size());
    }

    @Test
    void removeUnusedVertex_facesRemain() {
        ObjModel model = createSimpleModel();
        Set<Integer> remove = Set.of(4);

        ObjModel result = ModelProcessor.removeVertices(model, remove);

        assertEquals(3, result.vertices.size());
        assertEquals(1, result.faces.size());
    }

    @Test
    void indicesAreRenumberedCorrectly() {
        ObjModel model = createSimpleModel();
        Set<Integer> remove = Set.of(2);

        ObjModel result = ModelProcessor.removeVertices(model, remove);

        int[] face = result.faces.get(0);
        assertArrayEquals(new int[]{1, 2, 3}, face);
    }

    @Test
    void removeAllVertices() {
        ObjModel model = createSimpleModel();
        Set<Integer> remove = Set.of(1, 2, 3, 4);

        ObjModel result = ModelProcessor.removeVertices(model, remove);

        assertEquals(0, result.vertices.size());
        assertEquals(0, result.faces.size());
    }

    @Test
    void removeNonExistingVertex() {
        ObjModel model = createSimpleModel();
        Set<Integer> remove = Set.of(99);

        ObjModel result = ModelProcessor.removeVertices(model, remove);

        assertEquals(4, result.vertices.size());
        assertEquals(2, result.faces.size());
    }

    @Test
    void modelWithoutFaces() {
        ObjModel model = new ObjModel();
        model.vertices.add(new double[]{0, 0, 0});
        model.vertices.add(new double[]{1, 0, 0});

        Set<Integer> remove = Set.of(1);

        ObjModel result = ModelProcessor.removeVertices(model, remove);

        assertEquals(1, result.vertices.size());
        assertEquals(0, result.faces.size());
    }
}
