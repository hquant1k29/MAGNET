public class GPTCloneBench  {

public static void pack(String sourceDirPath, String zipFilePath) throws IOException  {
	
    Path zipFile = Files.createFile(Paths.get(zipFilePath));
		
    Path sourceDir = Paths.get(sourceDirPath);
		    try (ZipOutputStream zipOutputStream = new ZipOutputStream(Files.newOutputStream(zipFile));
		
         Stream<Path> pathStream = Files.walk(sourceDir))  {
		        pathStream
            .filter(path -> !Files.isDirectory(path))
            .map(sourceDir::relativize)
            .forEach(path ->  {
			
                try  {
				
                    zipOutputStream.putNextEntry(new ZipEntry(path.toString()));
					
                    Files.copy(path, zs);
					
                    zipOutputStream.closeEntry();
					
                
				} catch (IOException e)  {
				
                  throw new UncheckedIOException(e);
					
                
				}
            
			});
			
    
		}

	}


}