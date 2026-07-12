public class GPTCloneBench  {

public static void copyFolder(Path src, Path dest) {
	
    try {
		
        Files.walk(src).forEach(s ->  {
			
            try  {
				       
                Path d = dest.resolve(src.relativize(s));
					
                if(Files.isDirectory(s)) {
					
                    if(!Files.exists(d)) {
						
                       Files.createDirectories(d);
							
                    
						}
                    return;
						
                
					}
                Files.find(s, Integer.MAX_VALUE, (p,attr) -> attr.isRegularFile())
                     .forEach(path ->  {
					
                        try {
						
                            Path dPath = dest.resolve(src.relativize(path));
							
                            Files.copy(path, dPath);
							
                        
						} catch (IOException e) {
						
                            e.printStackTrace();
							
                        
						}
                    
					});
					
            
				} catch (Exception e)  {
				
                e.printStackTrace ();
					
            
				}
        
			});
			
    
		} catch(Exception ex) {
		
        ex.printStackTrace ();
			
    
		}

	}


}