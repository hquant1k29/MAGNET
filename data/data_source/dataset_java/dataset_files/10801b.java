public class GPTCloneBench  {

 
public static void main (String [] args)  {
	
    String string = "aaabbbbbaccc";
		
    int counter = 1;
		
    String result = "";
		
    char current;
		
    
    for(int i = 0;
		 i < string.length();
		 i++)  {
		
        current = string.charAt(i);
			
        if(i + 1 < string.length() && current == string.charAt(i + 1))  {
			
            counter++;
				
        
			} else  {
			
            result += current + "" + counter;
				
            counter = 1;
				
        
			}
    
		}    System.out.println("result is = " + result);
		

	}


}