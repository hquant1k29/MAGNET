public class GPTCloneBench  {

 public static void enumerateFilesInDirectory (final File directory)  {
	
    for (final File fileEntry : directory.listFiles())  {
		
           if (fileEntry.isDirectory())  {
			
               enumerateFilesInDirectory (fileEntry);
				
           
			} else  {
			
               System.out.println (fileEntry.getName());
				
           
			}
       
		}

	}


}