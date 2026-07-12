public class GPTCloneBench  {

public static void pack(String sourceDirPath, String zipFilePath) throws IOException  {
	
    try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFilePath))) {
		
        Files.walk(Paths.get(sourceDirPath)).filter(path -> Files.isDirectory(path, LinkOption.NOFOLLOW_LINKS)).forEach(path ->  {
			
            try  {
				
                zos.putNextEntry(new ZipEntry(path.getFileName().toString()));
					
                Files.copy(path, zos);
					
                zos.closeEntry();
					
            
				} catch (IOException e)  {
				
                System.err.println(e);
					
            
				}
        
			});
			
    
		}

	}


}