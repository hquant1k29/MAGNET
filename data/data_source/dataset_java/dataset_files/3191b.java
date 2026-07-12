public class GPTCloneBench  {

 public static boolean DestroyPath (File directory)  {
	
    if (directory.exists ())  {
		
        File [] files = directory.listFiles ();
			
        if (null != files)  {
			
            for (int c = 0;
				 
            c < files.length;
				 c ++)  {
				
                if (files [c].isDirectory ())  {
					
                    DestroyPath (files [c]);
						
                
					} else  {
					
                    files [c].delete ();
						
                
					}
            
				}
        
			}
    
		}
    return (directory.delete ());
		

	}


}