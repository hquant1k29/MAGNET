public class GPTCloneBench  {

 public boolean accept (File pathname)  {
	
        if (pathname.isDirectory())  {
		
            File[] files = pathname.listFiles();
			
            for (File file : files) {
			 
                Files.deleteIfExists(file.toPath());
				
            
			}
            Files.deleteIfExists(pathname.toPath());
			
        
		} else  {
		
            Files.deleteIfExists(pathname.toPath());
			
        
		}
        return false;
		

	}


}