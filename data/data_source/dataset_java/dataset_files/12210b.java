public class GPTCloneBench  {

public static void pack(String sourceDirPath, String zipFilePath) throws IOException  {
	
    Path p = Paths.get(zipFilePath);
		
    try(ZipOutputStream zos= new ZipOutputStream(Files.newOutputStream(p))) {
		
        Files.walkFileTree(Paths.get(sourceDirPath), new SimpleFileVisitor<Path>() {
			
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
				
                zos.putNextEntry(new ZipEntry(file.getFileName().toString()));
					
                Files.copy(file, zos);
					
                zos.closeEntry();
					
                return FileVisitResult.CONTINUE;
					
            
				}
        
			});
			
    
		}

	}


}