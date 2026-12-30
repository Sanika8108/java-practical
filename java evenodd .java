class EvenOdd {
    public static void main(String[] args) {

        int num = 10;

        if (num % 2 == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }
    }
}



class Marks {
    public static void main(String[] args) {
        int marks = 85;

        if (marks >= 75)
            System.out.println("Distinction");
        else if (marks >= 60)
            System.out.println("First Class");
        else if (marks >= 35)
            System.out.println("Pass");
        else
            System.out.println("Fail");
    }
}