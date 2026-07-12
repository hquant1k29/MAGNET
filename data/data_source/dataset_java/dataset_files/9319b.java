public class GPTCloneBench  {

public static void pack(String sourceDirPath, String zipFilePath) throws IOException  {
	 
    Path p = Files.createFile(Paths.get(zipFilePath));
		 
    Path pp = Paths.get(sourceDirPath);
		
    try (ZipOutputStream zs = new ZipOutputStream(Files.newOutputStream(p));
		 
    Stream<Path> paths = Files.list(pp))  {
		
        paths.forEach(path ->  {
			
            try  {
				
                if(! Files.isDirectory(path)) {
					
                    zs.putNextEntry(new ZipEntry(pp.relativize(path).toString()));
						
                    Files.copy(path, zs);
						
                    zs.closeEntry();
						
                
					}
            
				} catch (IOException e)  {
				
                e.printStackTrace();
					
            
				}
        
			});
			
    
		}

	}


}