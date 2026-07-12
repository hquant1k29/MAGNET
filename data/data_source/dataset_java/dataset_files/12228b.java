public class GPTCloneBench  {

private static int getLengthOfLongestString(String... strings)  {
	
    int maxLength = 0;
		
    for (String string : strings)  {
		
        if (string.length() > maxLength)  {
			
            maxLength = string.length();
				
        
			}
    
		}
    return maxLength;
		

	}


}