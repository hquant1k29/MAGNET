public class GPTCloneBench  {

public static void copyFolder (Path src, Path dest)  {
	
    try  {
		
        List<Path> filePaths = Files.list (src).collect (Collectors.toList ());
			
        filePaths.forEach (s ->  {
			
            Path d = dest.resolve (src.relativize (s));
				
            try  {
				
                if (Files.isDirectory (s))  {
					
                    if (! Files.exists (d))  {
						
                        Files.createDirectory (d);
							
                        return;
							
                    
						}
                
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