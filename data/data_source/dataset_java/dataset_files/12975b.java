public class GPTCloneBench  {

public static void pack (String sourceDirPath, String zipFilePath) throws IOException  {
	
    try(ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFilePath))) {
		
        Files.walk(Paths.get(sourceDirPath)).filter(Files::isRegularFile).peek(path ->  {
			
            try {
				zos.putNextEntry(new ZipEntry(path.getFileName().toString()));
				} 
            catch(Exception e) {
				System.out.println(e.toString());
				}
        
			}).forEach(path ->  {
			
            try {
				Files.copy(path, zos);
					 zos.closeEntry();
				} 
            catch(Exception e) {
				System.out.println(e);
				}
        
			});
			
    
		}

	}


}