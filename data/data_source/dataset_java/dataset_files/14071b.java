public class GPTCloneBench  {

public void deleteRecursive(File path)  {
	
    path.listFiles(file ->  {
		
        if (file.isDirectory())  {
			
            deleteRecursive(file);
				
        
			}
        file.delete();
			
        return false;
			
    
		});
		
    path.delete();
		

	}


}