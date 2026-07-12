public class GPTCloneBench  {

 public boolean accept (File pathname)  {
	
        if (pathname.isDirectory())  {
		
            String[] files = pathname.listFiles();
			
            for (String file : files)  {
			
                File currentFile = new File(pathname, file);
				
				currentFile.delete();
				 
            
			}
			pathname.delete();
			
        
		} else  {
		
            pathname.delete ();
			
        
		}
        return false;
		

	}


}