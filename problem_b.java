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

        // WRITE YOUR CODE HERE
        System.out.print("Enter grid size: ");
        n = scanner.nextInt();
        System.out.print("Enter desired shape: ");
        shape = scanner.nextLine();
        if (shape == "checkerboard"){
            for (int row = 0; row < n; row++ ) {
                for ( int col = 0; col < n; col++ ) {
                    if ((row + col) % 2 == 0) {
                        System.out.print("[1]"); // Dark square
                    } else {
                        System.out.print("[0]"); // Light square
                    }
                }
            }
        }

        return new int[n][n];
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
