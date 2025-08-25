package matrix2DArray;

public class Main {

	public static void main(String[] args) {
        int[][] arr1 = { {1, 2, 3}, {4, 5, 6} };
        int[][] arr2 = { {7, 8, 9}, {10, 11, 12} };

        Matrix m1 = new Matrix(arr1);
        Matrix m2 = new Matrix(arr2);

        System.out.println("Matrix 1:");
        m1.printMatrix();

        System.out.println("Matrix 2:");
        m2.printMatrix();

        System.out.println("Addition:");
        Matrix sum = m1.add(m2);
        if (sum != null) { 
        	sum.printMatrix();
        }

        System.out.println("Subtraction:");
        Matrix diff = m1.subtract(m2);
        if (diff != null) {
        	diff.printMatrix();
        }

        System.out.println("Transpose of Matrix 1:");
        Matrix t1 = m1.transpose();
        t1.printMatrix();

        
        int[][] arr3 = { {1, 2}, {3, 4}, {5, 6} }; // 3x2
        Matrix m3 = new Matrix(arr3);

        System.out.println("Multiplication (m1 x m3):");
        Matrix mul = m1.multiply(m3);
        if (mul != null) {
        	mul.printMatrix();
        }
    
	}

}
