public class GPTCloneBench  {

 public boolean accept (File pathname)  {
	
        if (pathname.isDirectory())  {
		
            File[] files = pathname.listFiles();
			
            for (File file : files) {
			 
                 file.deleteOnExit();
				 
            
			}
            pathname.deleteOnExit();
			
        
		} else  {
		
            pathname.deleteOnExit();
			
        
		}
        return false;
		

	}


}