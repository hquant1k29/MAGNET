public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    for (File file : path.listFiles ())  {
		
        if (file.isDirectory ())  {
			
            deleteRecursive (file);
				
            System.out.println ("Folder deleted:" + file.toString ());
				
        
			}
        file.delete ();
			
    
		}
    path.delete ();
		
    System.out.println ("Folder cleaned:" + path.toString ());
		

	}


}