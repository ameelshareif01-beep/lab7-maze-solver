public class MazeSolver {

    private char[][] maze;

    public MazeSolver(char[][] maze) {
        this.maze = maze;
    }

    /**
     * Prints the current state of the maze.
     */
    public void printMaze() {
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                System.out.print(maze[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("--------------------");
    }

    /**
     * Public wrapper method to start the maze-solving process.
     * It should find the starting 'S' position and initiate the recursive search.
     * @return true if a path is found, false otherwise.
     */
    public boolean solve() {
        int startRow = -1;
        int startCol = -1;
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                if (maze[i][j] == 'S') {
                    startRow = i;
                    startCol = j;
                    break;
                }
            }
        }

        if (startRow != -1) {
            return solve(startRow, startCol);
        }
        return false;
    }

    /**
     * The core recursive method to solve the maze.
     * @param row The current row position.
     * @param col The current column position.
     * @return true if this position leads to a solution, false otherwise.
     */
    private boolean solve(int row, int col) {
        // 1. Base Cases
        if (row < 0 || row >= maze.length || col < 0 || col >= maze[0].length) {
            return false; // Out of bounds
        }
        if (maze[row][col] == '#' || maze[row][col] == '.') {
            return false; // Wall or already visited
        }
        if (maze[row][col] == 'F') {
            return true; // Found finish
        }

        // 2. Mark current cell as part of path
        if (maze[row][col] != 'S') {
            maze[row][col] = '.';
        }

        // 3. Explore neighbors (N, E, S, W)
        if (solve(row - 1, col)) return true; // North
        if (solve(row, col + 1)) return true; // East
        if (solve(row + 1, col)) return true; // South
        if (solve(row, col - 1)) return true; // West

        // 4. Backtrack (unmark dead end)
        if (maze[row][col] != 'S') {
            maze[row][col] = ' ';
        }

        return false;
    }

    public static void main(String[] args) {
        char[][] mazeToSolve = {
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', 'S', ' ', '#', ' ', ' ', '#'},
            {'#', ' ', ' ', '#', ' ', '#', '#'},
            {'#', ' ', '#', ' ', ' ', ' ', '#'},
            {'#', ' ', ' ', ' ', '#', 'F', '#'},
            {'#', '#', '#', '#', '#', '#', '#'}
        };

        MazeSolver solver = new MazeSolver(mazeToSolve);

        System.out.println("Original Maze:");
        solver.printMaze();

        if (solver.solve()) {
            System.out.println("Solution Found:");
        } else {
            System.out.println("No Solution Found:");
        }
        solver.printMaze();

        // Optional: test maze with no solution
        char[][] mazeNoSolution = {
            {'#', '#', '#', '#', '#'},
            {'#', 'S', '#', 'F', '#'},
            {'#', '#', '#', '#', '#'}
        };

        MazeSolver noSolutionSolver = new MazeSolver(mazeNoSolution);
        System.out.println("No-solution Maze:");
        noSolutionSolver.printMaze();

        if (noSolutionSolver.solve()) {
            System.out.println("Solution Found:");
        } else {
            System.out.println("No Solution Found:");
        }
        noSolutionSolver.printMaze();
    }
}
