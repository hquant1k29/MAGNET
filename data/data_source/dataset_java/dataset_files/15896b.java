public class GPTCloneBench  {

public static void pack(String sourceDirPath, String zipFilePath) throws IOException  {
	
    try (ZipOutputStream zos = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(zipFilePath))))  {
		
        Files.walkFileTree(Paths.get(sourceDirPath), new SimpleFileVisitor<Path>()  {
			
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException  {
				
                zos.putNextEntry(new ZipEntry(file.toString()));
					
                Files.copy(file, zos);
					
                zos.closeEntry();
					
                return FileVisitResult.CONTINUE;
					
            
				}
        
			});
			
    
		}

	}


}