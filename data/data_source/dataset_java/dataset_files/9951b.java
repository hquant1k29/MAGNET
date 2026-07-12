public class GPTCloneBench  {

public static void pack(String sourceDirPath, String zipFilePath) throws IOException  {
	
    Path p = Files.createFile(Paths.get(zipFilePath));
		
    Path pp = Paths.get(sourceDirPath);
		
    try (ZipOutputStream zs = new ZipOutputStream(Files.newOutputStream(p));
		 
        Stream<Path> paths = Files.walk(pp).filter(path -> !Files.isDirectory(path)))  {
		
        paths.forEach(path ->  {
			
            ZipEntry zipEntry = new ZipEntry(pp.relativize(path).toString());
				
            try  {
				
                zs.putNextEntry(zipEntry);
					
                Files.lines(path).forEach(line ->  {
					
                    try  {
						
                        zs.write((line+"\n").getBytes());
							
                    
						} catch (IOException e)  {
						 e.printStackTrace();
							 
						}
                
					});
					
                zs.closeEntry();
					
            
				} catch (IOException e)  {
				 e.printStackTrace();
					 
				}
        
			});
			
    
		}

	}


}