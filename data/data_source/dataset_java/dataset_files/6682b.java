public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String str = "AAABBBBCC";
		
    int length = str.length();
		
    StringBuilder sb = new StringBuilder();
		
    char currentChar = str.charAt(0);
		
    int count = 1;
		
    for (int i = 1;
		 i < length;
		 i++)  {
		
        if (str.charAt(i) == currentChar)  {
			
            count++;
				
        
			} else  {
			
            sb.append(currentChar + "" + count);
				
            currentChar = str.charAt(i);
				
            count = 1;
				
        
			}
    
		}
    sb.append(currentChar + "" + count);
		
    System.out.println(sb.toString());
		

	}


}