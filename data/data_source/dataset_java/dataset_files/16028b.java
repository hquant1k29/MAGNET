public class GPTCloneBench  {

void copyFolder(File source, File dest) throws IOException  {
	
    Path sourcePath = source.toPath();
		
    Path destPath = dest.toPath();
		
    try (Stream<Path> pathStream = Files.walk(sourcePath))  {
		
        pathStream.forEachOrdered(path ->  {
			
            try  {
				
                Files.copy(path, destPath.resolve(sourcePath.relativize(path)), StandardCopyOption.REPLACE_EXISTING);
					
            
				} catch (IOException e)  {
				
                throw new UncheckedIOException(e);
					
            
				}
        
			});
			
    
		}

	}


}