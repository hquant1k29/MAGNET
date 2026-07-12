public class GPTCloneBench  {

 static void permute (int count, String builder)  {
	
    if (count == 0)  {
		
        System.out.println (builder);
			
        return;
			
    
		}
    for (int i = 0;
		 i < s.length();
		 i++)
        permute(count - 1, builder + s.charAt(i));
		

	}


}