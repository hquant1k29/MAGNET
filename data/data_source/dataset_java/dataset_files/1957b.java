public class GPTCloneBench  {

public static void listFilesInFolder (final File folder)  {
	
    for (final File fileEntry : folder.listFiles ())  {
		
        if (fileEntry.isDirectory ())  {
			
            recursiveListFilesInFolder (fileEntry);
				
        
			} else  {
			
            System.out.println (fileEntry.getName ());
				
        
			}
    
		}

	}


}