public class GPTCloneBench  {

public static void copyFolder (Path src, Path dest)  {
	
    try  {
		
        Files.walk (src).forEach (s ->  {
			
            try  {
				
                Path d = dest.resolve (src.relativize (s));
					
                if (Files.isDirectory (s))  {
					
                    if (! Files.exists (d))  {
						
                        Files.createDirectory (d);
							
                        logMessage ("Directory created successfully");
							
                    
						}
                    else  {
						
                        logError ("Directory already exists");
							
                    
						}
                    copyFolderRecursively (s, d);
						
                    return;
						
                
					}
                Files.copy (s, d);
					
            
				} catch (Exception e)  {
				
                e.printStackTrace ();
					
            
				}
        
			});
			
    
		} catch (Exception ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}