public class GPTCloneBench  {

 private static long factorial(int n, int depth)  {
	
    String spaces = repeat(' ', depth);
		
    System.out.print (spaces);
		
    System.out.println ("factorial(" + n + ")");
		
    if (n <= 1)  {
		 
        System.out.println (spaces + " return 1");
			
        return 1;
			
    
		}
    long fac = n, lesserN;
		 
    for (lesserN = n-1;
		 lesserN > 1;
		 --lesserN )  {
		
        fac *= lesserN;
			
        System.out.print (spaces);
			
        System.out.printf ("return %d * %d = %d%n", n, fac, n * fac);
			
    
		}
    return n * fac;
		

	}


}