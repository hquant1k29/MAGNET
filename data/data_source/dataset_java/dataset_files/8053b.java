public class GPTCloneBench  {

 private static long factorial(int n, int depth)  {
	
    String spaces = repeat(' ', depth);
		
    System.out.print(spaces);
		
    System.out.println("factorial(" + n + ")");
		
    if (n <= 1)  {
		
        System.out.println(spaces + " return 1");
			
        return 1;
			
    
		}
    int multiplier = n;
		
    int iteratedFactorial = factorial(n - 1, depth + 1);
		
    
    while(multiplier > 1)  {
		
        
        iteratedFactorial *= multiplier--;
			
        System.out.print(spaces);
			
        System.out.printf("return %d * %d = %d%n", n, iteratedFactorial, iteratedFactorial);
			 
    
		}
    
    return iteratedFactorial;
		

	}


}