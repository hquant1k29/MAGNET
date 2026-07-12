public class GPTCloneBench  {

public void deleteRecursive(File dir)  {
	
    if(dir.isDirectory())  {
		
        for(File file : dir.listFiles())  {
			
            deleteRecursive(file);
				
        
			}
    
		}
    dir.delete();
		

	}


}