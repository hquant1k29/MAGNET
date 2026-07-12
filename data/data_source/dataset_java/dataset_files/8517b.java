public class GPTCloneBench  {

 static void permute (int level, String prefix)  {
	
    if (level == 0)  {
		
        System.out.println(prefix);
			
        return;
			
    
		}
    for (int i = 0;
		 i < s.length();
		 i++)  {
		
        char c = s.charAt(i);
			
        permute(level - 1, "" + c + prefix);
			
    
		}

	}


}