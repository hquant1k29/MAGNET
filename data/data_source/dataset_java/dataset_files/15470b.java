public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    Deque<File> files = new ArrayDeque<>(Arrays.asList(path.listFiles()));
		
    while (!files.isEmpty())  {
		
        File file = files.pop();
			
        if (file.isDirectory())  {
			
            deleteRecursive(file);
				
        
			}
        file.delete();
			
    
		}
    path.delete();
		

	}


}