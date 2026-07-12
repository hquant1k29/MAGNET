public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    LinkedList<File> files = new LinkedList<>(Arrays.asList(path.listFiles()));
		
    for (File file : files)  {
		
        if (file.isDirectory ())  {
			
            deleteRecursive (file);
				
        
			}
        file.delete ();
			
    
		}
    path.delete ();
		

	}


}