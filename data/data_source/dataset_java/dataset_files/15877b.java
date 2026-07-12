public class GPTCloneBench  {

public void deleteRecursive(File path)  {
	
    if (path.isDirectory())  {
		
        File[] files = path.listFiles();
			
        if (files != null)  {
			
            for (File f : files)  {
				
                deleteRecursive(f);
					
            
				}
        
			}
    
		}
    path.delete();
		

	}


}