public final class MatrixTask {
    private static final int STUDENT_ID = 3404;
    private static final int C5 = STUDENT_ID % 5;
    private static final int C7 = STUDENT_ID % 7;
    private static final int C11 = STUDENT_ID % 11;

    public static void main(String[] args) {
        try {
            short[][] a = {
                    {1, 2, 3},
                    {4, 5, 6}
            };
            short[][] b = {
                    {7, 8},
                    {9, 10},
                    {11, 12}
            };

            System.out.println("Input matrix A:");
            printMatrix(a);
            System.out.println("Input matrix B:");
            printMatrix(b);

            int[][] c = multiply(a, b);
            System.out.println("Result C = A x B (C5 = " + C5 + "):");
            printMatrix(c);

            int sum = sumEvenRowMaxOddRowMin(c);
            System.out.println("Sum of max elements in even rows and "
                    + "min elements in odd rows of C (C11 = " + C11 + "): " + sum);
        } catch (IllegalArgumentException e) {
            System.err.println("Validation error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static int[][] multiply(short[][] a, short[][] b) {
        validateNotNull(a, "A");
        validateNotNull(b, "B");
        int rowsA = a.length;
        int colsA = a[0].length;
        int rowsB = b.length;
        int colsB = b[0].length;
        if (colsA != rowsB) {
            throw new IllegalArgumentException("Incompatible dimensions: A is "
                    + rowsA + "x" + colsA + ", B is " + rowsB + "x" + colsB);
        }
        int[][] result = new int[rowsA][colsB];
        for (int i = 0; i < rowsA; i++) {
            for (int k = 0; k < colsA; k++) {
                for (int j = 0; j < colsB; j++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return result;
    }

    private static int sumEvenRowMaxOddRowMin(int[][] matrix) {
        validateNotNull(matrix, "C");
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i].length == 0) {
                throw new IllegalArgumentException("Row " + i + " is empty.");
            }
            int extremum = matrix[i][0];
            for (int j = 1; j < matrix[i].length; j++) {
                extremum = (i % 2 == 0)
                        ? Math.max(extremum, matrix[i][j])
                        : Math.min(extremum, matrix[i][j]);
            }
            sum += extremum;
        }
        return sum;
    }

    private static void printMatrix(short[][] m) {
        validateNotNull(m, "matrix");
        for (short[] row : m) {
            for (short v : row) {
                System.out.printf("%6d", v);
            }
            System.out.println();
        }
    }

    private static void printMatrix(int[][] m) {
        validateNotNull(m, "matrix");
        for (int[] row : m) {
            for (int v : row) {
                System.out.printf("%6d", v);
            }
            System.out.println();
        }
    }

    private static void validateNotNull(Object obj, String name) {
        if (obj == null) {
            throw new IllegalArgumentException(name + " must not be null.");
        }
    }
}
