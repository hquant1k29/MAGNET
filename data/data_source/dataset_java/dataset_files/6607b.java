public class GPTCloneBench  {

public void deleteRecursive(File path)  {
	
    File[] files = path.listFiles();
		
    System.out.println("Deleting folder:" + path);
		
    
    for (File file : files)  {
		
        if (file.isDirectory())  {
			
            deleteRecursive(file);
				
        
			}
        file.delete();
			
    
		}
    path.delete();
		

	}


}