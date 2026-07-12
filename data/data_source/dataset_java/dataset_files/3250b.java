public class GPTCloneBench  {

 public static void traverseFolder (final File folder)  {
	
    for (final File fileEntry : folder.listFiles())  {
		
           if (fileEntry.isDirectory())  {
			
               traverseFolder (fileEntry);
				
           
			} else  {
			
               System.out.println (fileEntry.getName());
				
           
			}
       
		}

	}


}