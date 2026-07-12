public class GPTCloneBench  {

public static void pack(String sourceDirPath, String zipFilePath) throws IOException  {
	
    try(ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFilePath))) {
		
        Files.walk(Paths.get(sourceDirPath)).filter(Files::isReadable).map(Path::toFile).forEach(file ->  {
			
            try  {
				
                zos.putNextEntry(new ZipEntry(file.getName()));
					
                Files.copy(file.toPath(), zos);
					
                zos.closeEntry();
					
            
				} catch (IOException e)  {
				
                System.err.println(e);
					
            
				}
        
			});
			
    
		}

	}


}