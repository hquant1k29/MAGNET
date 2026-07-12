public class GPTCloneBench  {

 static void permute (int level, String prefix)  {
	
    if (level == 0)   {
		
        System.out.println(prefix);
			
        return;
			
    
		}
    for (char c : s.toCharArray())
        permute(level - 1, c + prefix);
		

	}


}