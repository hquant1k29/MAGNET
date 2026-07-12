public class GPTCloneBench  {

public static void listFilesForFolder (final File directory)  {
	
	if (directory.isDirectory())  {
		
		for (final File item : directory.listFiles())  {
			
			listFilesForFolder (item);
				
		
			}
	
		} else  {
		
		System.out.println(directory.getName());
			
	
		}

	}


}