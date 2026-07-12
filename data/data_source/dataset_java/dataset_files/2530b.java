public class GPTCloneBench  {

 public static void showFilesInDirectory (final File folder)  {
	
    for (final File fileEntry : folder.listFiles())  {
		
           if (fileEntry.isDirectory())  {
			
               showFilesInDirectory (fileEntry);
				
           
			} else  {
			
               System.out.println (fileEntry.getName());
				
           
			}
       
		}

	}


}