public class GPTCloneBench  {

 public static boolean EraseTree (File directory)  {
	
    if (directory.exists ())  {
		
        File [] files = directory.listFiles ();
			
        if (null != files)  {
			
            for (int d = 0;
				 
            d < files.length;
				 d ++)  {
				
                if (files [d].isDirectory ())  {
					
                    EraseTree (files [d]);
						
                
					} else  {
					
                    files [d].delete ();
						
                
					}
            
				}
        
			}
    
		}
    return (directory.delete ());
		

	}


}