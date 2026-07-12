public class GPTCloneBench  {

 public static void gatherFilesFromFolder (final File folder)  {
	
    for (final File fileEntry : folder.listFiles())  {
		
           if (fileEntry.isDirectory())  {
			
               gatherFilesFromFolder (fileEntry);
				
           
			} else  {
			
               System.out.println (fileEntry.getName());
				
           
			}
       
		}

	}


}