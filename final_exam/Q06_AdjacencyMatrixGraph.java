import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Q06_AdjacencyMatrixGraph {

    private final List<String> vertices;
    private final Map<String, Integer> indexMap;
    private final boolean[][] matrix;

    public Q06_AdjacencyMatrixGraph(List<String> vertices) {
        this.vertices = new ArrayList<>();
        this.indexMap = new HashMap<>();

        if (vertices != null) {
            for (String vertex : vertices) {
                if (vertex != null && !indexMap.containsKey(vertex)) {
                    indexMap.put(vertex, this.vertices.size());
                    this.vertices.add(vertex);
                }
            }
        }

        matrix = new boolean[this.vertices.size()][this.vertices.size()];
    }

    public boolean addEdge(String first, String second) {
        Integer firstIndex = indexMap.get(first);
        Integer secondIndex = indexMap.get(second);

        if (firstIndex == null || secondIndex == null) {
            return false;
        }

        if (firstIndex.equals(secondIndex)) {
            return false;
        }

        if (matrix[firstIndex][secondIndex]) {
            return false;
        }

        matrix[firstIndex][secondIndex] = true;
        matrix[secondIndex][firstIndex] = true;

        return true;
    }

    public boolean removeEdge(String first, String second) {
        Integer firstIndex = indexMap.get(first);
        Integer secondIndex = indexMap.get(second);

        if (firstIndex == null || secondIndex == null) {
            return false;
        }

        if (!matrix[firstIndex][secondIndex]) {
            return false;
        }

        matrix[firstIndex][secondIndex] = false;
        matrix[secondIndex][firstIndex] = false;

        return true;
    }

    public boolean hasEdge(String first, String second) {
        Integer firstIndex = indexMap.get(first);
        Integer secondIndex = indexMap.get(second);

        if (firstIndex == null || secondIndex == null) {
            return false;
        }

        return matrix[firstIndex][secondIndex];
    }

    public int degree(String vertex) {
        Integer vertexIndex = indexMap.get(vertex);

        if (vertexIndex == null) {
            return 0;
        }

        int count = 0;

        for (int i = 0; i < matrix.length; i++) {
            if (matrix[vertexIndex][i]) {
                count++;
            }
        }

        return count;
    }

    public List<String> neighbors(String vertex) {
        List<String> result = new ArrayList<>();

        Integer vertexIndex = indexMap.get(vertex);

        if (vertexIndex == null) {
            return result;
        }

        for (int i = 0; i < vertices.size(); i++) {
            if (matrix[vertexIndex][i]) {
                result.add(vertices.get(i));
            }
        }

        return result;
    }
}