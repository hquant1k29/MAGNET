public class GPTCloneBench  {

 public static void deleteDirectory(File directory)  {
	
    for(File subFile : directory.listFiles())  {
		
        if(subFile.isDirectory())  {
			
            deleteDirectory(subFile);
				
        
			} else  {
			
            subFile.delete();
				
        
			}
    
		}
    directory.delete();
		

	}


}