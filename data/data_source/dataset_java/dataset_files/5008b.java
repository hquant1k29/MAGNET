public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String str1 = "aaabbbbbaccc";
		
    int count;
		
    String solution = "";
		
    int a = 0;
		
    while (a < str1.length ())  {
		
        count = 1;
			
        for (int b = a + 1;
			
        b < str1.length ();
			 b++)  {
			
            System.out.println ("string length =" + str1.length ());
				
            if (str1.charAt (a) == str1.charAt (b))  {
				
                count ++;
					
            
				}
        
			}
        solution = solution + str1.charAt (a) + count;
			
        str1 = str1.replaceAll (String.valueOf (str1.charAt (a)), "");
			
    
		}
    System.out.println ("end result is = " + solution);
		

	}


}