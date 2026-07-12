public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String firstNumber = "108";
		
    String secondNumber = "84";
		
    char [] n1 = firstNumber.toCharArray ();
		
    char [] n2 = secondNumber.toCharArray ();
		
    int res = 0;
		
    for (int i = 0;
		
    i < n1.length;
		 i ++)  {
		
        for (int j = 0;
			
        j < n2.length;
			 j ++)  {
			
            res += (n1 [i] - '0') * (n2 [j] - '0') * (int) Math.pow (10, n1.length + n2.length - (i + j + 2));
				
        
			}
    
		}
    System.out.println (res);
		

	}


}