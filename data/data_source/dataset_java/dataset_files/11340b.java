public class GPTCloneBench  {

public static int maxBlock (String str)  {
	
    int res = str.isEmpty() ? 0 : 1;
		
    for (int i = 1, counter = 1;
		 i < str.length();
		 i++)  {
		
        res = Math.max(res, counter = (str.charAt(i-1) == str.charAt(i) ? counter + 1 : 1));
			
    
		}
    return res;
		

	}


}