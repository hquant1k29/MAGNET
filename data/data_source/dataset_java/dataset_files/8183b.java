public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    File[] files = path.listFiles();
		
    int length = files.length;
		
    for (int i = 0;
		 i < length;
		 i++)  {
		
        File file = files[i];
			
        if(file.isDirectory()) {
			
            deleteRecursive(file);
				
        
			}
        file.delete();
			
    
		}
    path.delete();
		

	}


}