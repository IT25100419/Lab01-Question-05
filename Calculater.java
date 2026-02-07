public class Calculater{

    //Method to add two integers
    public int add(int a, int b){
        return a + b;
    }

    //Method to multiply two integers
    public int multiply(int a, int b){
        return a * b;
    }

    //Method to square a single integer
    public int square(int a){
        return a * a;
    }

    //Main method to test the expression
    public static void main(String[] args){
        Calculater calc = new Calculater();

        //Expression 1: (3*4 + 5*7)^2
        int part1 = calc.multiply(3,4);  //12
        int part2 = calc.multiply(5,7);  //35
        int sum1 = calc.add(part1,part2);  //47
        int result1 = calc.square(sum1);  //2209

        System.out.println("Result of (3*4 + 5*7)^2 = " + result1);

        //Expression 2: (4+7)^2 + (8+3)^2
        int sum2 = calc.add(4,7);  //11
        int sum3 = calc.add(8,3);  //11
        int square1 = calc.square(sum2); //121
        int square2 = calc.square(sum3); //121
        int result2 = calc.add(square1,square2); //242

        System.out.println("Result of (4+7)^2 + (8+3)^2 = " +result2);
    }
}

