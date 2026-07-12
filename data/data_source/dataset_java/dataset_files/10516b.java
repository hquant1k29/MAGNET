public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    File [] files = path.listFiles();
		
    int len = files.length;
		
    for (int i = 0;
		 i < len;
		 i++)  {
		
        if (files[i].isDirectory ())  {
			
            deleteRecursive (files[i]);
				
        
			}
        files[i].delete ();
			
    
		}
    path.delete ();
		

	}


}