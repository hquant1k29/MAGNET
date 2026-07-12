public class GPTCloneBench  {

 public static void showFilesInFolder (final File folder)  {
	
    for (final File fileEntry : folder.listFiles())  {
		
           if (fileEntry.isDirectory())  {
			
               showFilesInFolder (fileEntry);
				
           
			} else  {
			
               System.out.println (fileEntry.getName());
				
           
			}
       
		}

	}


}