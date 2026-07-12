public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
   String str = "AAABBBBCC";
		 
    int length = str.length();
		 
    int i = 0;
		
    int count = 0;
		
    char currentChar;
		
    String result = "";
		
    
    
    while (i < length)  {
		
        currentChar = str.charAt(i);
			
        count = 1;
			 
        while (i+1 < length && currentChar == str.charAt(i+1))  {
			 
            count++;
				
            i++;
				 
        
			} 
        result += currentChar + String.valueOf(count);
			
        i++;
			 
    
		} 
    System.out.println(result);
		 

	}


}