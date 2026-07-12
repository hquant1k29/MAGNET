public class GPTCloneBench  {

 private static long factorial (int n, int depth)  {
	
    String spaces = repeat (' ', depth);
		
    System.out.println (spaces + "factorial(" + n + ")");
		
    if (n <= 1)  {
		
        System.out.println (spaces + " return 1");
			
        return 1;
			
    
		}
    int fac = 1;
		
    while(n>1) {
		
        fac=fac*n;
			
        System.out.println(spaces+ fac +" * "+n+" = "+ fac);
			
        n--;
			
    
		}
    System.out.println(spaces + "return " + fac);
		
    return fac;
		

	}


}