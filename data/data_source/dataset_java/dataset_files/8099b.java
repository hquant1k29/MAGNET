public class GPTCloneBench  {

  public void deleteRecursive (File dir)  {
	
    if (dir.isDirectory()) {
		
        File [] c = dir.listFiles();
			
        System.out.println ("Cleaning out folder:" + dir.toString ());
			
        for (File file : c) {
			
           deleteRecursive (file);
				
           System.out.println ("Deleting file:" + file.toString ());
				
        
			}
        dir.delete();
			
        
    
		} else  {
		
        dir.delete ();
			
    
		}

	}


}