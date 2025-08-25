package matrix2DArray;

public class Matrix {
	
	int[][] data;
	int rows;
	int cols;

	 public Matrix(int[][] data) {
	        this.rows = data.length;
	        this.cols = data[0].length;
	        this.data = new int[rows][cols];

	       
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                this.data[i][j] = data[i][j];
	            }
	        }
	    }


	    public Matrix add(Matrix other) {
	        if (this.rows != other.rows || this.cols != other.cols) {
	            System.out.println("Addition not possible! Dimensions must match.");
	            return null;
	        }
	        int[][] result = new int[rows][cols];
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                result[i][j] = this.data[i][j] + other.data[i][j];
	            }
	        }
	        return new Matrix(result);
	    }


	    public Matrix subtract(Matrix other) {
	        if (this.rows != other.rows || this.cols != other.cols) {
	            System.out.println("Subtraction not possible! Dimensions must match.");
	            return null;
	        }
	        int[][] result = new int[rows][cols];
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                result[i][j] = this.data[i][j] - other.data[i][j];
	            }
	        }
	        return new Matrix(result);
	    }


	    public Matrix multiply(Matrix other) {
	        if (this.cols != other.rows) {
	            System.out.println("Multiplication not possible! (A.cols must equal B.rows)");
	            return null;
	        }
	        int[][] result = new int[this.rows][other.cols];

	        for (int i = 0; i < this.rows; i++) {
	            for (int j = 0; j < other.cols; j++) {
	                for (int k = 0; k < this.cols; k++) {
	                    result[i][j] += this.data[i][k] * other.data[k][j];
	                }
	            }
	        }
	        return new Matrix(result);
	    }


	    public Matrix transpose() {
	        int[][] result = new int[cols][rows];
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                result[j][i] = data[i][j];
	            }
	        }
	        return new Matrix(result);
	    }
	    
	    public void printMatrix() {
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                System.out.print(data[i][j] + " ");
	            }
	            System.out.println();
	        }
	    }
}
