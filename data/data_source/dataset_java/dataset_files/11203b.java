public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    Iterator<File> iterator = Arrays.asList(path.listFiles()).iterator();
		
    while(iterator.hasNext())  {
		
        File file = iterator.next();
			
        if(file.isDirectory()) {
			
            deleteRecursive (file);
				
        
			}
        file.delete ();
			
    
		}
    path.delete ();
		

	}


}