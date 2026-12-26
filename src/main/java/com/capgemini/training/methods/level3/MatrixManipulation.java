package com.capgemini.training.methods.level3;

/**
 * Add subtract multiply transpose and invert matrices.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class MatrixManipulation {
    public static double[][] createRandomMatrix(int rows, int columns) {
        final int MAX_VALUE = 9, MAX_DIMENSION = 50;
        if (rows <= 0 || columns <= 0 || rows > MAX_DIMENSION || columns > MAX_DIMENSION) {
            throw new IllegalArgumentException("Matrix dimensions must be 1 to " +
                    MAX_DIMENSION);
        }
        double[][] matrix = new double[rows][columns];
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                matrix[row][column] = 1 + (int) (Math.random() * MAX_VALUE);
            }
        }
        return matrix;
    }

    private static void requireSameShape(double[][] first, double[][] second) {
        if (first.length != second.length || first[0].length != second[0].length) {
            throw new IllegalArgumentException("Matrices must have the same dimensions.");
        }
    }

    public static double[][] addMatrices(double[][] first, double[][] second) {
        requireSameShape(first, second);
        double[][] result = new double[first.length][first[0].length];
        for (int row = 0; row < result.length; row++) {
            for (int column = 0; column < result[row].length; column++) {
                result[row][column] = first[row][column] + second[row][column];
            }
        }
        return result;
    }

    public static double[][] subtractMatrices(double[][] first, double[][] second) {
        requireSameShape(first, second);
        double[][] result = new double[first.length][first[0].length];
        for (int row = 0; row < result.length; row++) {
            for (int column = 0; column < result[row].length; column++) {
                result[row][column] = first[row][column] - second[row][column];
            }
        }
        return result;
    }

    public static double[][] multiplyMatrices(double[][] first, double[][] second) {
        if (first[0].length != second.length) {
            throw new IllegalArgumentException("Incompatible dimensions for multiplication.");
        }
        double[][] result = new double[first.length][second[0].length];
        for (int row = 0; row < result.length; row++) {
            for (int column = 0; column < result[row].length; column++) {
                for (int k = 0; k < first[row].length; k++) {
                    result[row][column] += first[row][k] * second[k][column];
                }
            }
        }
        return result;
    }

    public static double[][] transposeMatrix(double[][] matrix) {
        double[][] result = new double[matrix[0].length][matrix.length];
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                result[column][row] = matrix[row][column];
            }
        }
        return result;
    }

    public static double determinant2x2(double[][] matrix) {
        return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];
    }

    private static double[][] minorMatrix(double[][] matrix, int skipRow, int skipColumn) {
        double[][] minor = new double[matrix.length - 1][matrix.length - 1];
        int destRow = 0;
        for (int row = 0; row < matrix.length; row++) {
            if (row == skipRow) continue;
            int destColumn = 0;
            for (int column = 0; column < matrix[row].length; column++) {
                if (column != skipColumn) {
                    minor[destRow][destColumn++] = matrix[row][column];
                }
            }
            destRow++;
        }
        return minor;
    }

    public static double determinant3x3(double[][] matrix) {
        double determinant = 0;
        for (int column = 0; column < matrix[0].length; column++) {
            int sign = column % 2 == 0 ? 1 : -1;
            determinant += sign * matrix[0][column]
                    * determinant2x2(minorMatrix(matrix, 0, column));
        }
        return determinant;
    }

    // Return an empty matrix for singular matrices.
    public static double[][] inverse2x2(double[][] matrix) {
        double determinant = determinant2x2(matrix);
        if (Math.abs(determinant) < 1e-12) {
            return new double[0][0];
        }
        return new double[][]{
            {matrix[1][1] / determinant, -matrix[0][1] / determinant},
            {-matrix[1][0] / determinant, matrix[0][0] / determinant}
        };
    }

    public static double[][] inverse3x3(double[][] matrix) {
        double determinant = determinant3x3(matrix);
        if (Math.abs(determinant) < 1e-12) {
            return new double[0][0];
        }
        double[][] inverse = new double[matrix.length][matrix.length];
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                int sign = (row + column) % 2 == 0 ? 1 : -1;
                double cofactor = sign * determinant2x2(minorMatrix(matrix, row, column));
                // Transpose cofactor matrix to form adjugate.
                inverse[column][row] = cofactor / determinant;
            }
        }
        return inverse;
    }

    public static void displayMatrix(String label, double[][] matrix) {
        System.out.println(label);
        if (matrix.length == 0) {
            System.out.println("No inverse (singular matrix).");
            return;
        }
        for (double[] row : matrix) {
            for (double value : row) {
                System.out.printf(java.util.Locale.US, "%10.3f", value);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        final int SIZE_2 = 2, SIZE_3 = 3;
        double[][] first = createRandomMatrix(SIZE_2, SIZE_2);
        double[][] second = createRandomMatrix(SIZE_2, SIZE_2);
        double[][] matrix3 = createRandomMatrix(SIZE_3, SIZE_3);
        displayMatrix("Matrix A:", first);
        displayMatrix("Matrix B:", second);
        displayMatrix("Sum:", addMatrices(first, second));
        displayMatrix("Difference:", subtractMatrices(first, second));
        displayMatrix("Product:", multiplyMatrices(first, second));
        displayMatrix("Transpose A:", transposeMatrix(first));
        System.out.println("Determinant 2x2: " + determinant2x2(first));
        displayMatrix("Inverse 2x2:", inverse2x2(first));
        displayMatrix("Matrix 3x3:", matrix3);
        System.out.println("Determinant 3x3: " + determinant3x3(matrix3));
        displayMatrix("Inverse 3x3:", inverse3x3(matrix3));
    }
}
