public class GPTCloneBench  {

 public static void copyFolder(Path source, Path dest)  {
	
    try  {
		
        for (File src : source.toFile().listFiles())  {
			
            File destFile = dest.resolve(src.getName()).toFile();
				
            if (src.isDirectory())  {
				
                destFile.mkdir();
					
                copyFolder(src.toPath(), destFile.toPath());
					
            
				} else  {
				
                Files.copy(src.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
            
				}
        
			}
    
		} catch (Exception ex)  {
		
        ex.printStackTrace();
			
    
		}

	}


}