public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String str = "AAABBBBCC";
		
    int length = str.length();
		    int count = 1;
		
    char currentCharacter = str.charAt(0);
		    StringBuilder stringBuilder = new StringBuilder();
		    for (int i=1;
		 i<length;
		 i++)  {
		
        char newCharacter = str.charAt(i);
			
        
        if (newCharacter == currentCharacter)  {
			
            count++;
				
        
			} else  {
			
            stringBuilder.append(currentCharacter + "" + count);
				
            currentCharacter = newCharacter;
				
            count = 1;
				
        
			}
    
		}
    stringBuilder.append(currentCharacter + "" + count);
		    System.out.println(stringBuilder.toString());
		

	}


}