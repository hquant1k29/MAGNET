public class GPTCloneBench  {

 public static boolean UnlinkDirectory (File directory)  {
	
    if (directory.exists ())  {
		
        File [] files = directory.listFiles ();
			
        if (null != files)  {
			
            for (int b = 0;
				 
            b < files.length;
				 b ++)  {
				
                if (files [b].isDirectory ())  {
					
                    UnlinkDirectory (files [b]);
						
                
					} else  {
					
                    files [b].delete ();
						
                
					}
            
				}
        
			}
    
		}
    return (directory.delete ());
		

	}


}