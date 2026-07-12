public class GPTCloneBench  {

public void deleteRecursive(File path)  {
	
    if (path.isDirectory())  {
		
        for (File file : path.listFiles())  {
			
            deleteRecursive(file);
				
        
			}
    
		}
    System.out.println("Deleting " + path);
		
    path.delete();
		

	}


}