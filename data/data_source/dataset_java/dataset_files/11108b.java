public class GPTCloneBench  {

public static boolean deleteDirectory(File dir)  {
	
    if (dir.isDirectory())  {
		
        String[] files = dir.list();
			
        for (String file : files)  {
			
            boolean isDeleted = deleteDirectory(new File(dir, file));
				
            if (!isDeleted)  {
				
                return false;
					
            
				}
        
			}
    
		}
    return dir.delete();
		

	}


}