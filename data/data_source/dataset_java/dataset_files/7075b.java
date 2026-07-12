public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
    String str = "AAABBBBCC";
		
    char currentChar = str.charAt(0);
		
    StringBuilder sb = new StringBuilder();
		
    int charCount = 1;
		 
    for (int i = 1;
		 i < str.length();
		 i++)  {
		 
        char c = str.charAt(i);
			 
        if (c == currentChar)  {
			 
            charCount++;
				 
        
			}
        else  {
			 
            sb.append(currentChar + "" + charCount);
				 
            charCount = 1;
				 
            currentChar = c;
				 
        
			}  
    
		} 
    sb.append(currentChar + "" + charCount);
		 
    System.out.println(sb.toString());
		 

	}


}