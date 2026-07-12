public class GPTCloneBench  {

 private static long factorial(int n, int depth)  {
	
    String spaces = repeat(' ', depth);
		
    System.out.print(spaces);
		
    System.out.println("factorial(" + n + ")");
		
    if (n <= 1)  {
		
        System.out.println(spaces + " return 1");
			
        return 1;
			
    
		}
    long fac = 1;
		
    int currentN = n;
		
    while (currentN > 1)  {
		
        System.out.print(spaces);
			
        long result = currentN * fac;
			
        System.out.printf("return %d * %d = %d%n", currentN, fac, result);
			
        fac = result;
			
        currentN--;
			
    
		}
    return fac;
		

	}


}