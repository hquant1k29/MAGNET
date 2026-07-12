public class GPTCloneBench  {

 private static long factorial (int n, int depth)  {
	    
    int number = 1;
		
    if (n <= 1)  {
		
        return number;
			
    
		}
    for (int i = 1;
		 i <= n;
		 i++)  {
		
        System.out.println(i + ": " + number + " * " + n + " = " + number * n);
			
        number *= n;
			
        n--;
			
    
		}
    System.out.println("Total: " + number);
		
    return number;
		

	}


}