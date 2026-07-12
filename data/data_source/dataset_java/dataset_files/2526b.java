public class GPTCloneBench  {

 public static void displayFolderContent (final File folder)  {
	
    for (final File fileEntry : folder.listFiles())  {
		
           if (fileEntry.isDirectory())  {
			
               displayFolderContent (fileEntry);
				
           
			} else  {
			
               System.out.println (fileEntry.getName());
				
           
			}
       
		}

	}


}