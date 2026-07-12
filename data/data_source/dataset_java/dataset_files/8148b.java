public class GPTCloneBench  {

   public boolean accept (File pathname)  {
	
        if (pathname.isDirectory())  {
		
            List<File> files = Arrays.asList(pathname.listFiles());
			
            for (File file : files)  {
			
                file.delete();
				
            
			}
            pathname.delete();
			
        
		} else  {
		
            pathname.delete ();
			
        
		}
        return false;
		

	}


}