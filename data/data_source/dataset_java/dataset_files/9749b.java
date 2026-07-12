public class GPTCloneBench  {

private static long factorial (int n, int depth)  {
	
    String spaces = repeat (' ', depth);
		
    System.out.print (spaces);
		
    System.out.println ("factorial(" + n + ")");
		
    if (n == 0)  {
		
        System.out.println (spaces + " return 0");
			
        return 0;
			
    
		}
    if (n == 1)  {
		
        System.out.println (spaces + " return 1");
			
        return 1;
			
    
		}
    if (n > 1)  {
		
        long fac = factorial (n - 1, depth + 1);
			
        long result = n * fac;
			
        System.out.print (spaces);
			
        System.out.printf ("return %d * %d = %d%n", n, fac, result);
			
        return result;
			
    
		}

	}


}