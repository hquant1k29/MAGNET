public class GPTCloneBench  {

void copyFolder(File source, File target) throws IOException  {
	
    if(!Files.isDirectory(source.toPath()) || !Files.isDirectory(target.toPath())) return;
		
    Files.walk(source.toPath())
        .filter(Files::isRegularFile)
        .forEachOrdered(file ->  {
		
            try  {
			
                Files.copy(file, target.toPath().resolve(source.toPath().relativize(file)));
				
            
			} catch (IOException e)  {
			
                throw new UncheckedIOException(e);
				
            
			}
        
		});
		

	}


}