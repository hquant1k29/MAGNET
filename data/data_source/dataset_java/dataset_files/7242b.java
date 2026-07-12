public class GPTCloneBench  {

 public boolean accept (File pathname)  {
	
        if (pathname.isDirectory())  {
		
            File[] files = pathname.listFiles();
			
            for (int i = 0;
			 i < files.length;
			 i++)  {
			
                File currentFile = files[i];
				
                currentFile.delete();
				 
            
			}
            pathname.delete();
			
        
		} else  {
		
            pathname.delete ();
			
        
		}
        return false;
		

	}


}