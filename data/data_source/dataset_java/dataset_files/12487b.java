public class GPTCloneBench  {

void copyFolder(File src, File dest)  {
	
    Path srcPath = src.toPath();
		
    Path destPath = dest.toPath();
		
    try (Stream<Path> pathStream = Files.walk(srcPath))  {
		
        pathStream.forEachOrdered(path ->  {
			
            try  {
				
                Files.copy(path, destPath.resolve(srcPath.relativize(path)));
					
            
				} catch (IOException e)  {
				
                throw new UncheckedIOException(e);
					
            
				}
        
			});
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}