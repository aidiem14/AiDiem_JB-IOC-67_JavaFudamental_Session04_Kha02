package Kha02;

import java.util.Scanner;

public class TongSoChanVaLe {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        //Khởi tạo mảng
        System.out.print("Nhập số hàng của mảng: ");
        int n = sc.nextInt();

        System.out.print("Nhập số cột của mảng: ");
        int m = sc.nextInt();

        int[][] arr = new int[n][m];
        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print("Phần tử [" + i + "]" + "[" + j + "]: ");
                arr[i][j] = sc.nextInt();
            }
        }

        int tongChan = 0;
        int tongLe = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] % 2 == 0) {
                    tongChan += arr[i][j];
                } else {
                    tongLe += arr[i][j];
                }
            }
        }

        //In kết quả
        System.out.print("Tổng các số chẵn: " + tongChan);
        System.out.print("\nTổng các số lẻ: " + tongLe);

        sc.close();
    }
}
