class Assignment2_Calculator {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
    
    int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Assignment2_Calculator calc = new Assignment2_Calculator();
        System.out.println("Addition of 2 integers: " + calc.add(2, 3));
        System.out.println("Addition of 2 doubles: " + calc.add(3.4, 4.4));
        System.out.println("Addition of 3 integers: " + calc.add(3, 4, 5));
    }
}
