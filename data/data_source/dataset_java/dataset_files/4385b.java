public class GPTCloneBench  {

public static void copyFolder (Path src, Path dest)  {
	
    try  {
		
        Files.walk (src, FileVisitOption.FOLLOW_LINKS).forEach (s ->  {
			
            try  {
				
                Path d = dest.resolve (src.relativize (s));
					
                if (Files.isDirectory (s))  {
					
                    if (! Files.exists (d)) Files.createDirectories (d);
						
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