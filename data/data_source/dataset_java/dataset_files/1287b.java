public class GPTCloneBench  {

public static void copyFolder (Path src, Path dest)  {
	
    try  {
		
        Files.list (src).forEach (s ->  {
			
            Path d = dest.resolve (src.relativize (s));
				
            if (Files.isDirectory (s))  {
				
                if (! Files.exists (d)) Files.createDirectory (d);
					
                return;
					
            
				}
            try  {
				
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