public class GPTCloneBench  {

public static void deleteDirectory(File dir)  {
	
    if (dir.isDirectory())  {
		
        for (File child : dir.listFiles())  {
			
            deleteDirectory(child);
				
        
			}
    
		}
    dir.delete();
		

	}


}