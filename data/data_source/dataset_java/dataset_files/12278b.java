public class GPTCloneBench  {

public static int maxBlock(String str)  {
	
    int max = 0, count = 0;
		
    char[] chars = str.toCharArray();
		
    for (int i = 0;
		 i < chars.length-1;
		 i++)  {
		
        count = chars[i] == chars[i+1] ? count + 1 : 0;
			
        if (count > max) max = count;
			
    
		}
    return max + 1;
		

	}


}