package com.ge;

final public class MatrixExample01 {

    private final int row; // number of rows
    private final int col; // number of columns
    private final double[][] data; // M-by-N array

    // create M-by-N matrix of 0's
    public MatrixExample01(int M, int N) {
        this.row = M;
        this.col = N;
        data = new double[M][N];
    }

    // create matrix based on 2d array
    public MatrixExample01(double[][] data) {
        row = data.length;
        col = data[0].length;
        this.data = new double[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                this.data[i][j] = data[i][j];
            }
        }
    }

    // copy constructor
    private MatrixExample01(MatrixExample01 A) {
        this(A.data);
    }

    // create and return a random M-by-N matrix with values between 0 and 1
    public static MatrixExample01 random(int M, int N) {
        MatrixExample01 A = new MatrixExample01(M, N);
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                A.data[i][j] = Math.random();
            }
        }
        return A;
    }

    // create and return the N-by-N identity matrix
    public static MatrixExample01 identity(int N) {
        MatrixExample01 I = new MatrixExample01(N, N);
        for (int i = 0; i < N; i++) {
            I.data[i][i] = 1;
        }
        return I;
    }

    // swap rows i and j
    private void swap(int i, int j) {
        double[] temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }

    // create and return the transpose of the invoking matrix
    public MatrixExample01 transpose() {
        MatrixExample01 A = new MatrixExample01(col, row);
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                A.data[j][i] = this.data[i][j];
            }
        }
        return A;
    }

    // return C = A + B
    public MatrixExample01 plus(MatrixExample01 B) {
        MatrixExample01 A = this;
        if (B.row != A.row || B.col != A.col) {
            throw new RuntimeException("Illegal matrix dimensions.");
        }
        MatrixExample01 C = new MatrixExample01(row, col);
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                C.data[i][j] = A.data[i][j] + B.data[i][j];
            }
        }
        return C;
    }

    // return C = A - B
    public MatrixExample01 minus(MatrixExample01 B) {
        MatrixExample01 A = this;
        if (B.row != A.row || B.col != A.col) {
            throw new RuntimeException("Illegal matrix dimensions.");
        }
        MatrixExample01 C = new MatrixExample01(row, col);
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                C.data[i][j] = A.data[i][j] - B.data[i][j];
            }
        }
        return C;
    }

    // does A = B exactly?
    public boolean eq(MatrixExample01 B) {
        MatrixExample01 A = this;
        if (B.row != A.row || B.col != A.col) {
            throw new RuntimeException("Illegal matrix dimensions.");
        }
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (A.data[i][j] != B.data[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    // return C = A * B
    public MatrixExample01 times(MatrixExample01 B) {
        MatrixExample01 A = this;
        if (A.col != B.row) {
            throw new RuntimeException("Illegal matrix dimensions.");
        }
        MatrixExample01 C = new MatrixExample01(A.row, B.col);
        for (int i = 0; i < C.row; i++) {
            for (int j = 0; j < C.col; j++) {
                for (int k = 0; k < A.col; k++) {
                    C.data[i][j] += (A.data[i][k] * B.data[k][j]);
                }
            }
        }
        return C;
    }

    // return x = A^-1 b, assuming A is square and has full rank
    public MatrixExample01 solve(MatrixExample01 rhs) {
        if (row != col || rhs.row != col || rhs.col != 1)
            throw new RuntimeException("Illegal matrix dimensions.");

        // create copies of the data
        MatrixExample01 A = new MatrixExample01(this);
        MatrixExample01 b = new MatrixExample01(rhs);

        // Gaussian elimination with partial pivoting
        for (int i = 0; i < col; i++) {

            // find pivot row and swap
            int max = i;
            for (int j = i + 1; j < col; j++) {
                if (Math.abs(A.data[j][i]) > Math.abs(A.data[max][i])) {
                    max = j;
                }
            }
            A.swap(i, max);
            b.swap(i, max);

            // singular
            if (A.data[i][i] == 0.0)
                throw new RuntimeException("MatrixExample is singular.");

            // pivot within b
            for (int j = i + 1; j < col; j++) {
                b.data[j][0] -= b.data[i][0] * A.data[j][i] / A.data[i][i];
            }

            // pivot within A
            for (int j = i + 1; j < col; j++) {
                double m = A.data[j][i] / A.data[i][i];
                for (int k = i + 1; k < col; k++) {
                    A.data[j][k] -= A.data[i][k] * m;
                }
                A.data[j][i] = 0.0;
            }
        }

        // back substitution
        MatrixExample01 x = new MatrixExample01(col, 1);
        for (int j = col - 1; j >= 0; j--) {
            double t = 0.0;
            for (int k = j + 1; k < col; k++) {
                t += A.data[j][k] * x.data[k][0];
            }
            x.data[j][0] = (b.data[j][0] - t) / A.data[j][j];
        }
        return x;

    }

    // print matrix to standard output
    public void show() {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                //System.out.printf("%9.4f\t", data[i][j]);
                System.out.printf("%s\t", data[i][j]);
            }
            System.out.println();
        }
    }

    // test client
    public static void main(String[] args) {
        double[][] d = {
                {
                        1, 2, 3
                }, {
                        4, 5, 6
                }, {
                        7, 8, 9
                }
        };
        MatrixExample01 D = new MatrixExample01(d);
        D.show();
        System.out.println();

        double[][] a = {
                {
                        9, 8, 7
                }, {
                        6, 5, 4
                }, {
                        3, 2, 1
                }
        };
        //MatrixExample A = MatrixExample.random(5, 5);
        MatrixExample01 A = new MatrixExample01(a);
        A.show();
        System.out.println();

        A.swap(1, 2);
        A.show();
        System.out.println();

        MatrixExample01 B = A.transpose();
        B.show();
        System.out.println();

        MatrixExample01 C = MatrixExample01.identity(5);
        C.show();
        System.out.println();

        A.plus(B).show();
        System.out.println();

        B.times(A).show();
        System.out.println();

        // shouldn't be equal since AB != BA in general    
        System.out.println(A.times(B).eq(B.times(A)));
        System.out.println();

        MatrixExample01 b = MatrixExample01.random(5, 1);
        b.show();
        System.out.println();

        MatrixExample01 x = A.solve(b);
        x.show();
        System.out.println();

        A.times(x).show();

    }
}
