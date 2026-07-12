public class GPTCloneBench  {

 public static void copyFolder(Path source, Path dest)  {
	
    try  {
		
        Files.walkFileTree(source, new SimpleFileVisitor<>()  {
			
            @Override
            public FileVisitResult preVisitDirectory(Path source, BasicFileAttributes attrs) throws IOException  {
				
                Path destinationPath = dest.resolve(source.relativize(source));
					
                if (Files.notExists(destinationPath))  {
					
                    Files.createDirectory(destinationPath);
						
                
					}
                return FileVisitResult.CONTINUE;
					
            
				}            @Override
            public FileVisitResult visitFile(Path source, BasicFileAttributes attrs) throws IOException  {
				
                Path destinationPath = dest.resolve(source.relativize(source));
					
                Files.copy(source, destinationPath, StandardCopyOption.REPLACE_EXISTING);
					
                return FileVisitResult.CONTINUE;
					
            
				}
        
			});
			
    
		} catch (Exception ex)  {
		
        ex.printStackTrace();
			
    
		}

	}


}