import java.util.Scanner;

class sw {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int w, n;
        int[] frame = new int[50];

        System.out.println("Enter the window size");
        w = sc.nextInt();
        System.out.println("Enter the number of frames");
        n = sc.nextInt();
        System.out.println("Enter frame numbers:");
        for (int i = 0; i < n; i++) {
            frame[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i += w) {
            System.out.println("\nFrames sent:");
            for (int j = i; j < i + w && j < n; j++) {
                System.out.print(frame[j] + " ");
            }
            System.out.println("ACK Received");
        }
        System.out.println("\nAll frames are sent");
        sc.close();
    }
}