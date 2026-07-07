// Write a program to print an array after changing the rows and columns 
// of a given two-dimensional array.


import java.util.Scanner;

public class Slip4_Q1 {
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int[][] arr= new int[10][10], temp = new int[10][10];

        int row, colum;

        System.out.println("Enter: Rows colum ");
        row = sc.nextInt(); colum = sc.nextInt();


        System.out.println("Enter Value: ");
        for(int i=0; i<row; i++ ){
            for(int j=0; j<colum; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i=0; i<colum; i++ ){
            for(int j=0; j<row; j++){
                temp[i][j] = arr[j][i];
            }
        }

        arr = temp;

        for(int i=0; i<colum; i++ ){
            for(int j=0; j<row; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();

    }
    
}
