package com.ge;

final public class MatrixExample02 {

    private final int row; // number of rows
    private final int col; // number of columns
    private final int[][] data; // M-by-N array

    // create M-by-N matrix of 0's
    public MatrixExample02(int M, int N) {
        this.row = M;
        this.col = N;
        data = new int[M][N];
    }

    // create matrix based on 2d array
    public MatrixExample02(int[][] data) {
        row = data.length;
        col = data[0].length;
        this.data = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                this.data[i][j] = data[i][j];
            }
        }
    }

    // copy constructor
    private MatrixExample02(MatrixExample02 A) {
        this(A.data);
    }

    // create and return the N-by-N identity matrix
    public static MatrixExample02 identity(int N) {
        MatrixExample02 I = new MatrixExample02(N, N);
        for (int i = 0; i < N; i++) {
            I.data[i][i] = 1;
        }
        return I;
    }

    // swap rows i and j
    private void swap(int i, int j) {
        int[] temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }

    // create and return the transpose of the invoking matrix
    public MatrixExample02 transpose() {
        MatrixExample02 A = new MatrixExample02(col, row);
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                A.data[j][i] = this.data[i][j];
            }
        }
        return A;
    }

    // return C = A + B
    public MatrixExample02 plus(MatrixExample02 B) {
        MatrixExample02 A = this;
        if (B.row != A.row || B.col != A.col) {
            throw new RuntimeException("Illegal matrix dimensions.");
        }
        MatrixExample02 C = new MatrixExample02(row, col);
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                C.data[i][j] = A.data[i][j] + B.data[i][j];
            }
        }
        return C;
    }

    // return C = A - B
    public MatrixExample02 minus(MatrixExample02 B) {
        MatrixExample02 A = this;
        if (B.row != A.row || B.col != A.col) {
            throw new RuntimeException("Illegal matrix dimensions.");
        }
        MatrixExample02 C = new MatrixExample02(row, col);
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                C.data[i][j] = A.data[i][j] - B.data[i][j];
            }
        }
        return C;
    }

    // does A = B exactly?
    public boolean eq(MatrixExample02 B) {
        MatrixExample02 A = this;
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
    public MatrixExample02 times(MatrixExample02 B) {
        MatrixExample02 A = this;
        if (A.col != B.row) {
            throw new RuntimeException("Illegal matrix dimensions.");
        }
        MatrixExample02 C = new MatrixExample02(A.row, B.col);
        for (int i = 0; i < C.row; i++) {
            for (int j = 0; j < C.col; j++) {
            	C.data[i][j] = (A.data[i][j] * B.data[i][j]);
            }
        }
        return C;
    }

    // return x = A^-1 b, assuming A is square and has full rank
    public MatrixExample02 solve(MatrixExample02 rhs) {
        if (row != col || rhs.row != col || rhs.col != 1)
            throw new RuntimeException("Illegal matrix dimensions.");

        // create copies of the data
        MatrixExample02 A = new MatrixExample02(this);
        MatrixExample02 b = new MatrixExample02(rhs);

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
                int m = A.data[j][i] / A.data[i][i];
                for (int k = i + 1; k < col; k++) {
                    A.data[j][k] -= A.data[i][k] * m;
                }
                A.data[j][i] = 0;
            }
        }

        // back substitution
        MatrixExample02 x = new MatrixExample02(col, 1);
        for (int j = col - 1; j >= 0; j--) {
            int t = 0;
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
        int[][] d = {
                {
                    1, 2, 3
                }, {
                    4, 5, 6
                }, {
                    7, 8, 9
                }
        };
        MatrixExample02 D = new MatrixExample02(d);
        D.show();
        System.out.println();

        int[][] a = {
                {
                    9, 8, 7
                }, {
                    6, 5, 4
                }, {
                    3, 2, 1
                }
        };
        MatrixExample02 A = new MatrixExample02(a);
        A.show();
        System.out.println();

//        A.swap(1, 2);
//        A.show();
//        System.out.println();

//        MatrixExample02 B = A.transpose();
//        B.show();
//        System.out.println();

//        MatrixExample02 C = MatrixExample02.identity(5);
//        C.show();
//        System.out.println();

        A.plus(D).show();
        System.out.println();

        A.minus(D).show();
        System.out.println();

        D.times(A).show();
        System.out.println();

        // shouldn't be equal since AB != BA in general    
        System.out.println(A.times(D).eq(D.times(A)));
        System.out.println();

        MatrixExample02 x = A.solve(D);
        x.show();
        System.out.println();

        A.times(x).show();

    }
}
