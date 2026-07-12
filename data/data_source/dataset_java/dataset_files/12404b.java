public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String string = "aaabbbbbaccc";
		                   
    String result = "";
		
    int counter = 1;
		    for (int i = 0;
		 i < string.length();
		 i++)  {
		
        if (i == 0)  {
			
            counter = 1;
				
        
			}
        else  {
			
            if (string.charAt(i) == string.charAt(i-1))  {
				
                counter++;
					
            
				}
            else  {
				
                result = result + string.charAt(i - 1) + counter ;
					
                counter = 1;
					
            
				}
        
			}    
		}
    result = result + string.charAt (string.length() - 1) + counter;
		    System.out.println("result is = " + result);
		

	}


}