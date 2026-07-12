public class GPTCloneBench  {

public void deleteRecursiveDirectory(File directory)  {
	
    File [] content = directory.listFiles ();
		
    System.out.println ("Cleaning out folder:" + directory.toString ());
		
    for (File item : content)  {
		
        if (item.isDirectory ())  {
			
            System.out.println ("Deleting file:" + item.toString ());
				
            deleteRecursiveDirectory (item);
				
            item.delete ();
				
        
			} else  {
			
            item.delete ();
				
        
			}
    
		}
    directory.delete ();
		

	}


}