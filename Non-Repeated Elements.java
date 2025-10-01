/*Problem
Find and print the elements that are not repeated in two sorted arrays. Print the result in sorted array
Input Format:
The input consists of four lines:

The first line contains an integer N, representing the number of elements in array A.
The second line contains N space-separated integers, denoting the elements of array A.
The third line contains an integer M, representing the number of elements in array B.
The fourth line contains M space-separated integers, denoting the elements of array B.

Output Format
Print the elements that are not repeated in either array A or B, separated by a space.

Sample Inputs & Outputs
Sample Input 1:
5
1 2 3 4 5
6
2 4 6 8 10 12

Sample Output 1
1 3 5 6 8 10 12

Sample Input 2
4
2 4 6 8
5
4 6 8 10 12

Sample Output 2
2 10 12
Constraints
1 ≤ N, M ≤ 10^5
*/

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n1 = sc.nextInt();
        int[] a = new int[n1]; 
        for (int i = 0; i < n1; i++) {
            a[i] = sc.nextInt();
        }
        
        int n2 = sc.nextInt();
        int[] b = new int[n2]; 
        for (int i = 0; i < n2; i++) {
            b[i] = sc.nextInt();
        }
        
        Set<Integer> setA = new HashSet<>();
        Set<Integer> setB = new HashSet<>();
        
        for (int num : a) {
            setA.add(num);
        }
        
        for (int num : b) {
            setB.add(num);
        }
        
        Set<Integer> nonrep = new TreeSet<>();
        
        for (int num : setA) { 
            if (!setB.contains(num)) {
                nonrep.add(num);
            }
        }
        
        for (int num : setB) {
            if (!setA.contains(num)) {
                nonrep.add(num);
            }
        }
        
        for (int num : nonrep) {
            System.out.print(num + " ");
        }
    }
}