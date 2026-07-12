public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    System.out.println ("Deleting folder:" + path.toString ());
		
    File [] c = path.listFiles ();
		
    for (File file : c)  {
		
        if (file.isDirectory ())  {
			
            deleteRecursive (file);
				
            file.delete ();
				
        
			} else  {
			
            file.delete ();
				
        
			}
    
		}
    path.delete ();
		

	}


}