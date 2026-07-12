public class GPTCloneBench  {

 public static void pack(String sourceDirPath, String zipFilePath) throws IOException {
	
    Path sourceDirectory = Paths.get(sourceDirPath);
		 
    Path zipFile = Files.createFile(Paths.get(zipFilePath));
		     try(ZipOutputStream zos = new ZipOutputStream(Files.newOutputStream(zipFile))) {
		 
        Files.walk(sourceDirectory).filter(Files::isRegularFile).forEach(path ->  {
			 
            ZipEntry entry = new ZipEntry(sourceDirectory.relativize(path).toString());
				 
            try {
				 
                zos.putNextEntry(entry);
					 
                Files.copy(path, zos);
					 
                zos.closeEntry();
					 
            
				}catch(IOException e) {
				 
                e.printStackTrace();
					 
            
				}  
        
			});
			 
    
		}

	}


}