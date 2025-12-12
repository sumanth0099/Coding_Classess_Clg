import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int R = sc.nextInt();
        int arr[][] = new int[R][];   

        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter number of columns for row " + (i + 1) + ":");
            arr[i] = new int[sc.nextInt()];
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter elements for row " + (i + 1) + ":");
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Your Jagged Array:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
