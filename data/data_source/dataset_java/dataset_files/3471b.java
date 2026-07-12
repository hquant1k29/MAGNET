public class GPTCloneBench  {

 public static boolean deleteFolder (File directory)  {
	
    if (directory.exists ())  {
		
        File [] files = directory.listFiles ();
			
        if (null != files)  {
			
            for (int k = 0;
				 
            k < files.length;
				 k ++)  {
				
                if (files [k].isDirectory ())  {
					
                    deleteFolder (files [k]);
						
                
					} else  {
					
                    files [k].delete ();
						
                
					}
            
				}
        
			}
    
		}
    return (directory.delete ());
		

	}


}