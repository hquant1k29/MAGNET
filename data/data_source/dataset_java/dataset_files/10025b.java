public class GPTCloneBench  {

 private static long factorial(int n, int depth)  {
	
    String spaces = repeat(' ', depth);
		
    if (n <= 1)  {
		
        System.out.println(spaces + "return 1");
			
        return 1;
			
    
		}
    long fac = 1;
		
    for (int i = 1;
		 i <= n;
		 i++)  {
		
        long result = i * fac;
			
        System.out.println(spaces + fac +" * "+n+" = "+ result);
			
        fac = result;
			
    
		}
    System.out.println(spaces + "return " + fac);
		
    return fac;
		

	}


}