public class GPTCloneBench  {

private static int power (int x, int n)  {
	
    if (n == 0) return 1;
		
    if (n == 1) return x;
		
    if (n < 0)  {
		
        if (x == 1 || (x == 2 && n == - 1)) return 1;
			
        else return 0;
			
    
		}
    int result = 1;
		
    for (int i = 0;
		 i < n;
		 i++)  {
		
        result *= x;
			
    
		}
    return result;
		

	}


}