public class ChessGraphFactory {

    /** Relative coordinates of the destinations of edges from the king piece */
    private final static Integer[][] kingPattern = {
            {-1,-1}, {-1,0}, {-1,1},
            {0,-1},          {0,1},
            {1,-1},  {1,0},  {1,1},
            };

    private final static Integer[][] pawnPattern = {
            {-1, -1},     {-1,1}

    };

    private final static Integer[][] knightPattern = {
                   {-2,-1},     {-2,1},
            {-1,-2},                   {-1,2},

            {1,-2},                    {1,2},
                   {2,-1},       {2,1},
    };

    // TODO
    public ChessGraph makeChessGraph(int n, int m, ChessPiece piece) {
        ChessGraph graph = new ChessGraph(n, m);

        switch(piece) {
            case KING -> makePatternGraph(graph, kingPattern);
            case PAWN -> makePatternGraph(graph, pawnPattern);
            default -> throw new RuntimeException("Case undefined for piece: " + piece);
        }

        return graph;
    }

    /** Adds the edges defined by a pattern to a graph for every vertex (e.g. king, knight, pawn)
     * @param graph - the graph to edit
     * @param pattern - the pattern that defines how the piece can move (see static lists above)
     */
    private void makePatternGraph(ChessGraph graph, Integer[][] pattern) {
        for (int row = 0; row < graph.getWidth(); row++) {
            for (int column = 0; column < graph.getHeight(); column++) {
                for (Integer[] coords : pattern) {
                    graph.addEdgeFromCoordinate(row, column, coords[0], coords[1]);
                }
            }
        }
    }

}
