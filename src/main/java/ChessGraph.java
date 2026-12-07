public class ChessGraph extends Graph {
    private int width;
    private int height;

    public ChessGraph(int n, int m) {
        super(n * m);
        this.width = n;
        this.height = m;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    /** returns the vertex ID of the field at the coordinates [row,column]
     * @param row - row index 0...width-1
     * @param column - column index 0...height-1
     * */
    public Integer getVertex(int row, int column) {
        if (row >= width || row < 0) {
            throw new IllegalArgumentException(row + " is negative, or greater/equal than " + width);
        }

        if (column >= height || column < 0) {
            throw new IllegalArgumentException(column + " is negative, or greater/equal than " + height);
        }

        return row + column * width;
    }

    /** Adds an undirected edge from a coordinate to an offset coordinate with bounds checking
     * If either coordinate is out of bounds for the ChessGraph, no edit is made and no exceptions are thrown
     * @param vertexRow     - row of source vertex
     * @param vertexColumn  - column of source vertex
     * @param rowOffset     - row offset of destination vertex
     * @param columnOffset  - column offset of destination vertex
     */
    public void addEdgeFromCoordinate(int vertexRow, int vertexColumn, int rowOffset, int columnOffset) {

        /* row bounds checking */
        if (vertexRow + rowOffset >= this.getWidth() || vertexRow + rowOffset < 0) {
            return;
            //throw new IndexOutOfBoundsException("Row " + (vertexRow + rowOffset) + " out of bounds for width " + graph.getWidth());
        }

        /* column bounds checking */
        if (vertexColumn + columnOffset >= this.getHeight() || vertexColumn + columnOffset < 0) {
            return;
            //throw new IndexOutOfBoundsException("Column " + (vertexColumn + columnOffset) + " out of bounds for height " + graph.getHeight());
        }

        /* adds undirected edge from the vertex to the offset coordinates */
        this.addDirectedEdge(this.getVertex(vertexRow, vertexColumn),
                this.getVertex(vertexRow + rowOffset, vertexColumn + columnOffset));
    }
}
