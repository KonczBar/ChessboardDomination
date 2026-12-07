### To do:
1. Generator of problem instance
2. Brute force solver of problem instance
3. Lower bound solvers

### Generating induced graphs (piece movement ability on chessboard -> graph for domination problem)
- We can do this by creating a graph of n * m vertices (n is width, m is height)
- The vertices are interpreted as coordinates on a chessboard: vertex v is [v % n, v / n]
- Pattern pieces: list of the coordinates they cover relative to their position
- Unbounded pieces: it is sufficient to create a pattern piece with a pattern size of (2n - 1) * (2m - 1) - inefficient
- When generating the induced graph, add undirected edges

- Technically we can implement chess pieces as visitor functions