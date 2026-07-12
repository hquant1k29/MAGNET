public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String string = "aaabbbbbaccc";
		
    int counter = 1;
		
    StringBuilder result = new StringBuilder();
		    for(int i = 0;
		 i < string.length();
		 i++)  {
		
        char c = string.charAt(i);
			
        if(i + 1 < string.length() && c == string.charAt(i + 1))  {
			
            counter++;
				
        
			} else  {
			 
            result.append(c);
				
            result.append(Integer.toString(counter));
				
            counter = 1;
				
        
			}
    
		}
    System.out.println("result is = " + result.toString());
		

	}


}