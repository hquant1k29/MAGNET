public class GPTCloneBench  {

 public static void main (String [] args) {
	
    String str = "aaabbbbbaccc";
		
    StringBuilder result = new StringBuilder();
		
    int count = 1;
		
    char lastChar = str.charAt(0);
		
    for(int i=1;
		 i<str.length();
		 i++)  {
		
        char currentChar = str.charAt(i);
			
        if(currentChar == lastChar)  {
			
            count++;
				
        
			} else  {
			
            result.append(lastChar);
				
            result.append(count);
				
            lastChar = currentChar;
				
            count = 1;
				
        
			}
    
		}
    result.append(lastChar);
		
    result.append(count);
		
    System.out.println("result is ="+ result);
		

	}


}