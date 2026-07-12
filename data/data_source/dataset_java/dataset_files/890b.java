public class GPTCloneBench  {

public static boolean ClearDirectory (File directory)  {
	
    if (directory.exists ())  {
		
        File [] files = directory.listFiles ();
			
        if (null != files)  {
			
            for (int f = 0;
				 
            f < files.length;
				 f ++)  {
				
                if (files [f].isDirectory ())  {
					
                    ClearDirectory (files [f]);
						
                
					} else  {
					
                    files [f].delete ();
						
                
					}
            
				}
        
			}
    
		}
    return (directory.delete ());
		

	}


}