public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    Iterator<File> files = Arrays.stream(path.listFiles()).iterator();
		
    while (files.hasNext())  {
		
        File file = files.next();
			
        if (file.isDirectory())  {
			
            deleteRecursive(file);
				
        
			}
        file.delete();
			
    
		}
    path.delete();
		

	}


}