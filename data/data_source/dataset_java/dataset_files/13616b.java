public class GPTCloneBench  {

 private static long factorial(int n, int depth)  {
	
    String spaces = repeat(' ', depth);
		
    System.out.print (spaces);
		
    System.out.println("factorial(" + n + ")");
		
    if (n <= 1)  {
		
        System.out.println(spaces + " return 1");
			
        return 1;
			
    
		}
    int iterator = n;
		
    long fac = 1;
		
    while (iterator > 0)  {
		
        long result = iterator * fac;
			
        System.out.print(spaces);
			
        System.out.printf("return %d * %d = %d%n", iterator, fac, result);
			 
        fac = result;
			
        iterator--;
			
    
		}
    return fac;
		

	}


}