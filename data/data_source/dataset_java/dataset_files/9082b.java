public class GPTCloneBench  {

 private static long factorial (int n, int depth)  {
	
    String spaces = repeat (' ', depth);
		
    System.out.print (spaces);
		
    System.out.println ("factorial(" + n + ")");
		
    if (n <= 1)  {
		
        System.out.println (spaces + " return 1");
			
        return 1;
			
    
		}
    long fac = 1;
		
    for (int i = n;
		 i > 0;
		 i--)  {
		
        System.out.print(spaces);
			
        long result = i * fac;
			
        System.out.printf ("return %d * %d = %d%n", i, fac, i * fac);
			
        fac = result;
			
    
		}
    return fac;
		

	}


}