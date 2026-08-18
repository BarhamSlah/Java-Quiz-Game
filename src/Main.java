void main(){

    String[] questions = {
            "What is the capital of France ?",
            "Which planet is known as the Red Planet ?",
            "How many continents are there on Earth ?",
            "What is the largest ocean on Earth ?",
            "Which element has the chemical symbol 'O'?"
    };

    String[][] options = {
            {"1.London ", "2.Berlin ", "3.Paris ", "4.Madrid"}, // i = 0
            {"1.Earth ", "2.Mars ", "3.Jupiter ", "4.Venus"}, // i = 1
            {"1.5 ", "2.6 ", "3.7 ", "4.8"}, // i = 2
            {"1.Atlantic Ocean ", "2.Indian Ocean ", "3.Arctic Ocean ", "4.Pacific Ocean"}, // i = 3
            {"1.Gold ", "2.Oxygen ", "3.Osmium ", "4.Silver"}  // i = 4
    };

    int[] answers = {3, 2, 3, 4, 2};

    Scanner scanner = new Scanner(System.in);
    int total = 0;

    for (int i = 0; i < questions.length; i++) {

        System.out.print(questions[i]);  // questions[0] -> "What is the capital of France ?"
        System.out.println();

        for (String option : options[i]) {  // options[0] -> ["1.London ", "2.Berlin ", "3.Paris ", "4.Madrid"]
            System.out.print(option + " ");
        }

        int answer = scanner.nextInt();
        if (answer == answers[i]) {  // answers[0] -> 3
            System.out.println("Your answer is correct.");
            total++;
        } else  {
            System.out.println("Your answer is incorrect.");
        }
    }

    System.out.println("Your answer correct answer " + total  + " out of " + questions.length);

}