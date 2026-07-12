public class GPTCloneBench  {

public void copyFolder(File source, File target) throws IOException  {
	
    Files.walkFileTree(source.toPath(), new SimpleFileVisitor<Path>()  {
		
        @Override
        public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException  {
			
            Path targetdir = target.toPath().resolve(source.toPath().relativize(dir));
				
            try  {
				
                Files.copy(dir, targetdir);
					
            
				} catch (FileAlreadyExistsException e)  {
				
                 if (!Files.isDirectory(targetdir))
                     throw e;
					
            
				}
            return FileVisitResult.CONTINUE;
				
        
			}        @Override
        public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException  {
			
            Files.copy(file, target.toPath().resolve(source.toPath().relativize(file)));
				
            return FileVisitResult.CONTINUE;
				
        
			}
    
		});
		

	}


}