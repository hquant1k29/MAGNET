public class GPTCloneBench  {

public static int maxBlock(String str)  {
	
    int maxCount = 0, count = 0;
		
    char prevChar = 0;
		
    for (char c : str.toCharArray())  {
		
        count = (prevChar == c) ? count + 1 : 1;
			
        if (count > maxCount) maxCount = count;
			
        prevChar = c;
			
    
		}
    return maxCount;
		

	}


}