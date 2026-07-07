// Write a menu driven program to perform the following operations on 
// multidimensional array ie matrices

//Addition Multiplication Exit

import java.util.*;

public class Slip5_Q2 {

    public static void Multiplication(int row, int colum, int[][] matrix1, int[][] matrix2){


        int[][] mul = new int[10][10];

        for(int i=0; i<row; i++ ){
            int curr = 0;
            for(int j=0; j<colum; j++){
                curr += matrix1[i]
            }
            System.out.println();
        }

    }

    public static void addition(int row, int colum, int[][] matrix1, int[][] matrix2){

        System.out.println("Addition of matrix is: ");
        for(int i=0; i<row; i++ ){
            for(int j=0; j<colum; j++){
                System.out.print(matrix1[i][j] + matrix2[i][j]+ " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[][] matrix1 = new int[10][10], matrix2 = new int[10][10];
        int row, colum;

        System.out.println("Enter: Rows colum for matrix 1 ");
        row = sc.nextInt(); colum = sc.nextInt();


        System.out.println("Enter Values for matrix 1'st: ");
        for(int i=0; i<row; i++ ){
            for(int j=0; j<colum; j++){
                matrix1[i][j] = sc.nextInt();
            }
        }


        System.out.println("Enter Values for Matrix 2'nd: ");
        for(int i=0; i<row; i++ ){
            for(int j=0; j<colum; j++){
                matrix2[i][j] = sc.nextInt();
            }
        }


        addition(row, colum, matrix1, matrix2);

    }

}
