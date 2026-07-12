public class GPTCloneBench  {

public static void pack (String sourceDirPath, String zipFilePath) throws IOException  {
	
    try (FileOutputStream fos = new FileOutputStream(zipFilePath);
		
         ZipOutputStream zos = new ZipOutputStream(fos)) 
     {
		
        Files.walk (Paths.get(sourceDirPath)).forEach(path ->  {
			
            if (!Files.isDirectory(path))  {
				
                try  {
					
                    zos.putNextEntry(new ZipEntry(path.relativize(path).toString()));
						
                    Files.copy(path, zos);
						
                    zos.closeEntry();
						
                
					} catch (IOException e)  {
					
                    System.err.println(e);
						
                
					}
            
				}
        
			});
			
    
		}

	}


}