public class GPTCloneBench  {

 static void permute(int currentLevel, String concatenatedString)  {
	
    if (currentLevel == 0)  {
		
        System.out.println(concatenatedString);
			
        return;
			
    
		}
    char[] arr = s.toCharArray();
		
    for (char c : arr)
        permute(currentLevel - 1, concatenatedString + c);
		

	}


}