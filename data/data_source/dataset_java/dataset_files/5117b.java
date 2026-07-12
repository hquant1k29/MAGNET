public class GPTCloneBench  {

public static void listFilesForFolder (final File folder)  {
	
    for (final File fileEntry : folder.listFiles ())  {
		
        if (fileEntry.isDirectory ())  {
			
            recursiveListFilesForFolder (fileEntry);
				
        
			} else  {
			
            System.out.println (fileEntry.getName ());
				
        
			}
    
		}

	}


}