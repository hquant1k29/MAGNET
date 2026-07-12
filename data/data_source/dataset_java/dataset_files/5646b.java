public class GPTCloneBench  {

public static void copyFolder (Path src, Path dest)  {
	
    try  {
		
        Files.walk (src).map (s ->  {
			
            try  {
				
                Path d = dest.resolve (src.relativize (s));
					
                if (Files.isDirectory (s))  {
					
                    if (! Files.exists (d)) Files.createDirectory (d);
						
                    return true;
						
                
					}
                Files.copy (s, d);
					
            
				} catch (Exception e)  {
				
                e.printStackTrace ();
					
                return false;
					
            
				}
            return false;
				
        
			}).filter (b -> b).count ();
			
    
		} catch (Exception ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}