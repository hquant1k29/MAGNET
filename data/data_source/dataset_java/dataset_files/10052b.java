public class GPTCloneBench  {

 private static long factorial(int n, int depth)  {
	
    long result = 1;
		
    System.out.println( repeat(' ', depth) + "factorial(" + n + ")");
		
    if (n <= 1)  {
		
        System.out.println( repeat(' ', depth) + "return 1");
			
        return result;
			
    
		}
    while (n > 1)  {
		
        result *= n;
			
        System.out.println(repeat(' ', depth) + "return " + result);
			
        n--;
			
    
		}
    return result;
		

	}


}