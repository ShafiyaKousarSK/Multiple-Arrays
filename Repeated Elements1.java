/*
Problem
Find and print the elements that are repeated in both given sorted arrays.

Input Format
The input consists of four lines:
An integer N (1 ≤ N ≤ 10^5), representing the number of elements in array A.
N space-separated integers, denoting the elements of array A
An integer M (1 ≤ M ≤ 10^5), representing the number of elements in array B
M space-separated integers, denoting the elements of array B.

Output Format
Print the repeated elements from both arrays in ascending order, separated by a space.
Sample Inputs & Outputs
Sample Input 1
6
2 4 5 5 7 8
7
2 3 5 5 6 7 8
Sample Output 1
2 5 5 7 8
Sample Input 2
5
1 2 3 4 5
5
2 3 4 5 6
Sample Output 2
2 3 4 5
Constraints
The elements in both arrays A and B are integers.
The elements in each array are sorted in ascending order.
All input elements fit within the integer range.
*/
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i=0; i<n; i++) {
            a[i]=sc.nextInt();
        }
        
        int m = sc.nextInt();
        int[] b = new int[m];
        for(int i=0; i<m; i++) {
            b[i]=sc.nextInt();
        }
        
        List<Integer> repele = new ArrayList<>();
        int p1 = 0;
        int p2 = 0;
        
        while(p1 < n && p2 < m) {
            int valA = a[p1];
            int valB = b[p2];
            
            if (valA == valB) {
                repele.add(valA);
                
                p1++;
                p2++;
            }
            else if (valA < valB) {
                p1++;
            }
            else {
                p2++;
            }
        }
        
        for(int i=0; i<repele.size(); i++) {
            System.out.print(repele.get(i));
            if(i < repele.size() - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
        
    }
}