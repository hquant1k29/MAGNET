public class GPTCloneBench  {

public static int calculate(String number1, String number2) {
	
    char [] n1 = number1.toCharArray ();
		
    char [] n2 = number2.toCharArray ();
		
    int result = 0;
		
    for (int i = 0;
		
    i < n1.length;
		 i ++)  {
		
        for (int j = 0;
			
        j < n2.length;
			 j ++)  {
			
            result += (n1 [i] - '0') * (n2 [j] - '0') * (int) Math.pow (10, n1.length + n2.length - (i + j + 2));
				
        
			}
    
		}
    return result;
		 

	}


}