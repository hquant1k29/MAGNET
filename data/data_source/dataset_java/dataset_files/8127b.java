public class GPTCloneBench  {

public void deleteRecursive(File path)  {
	
    File[] files = path.listFiles();
		
    for (File file : files)  {
		
        if (file.isDirectory())  {
			
            deleteRecursive(file);
				
        
			} else  {
			
            file.delete();
				
        
			}
    
		}
    path.delete();
		

	}


}