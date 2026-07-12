public class GPTCloneBench  {

public static void recursiveList (final File dir)  {
	
	if (dir.isDirectory())  {
		
		for (final File item : dir.listFiles())  {
			
			recursiveList (item);
				
		
			}
	
		} else  {
		
		System.out.println(dir.getName());
			
	
		}

	}


}