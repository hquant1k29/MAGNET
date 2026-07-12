public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	 
    File [] c = path.listFiles ();
		   
    if (c.length > 0)  {
		 
        System.out.println ("Cleaning out folder:" + path.toString ());
			 
        for (File file : c)  {
			 
            if (file.isDirectory ())  {
				 
                System.out.println ("Deleting file:" + file.toString ());
					 
                deleteRecursive (file);
					 
            
				}
            file.delete ();
				 
        
			}
    
		}
    path.delete ();
		 

	}


}