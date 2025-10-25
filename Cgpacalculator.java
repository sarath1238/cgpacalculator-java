import java.util.Scanner;
public class Cgpacalculator {
    public static void main(String args[]) {
        Scanner ob = new Scanner(System.in);

        System.out.print("Enter the number of Semesters: ");
        int No_of_Semester = ob.nextInt();

        int individual_total_for_each_sem[] = new int[No_of_Semester];
        int Total_no_of_credit_for_all_sem[] = new int[No_of_Semester];

        for (int i = 0; i < No_of_Semester; i++) {
            System.out.println("\nSEMESTER : " + (i + 1));
            System.out.print("Enter the number of Subjects: ");
            int No_of_subject = ob.nextInt();

            String Subject[] = new String[No_of_subject];
            int credit[] = new int[No_of_subject];
            int credit_sum[] = new int[No_of_subject];

            int sum_of_semster = 0;
            int creditsum = 0;

            for (int j = 0; j < No_of_subject; j++) {
                System.out.print("Enter Subject " + (j + 1) + " Grade: ");
                Subject[j] = ob.next();
                System.out.print("Enter Subject " + (j + 1) + " Credit: ");
                credit[j] = ob.nextInt();

                if (Subject[j].equalsIgnoreCase("O"))
                    credit_sum[j] = 10 * credit[j];
                else if (Subject[j].equalsIgnoreCase("A+"))
                    credit_sum[j] = 9 * credit[j];
                else if (Subject[j].equalsIgnoreCase("A"))
                    credit_sum[j] = 8 * credit[j];
                else if (Subject[j].equalsIgnoreCase("B+"))
                    credit_sum[j] = 7 * credit[j];
                else if (Subject[j].equalsIgnoreCase("B"))
                    credit_sum[j] = 6 * credit[j];
                else if (Subject[j].equalsIgnoreCase("C"))
                    credit_sum[j] = 5 * credit[j];
                else
                    credit_sum[j] = 0;

                sum_of_semster += credit_sum[j];
                creditsum += credit[j];
            }

            individual_total_for_each_sem[i] = sum_of_semster;
            Total_no_of_credit_for_all_sem[i] = creditsum;
        }

        int total_sem = 0, total_credit = 0;
        for (int i = 0; i < No_of_Semester; i++) {
            total_sem += individual_total_for_each_sem[i];
            total_credit += Total_no_of_credit_for_all_sem[i];
        }

        double resultcgpa = (double) total_sem / total_credit;
        System.out.println("Total Grade Points : " + total_sem);
        System.out.println("Total Credits: " + total_credit);
        System.out.printf("CGPA: %.2f\n", resultcgpa);
    }
}
