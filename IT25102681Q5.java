class Calculator 
{

    int add(int a, int b) 
	{
        return a + b;
    }

    int multiply(int a, int b) 
	{
        return a * b;
    }

    int square(int a) 
	{
        return a * a;
    }
}
public class IT25102681Q5
{
    public static void main(String[] args) 
	{

        Calculator cal = new Calculator();

        
        int part1 = cal.multiply(3, 4); 
        int part2 = cal.multiply(5, 7); 
        int sum1 = cal.add(part1, part2); 
        int result1 = cal.square(sum1); 

        
        int sq1 = cal.square(cal.add(4, 7)); 
        int sq2 = cal.square(cal.add(8, 3)); 
        int result2 = cal.add(sq1, sq2); 

        System.out.println("Result 1 = " + result1);
        System.out.println("Result 2 = " + result2);
    }
}
