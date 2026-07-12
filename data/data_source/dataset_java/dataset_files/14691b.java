public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    if (path.isDirectory())  {
		
        for (File child : path.listFiles())  {
			
            deleteRecursive(child);
				
        
			}
    
		}
    path.delete();
		

	}


}