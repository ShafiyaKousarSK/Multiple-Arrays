/*
Given two sorted array of integers, merge these two arrays and print it as the output.

Input Format
First line contains an integer n representing the size of the array 
The Second line consists of a single line containing space-separated integers. 
Third line contains an integer n representing the size of the array 
The Fourth line consists of a single line containing space-separated integers.

Output Format
Print the merged array.

Sample Inputs & Outputs
Sample Input 1:-
3
1 2 3
4
4 5 6 7

Sample Output 1
Merged array: 1 2 3 4 5 6 7

Sample Input 2:-
4
1 2 3 4
5
3 4 5 6 7

Sample Output 2
Merged array: 1 2 3 4 3 4 5 6 7
*/
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int[] b = new int[m];
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        System.out.print("Merged array:");
        for (int i = 0; i < n; i++) {
            System.out.print(" " + a[i]);
        }
        for (int i = 0; i < m; i++) {
            System.out.print(" " + b[i]);
        }
    }
}

