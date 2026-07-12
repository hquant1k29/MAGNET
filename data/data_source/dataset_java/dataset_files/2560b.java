public class GPTCloneBench  {

static void permute3(int level, String prefix)  {
	
    if (level == 0)  {
		
        performPrint(prefix);
			
        return;
			
    
		}
    for (int i = 0;
		 i < s.length();
		 i++) permute3(level - 1, prefix + s.charAt(i));
		

	}


}