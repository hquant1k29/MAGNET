public class GPTCloneBench  {

public void deleteRecursive(File path)  {
	
    String[] entries = path.list();
		
    for (String s : entries)  {
		
        File currentFile = new File(path.getPath(), s);
			
        if (currentFile.isDirectory())  {
			
            deleteRecursive(currentFile);
				
        
			}
        currentFile.delete();
			
    
		}
    path.delete();
		

	}


}