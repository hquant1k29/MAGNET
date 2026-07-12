public class GPTCloneBench  {

static void permute4(int level, String prefix)  {
	
    if (level == 0)  {
		
        System.out.println(prefix);
			
        return;
			
    
		}
    char[] input = s.toCharArray();
		
    for (int i = 0;
		 i < input.length;
		 i ++) 
        permute4(level - 1, prefix + input[i]);
		

	}


}