public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	 
    File [] c = path.listFiles ();
		 
    System.out.println ("Cleaning out folder:" + path.toString ());
		
    for (File file : c)  {
		
        if (file.isFile ())  {
			
            file.delete ();
				
        
			} else  {
			
            System.out.println ("Deleting file:" + file.toString ());
				
            deleteRecursive (file);
				 
        
			}
    
		}
    path.delete ();
		

	}


}