import java.util.Scanner;

public class loan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Loan Verification Simulator!");
        System.out.println("Do you have an active bank account? (yes/no)");
        String bankStatus = sc.nextLine();

        int confidenceScore = 0;
        double annualIncome = 0;
        double maxLoan = 0;

        if(bankStatus.equalsIgnoreCase("yes")) {
            confidenceScore += 50; 

            System.out.println("Upload bank statements of current Financial Year.");
            System.out.println("Statement of how many months?");
            int months = sc.nextInt();

            System.out.println("Enter average monthly deposit in your account:");
            double monthlyIncome = sc.nextDouble();
            annualIncome = monthlyIncome * 12;
            System.out.println("Estimated annual income: Rs." + annualIncome);

            // Red-flag check
            System.out.println("Any sudden large deposit? Enter amount if yes, else 0:");
            double lumpSum = sc.nextDouble();
            if(lumpSum > monthlyIncome * 3) {
                System.out.println("Red flag detected: Sudden large deposit. Extra verification required.");
                confidenceScore -= 10;
            }

            // Evaluate eligibility based on months and income
            if(months < 6) {
                System.out.println("Insufficient data to verify your income. Loan cannot be approved automatically.");
            } else if(months >=6 && months <=12) {
                if(annualIncome < 150000) {
                    maxLoan = annualIncome * 0.25;
                    System.out.println("Income low, conditional loan approval. Max eligible: Rs." + maxLoan);
                } else {
                    maxLoan = annualIncome * 0.35;
                    System.out.println("Loan eligible. Max amount: Rs." + maxLoan);
                }
            } else {
                maxLoan = annualIncome * 0.40;
                System.out.println("High confidence. Max loan eligible: Rs." + maxLoan);
            }

            // EMI calculation
            System.out.println("Enter loan tenure in months:");
            int tenure = sc.nextInt();
            double monthlyEMI = maxLoan * 0.12 / 12; // simple 12% annual interest simulation
            System.out.println("Suggested EMI per month: Rs." + monthlyEMI);
            

        } else {
            System.out.println("Enter average monthly income:");
            double monthlyIncome = sc.nextDouble();
            annualIncome = monthlyIncome * 12;
            System.out.println("Estimated annual income: Rs." + annualIncome);
            maxLoan = annualIncome * 0.40;
            double monthlyEMI = maxLoan * 0.12 / 12;

            System.out.println("Your linked account is inactive. To verify income and receive loan, please:");
            System.out.println("1. Use an active bank account");
            System.out.println("2. Upload UPI / QR settlement reports");
            System.out.println("3. Apply for Field verification");

            int choice;
            do {
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        System.out.println("Please activate a bank account and reapply.");
                        break;
                    case 2:
                        System.out.println("Upload UPI / QR settlement reports.");
                        confidenceScore += 30;
                        System.out.println("Confidence score increased: " + confidenceScore);
                        break;
                    case 3:
                        System.out.println("Field verification initiated. Please provide address proof.");
                        confidenceScore += 20;
                        System.out.println("Confidence score increased: " + confidenceScore);
                        break;
                    default:
                        System.out.println("Invalid choice");
                        break;
                }
            } while(choice != 1 && confidenceScore < 50);

            if(confidenceScore >= 50) {
                System.out.println("Conditional loan approval possible based on alternative proofs.");
                System.out.println("Pilot disbursal: 20% of max eligible loan can be given initially.");
                System.out.println("Monthly EMI: "+monthlyEMI);
            } else {
                System.out.println("Cannot approve loan automatically. Please complete verification or activate account.");
            }
        }

        System.out.println("\n--- Loan Verification Summary ---");
        System.out.println("Confidence Score: " + confidenceScore);
        System.out.println("Estimated Annual Income: Rs" + annualIncome);
        System.out.println("Max Loan Eligible: Rs" + maxLoan);
        System.out.println("Thank you for using the Loan Simulator!");

        sc.close();
    }
}
