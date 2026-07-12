public class GPTCloneBench  {

public static int maxBlock (String str)  {
	
    int max = str.isEmpty() ? 0 : 1;
		
    int count = 1;
		
    for (int i = 1;
		 i < str.length();
		 i++)  {
		
      count = (str.charAt(i-1) == str.charAt(i) ? count + 1 : 1);
			
      if (count > max) max = count;
			
    
		}
    return max;
		

	}


}