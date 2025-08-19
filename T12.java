import java.util.Arrays;
import java.util.Scanner;

public class T12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter t ");
        int T = sc.nextInt(); //

        for (int t = 0; t < T; t++) {
            System.out.println("enter N ");

            int N = sc.nextInt(); // n
            int[] songs = new int[N];
            for (int i = 0; i < N; i++) {
                songs[i] = sc.nextInt(); // leng
            }
            System.out.println("enter K ");
            int K = sc.nextInt(); // 

            int edLength = songs[K - 1]; //

            Arrays.sort(songs); // so

            // fi
            int newPosition = 0;
            for (int i = 0; i < N; i++) {
                if (songs[i] == edLength) {
                    newPosition = i + 1; // 
                    break;
                }
            }

            System.out.println("result "+ newPosition);
        }

        sc.close();
    }
}
