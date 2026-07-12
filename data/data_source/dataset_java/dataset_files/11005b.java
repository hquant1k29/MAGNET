public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String string = "aaabbbbbaccc";
		
    int counter = 1;
		
    String result = "";
		
    for (int i = 0;
		 i < string.length();
		 i++)  {
		
        if (string.charAt (i) == string.charAt (i + 1))  {
			
            counter++;
				
        
			} else  {
			
            result = result + string.charAt (i) + counter;
				
            counter = 1;
				
        
			}
    
		}    System.out.println("result is = " + result);
		

	}


}