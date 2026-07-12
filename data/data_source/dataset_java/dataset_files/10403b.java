public class GPTCloneBench  {

public void copyFolder(File src, File dest) throws IOException  {
	
    Files.walkFileTree(src.toPath(), new SimpleFileVisitor<Path>()  {
		
        @Override
        public FileVisitResult preVisitDirectory(final Path dir, final BasicFileAttributes attrs)
                throws IOException  {
			
            Files.createDirectories(dest.toPath().resolve(src.toPath().relativize(dir)));
				
            return FileVisitResult.CONTINUE;
				
        
			}        @Override
        public FileVisitResult visitFile(final Path file, final BasicFileAttributes attrs)
                throws IOException  {
			
            Files.copy(file, dest.toPath().resolve(src.toPath().relativize(file)));
				
            return FileVisitResult.CONTINUE;
				
        
			}
    
		});
		

	}


}