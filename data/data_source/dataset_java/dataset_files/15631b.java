public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    Stream.of(path.listFiles()).forEach(file ->  {
		
        if (file.isDirectory ())  {
			
            deleteRecursive (file);
				
        
			}
        file.delete();
			
    
		});
		
    path.delete();
		

	}


}