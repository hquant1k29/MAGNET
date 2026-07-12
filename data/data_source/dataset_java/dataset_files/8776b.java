public class GPTCloneBench  {

public void deleteRecursive(File path)  {
	
    for (File file : path.listFiles())  {
		
        if (file.isDirectory())  {
			
            deleteRecursive(file);
				
            file.delete();
				
        
			} else  {
			
            file.delete();
				
        
			}
    
		}
    path.delete();
		

	}


}