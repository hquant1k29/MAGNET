public class GPTCloneBench  {

 public static void copyFolder(Path source, Path dest)  {
	
    try (Stream<Path> stream = Files.walk(source))  {
		
        stream.forEach(path ->  {
			
            try  {
				
                Path des = dest.resolve(source.relativize(path));
					
                if (Files.isDirectory(path))  {
					
                    if (!Files.exists(des))  {
						
                        Files.createDirectory(des);
							
                    
						}
                    return;
						
                
					}
                Files.copy(path, des, StandardCopyOption.REPLACE_EXISTING);
					
            
				} catch (Exception e)  {
				
                e.printStackTrace();
					
            
				}
        
			});
			
    
		} catch (Exception ex)  {
		
        ex.printStackTrace();
			
    
		}

	}


}