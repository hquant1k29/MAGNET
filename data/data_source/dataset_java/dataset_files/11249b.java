public class GPTCloneBench  {

public void deleteRecursive(File path)  {
	
    if (path.isDirectory())  {
		
        String[] children = path.list();
			
        for (int i = 0;
			 i < children.length;
			 i++)  {
			
            deleteRecursive(new File(path, children[i]));
				
        
			}
    
		}    path.delete();
		

	}


}