import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        ArrayList<Double> TestAvgList = new ArrayList<>();

        System.out.println("tell me the # of test grades you want to enter:");
        int numOftests = scanner.nextInt();
        scanner.nextLine();

        for(int i = 1; i<= numOftests; i++){

            System.out.print("Enter grade #" + i +": ");
            Double Grade = scanner.nextDouble();
            TestAvgList.add(Grade);

        }
        System.out.println(TestAvgList);
        int testsum = 0;
        for (Double testnum : TestAvgList) {
            testsum += testnum;
        }

        double test_average = (double)testsum / TestAvgList.size();
        System.out.println("Average: " + test_average);

        ArrayList<Double> HwAvgList = new ArrayList<>();

        System.out.println("tell me the # of hw grades you want to enter:");
        int numOfHW = scanner.nextInt();
        scanner.nextLine();

        for(int i = 1; i<= numOfHW; i++){
            System.out.print("Enter hw #" + i +": ");
            Double Grade = scanner.nextDouble();
            HwAvgList.add(Grade);
        }
        System.out.println(HwAvgList);
        int hwsum = 0;
        for (Double hwnum: HwAvgList) {
            hwsum += hwnum;
        }

        double hw_average = (double)hwsum / HwAvgList.size();
        System.out.println("Average: " + hw_average);

                ArrayList<Double> QuizAvgList = new ArrayList<>();

        System.out.println("tell me the # of quiz grades you want to enter:");
        int numOfQuizzes = scanner.nextInt();
        scanner.nextLine();

        for(int i = 1; i<= numOfQuizzes; i++){
            System.out.print("Enter hw #" + i +": ");
            Double Grade = scanner.nextDouble();
            QuizAvgList.add(Grade);
        }
        System.out.println(QuizAvgList);
        int quizsum = 0;
        for (Double quiznum: QuizAvgList) {
            quizsum += quiznum;
        }

        double quiz_average = (double)quizsum / QuizAvgList.size();
        System.out.println("Average: " + quiz_average);

        System.out.println("What percent of your grade are tests worth?(0.xx)");
        double testworth = scanner.nextDouble();
        System.out.println("What percent of your grade are homeworks worth?(0.xx)");
        double hwworth = scanner.nextDouble();
        System.out.println("What percent of your grade are quizzes worth?(0.xx)");
        double quizworth = scanner.nextDouble();

        double effectivetest = testworth * test_average;
        double effectivehw = hwworth * hw_average;
        double effectivequiz = quizworth * quiz_average;

        double class_average = effectivetest + effectivehw + effectivequiz;

        System.out.println("Your class average is:" + class_average + "%");

        char LetterGrade;
        if (class_average >=90){
            LetterGrade = 'A';
        } else if (class_average >= 80){
            LetterGrade = 'B';
        } else if (class_average >= 70){
            LetterGrade = 'C';
        } else {
            LetterGrade = 'D';
        }

        System.out.println("You have a(n) " + LetterGrade + " in the class!");
      scanner.close();

      ArrayList<String> CongratulationList = new ArrayList<>();
        CongratulationList.add("Wow, you are smart!");
        CongratulationList.add("Well Done!");
        CongratulationList.add("Outstanding!");
        CongratulationList.add("Fantastic!");
        CongratulationList.add("You're brilliant!");
        CongratulationList.add("Hats off to you!");
        CongratulationList.add("You're an academic weapon.");
        CongratulationList.add("Great work!");
        
        Random random = new Random();

        int randomIndex = random.nextInt(CongratulationList.size());

        String randomPhrase = CongratulationList.get(randomIndex);

        System.out.println(randomPhrase);

    }
}
