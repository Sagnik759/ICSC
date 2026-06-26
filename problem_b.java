import java.util.*;

// DO NOT MODIFY THE NAME OF THE CLASS
class ShapeGenerator {

    /**
     * Generates a geometric pattern on an n x n grid.
     *
     * @param n     Grid size (n x n, always odd for diamond)
     * @param shape Either "checkerboard" or "diamond"
     * @return A 2D array of integers (0 or 1)
     */
    public static int[][] generate_shape(int n, String shape) {
        if (n < 5 || n > 51) {
            throw new IllegalArgumentException("The given grid size is out of range");
        }

        int[][] grid = new int[n][n];

        if (shape.equals("checkerboard")) {
            for (int row = 0; row < n; row++) {
                for (int col = 0; col < n; col++) {
                    if ((row + col) % 2 == 0) {
                        grid[row][col] = 1; // Dark square
                    } else {
                        grid[row][col] = 0; // Light square
                    }
                }
            }
        } else if (shape.equals("diamond")) {
            if (n % 2 == 0) {
                throw new IllegalArgumentException("Grid size should be odd");
            }

            int center = n / 2;
            for (int row = 0; row < n; row++) {
                for (int col = 0; col < n; col++) {
                    // Manhattan distance from center
                    int distance = Math.abs(row - center) + Math.abs(col - center);
                    if (distance <= center) {
                        grid[row][col] = 1; // Inside diamond
                    } else {
                        grid[row][col] = 0; // Outside diamond
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("Invalid shape type");
        }

        return grid;
    }


    // --- Main execution block. DO NOT MODIFY. ---
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int n = Integer.parseInt(scanner.nextLine().trim());
            String shape = scanner.nextLine().trim();

            int[][] result = generate_shape(n, shape);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < result.length; i++) {
                for (int j = 0; j < result[i].length; j++) {
                    if (j > 0) sb.append(" ");
                    sb.append(result[i][j]);
                }
                sb.append("\n");
            }
            System.out.print(sb.toString().stripTrailing());
            System.out.println();

        } catch (NumberFormatException e) {
            System.err.println("Input Error: " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            System.exit(1);
        }
    }
}
