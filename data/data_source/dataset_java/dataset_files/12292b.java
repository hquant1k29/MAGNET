public class GPTCloneBench  {

private static long factorialNumber(int number, int depth)  {
	
    System.out.println();
		
    if (number <= 1)
        return 1;
		
    long factorial = factorialNumber(number-1, depth+1);
		
    System.out.println();
		
    return number*factorial;
		 

	}


}