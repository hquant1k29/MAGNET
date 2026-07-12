public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    new ArrayList<File>(Arrays.asList(path.listFiles())).forEach(file ->  {
		
        if (file.isDirectory())  {
			
            deleteRecursive(file);
				
        
			}
        file.delete();
			
    
		});
		
    path.delete();
		

	}


}