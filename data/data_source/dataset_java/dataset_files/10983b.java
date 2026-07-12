public class GPTCloneBench  {

public void deleteRecursive(File path)  {
	
    System.out.println("Deleting " + path);
		    if (path.isDirectory())  {
		
        for (File child : path.listFiles())  {
			
            deleteRecursive(child);
				
        
			}
    
		}
    path.delete();
		

	}


}