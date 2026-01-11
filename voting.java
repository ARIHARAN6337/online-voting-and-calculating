import java.util.Scanner;

public class VotingSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] votes = new int[3];   // votes for 3 candidates
        boolean[] voted = new boolean[5]; // 5 voters allowed

        while (true) {
            System.out.println("\n--- ONLINE VOTING SYSTEM ---");
            System.out.println("1. Vote");
            System.out.println("2. View Results");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Voter ID (1-5): ");
                    int voterId = sc.nextInt();

                    if (voterId < 1 || voterId > 5) {
                        System.out.println("Invalid Voter ID!");
                    } else if (voted[voterId - 1]) {
                        System.out.println("You have already voted!");
                    } else {
                        System.out.println("Candidates:");
                        System.out.println("1. Candidate A");
                        System.out.println("2. Candidate B");
                        System.out.println("3. Candidate C");
                        System.out.print("Choose candidate (1-3): ");
                        int candidate = sc.nextInt();

                        if (candidate < 1 || candidate > 3) {
                            System.out.println("Invalid candidate!");
                        } else {
                            votes[candidate - 1]++;
                            voted[voterId - 1] = true;
                            System.out.println("Vote cast successfully!");
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n--- VOTING RESULTS ---");
                    System.out.println("Candidate A: " + votes[0] + " votes");
                    System.out.println("Candidate B: " + votes[1] + " votes");
                    System.out.println("Candidate C: " + votes[2] + " votes");
                    break;

                case 3:
                    System.out.println("Thank you for using the Voting System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
