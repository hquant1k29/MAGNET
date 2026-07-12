public class GPTCloneBench  {

 static void permute(int currentLevel, String concatenatedString)  {
	
    if (currentLevel == 0)  {
		
        System.out.println(concatenatedString);
			
        return;
			
    
		}
    for (int i = 0;
		 i < s.length();
		 i ++) 
        permute(currentLevel - 1, s.charAt(i) + concatenatedString);
		

	}


}