public class GPTCloneBench  {

 static void permute (int currentDepth, String str)  {
	
    if (currentDepth == 0)  {
		
        System.out.println (str);
			
        return;
			
    
		}
    char[] arr = s.toCharArray();
		
    for (int i = 0;
		 i < arr.length;
		 i ++)
        permute (currentDepth - 1, str + arr[i]);
		

	}


}