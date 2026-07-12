public class GPTCloneBench  {

 public static void pack(String sourceDirPath, String zipFilePath) throws IOException {
	
    Path pathZipFile = Files.createFile(Paths.get(zipFilePath));
		
    try(ZipOutputStream zout = new ZipOutputStream(Files.newOutputStream(pathZipFile))) {
		
        Files.list(Paths.get(sourceDirPath)).filter(Files::isRegularFile).forEach(path ->  {
			
            try  {
				
                ZipEntry entry = new ZipEntry(path.getFileName().toString());
					
                zout.putNextEntry(entry);
					
                Files.copy(path,zout);
					
                zout.closeEntry();
					
            
				} catch (IOException e)  {
				
                e.printStackTrace();
					
            
				}
        
			});
			
    
		}

	} 


}