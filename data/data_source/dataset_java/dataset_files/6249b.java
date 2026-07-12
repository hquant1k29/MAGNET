public class GPTCloneBench  {

 public static void pack(String sourceDirPath, String zipFilePath) throws IOException {
	 
    ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFilePath));
		 
    Path pp = Paths.get(sourceDirPath);
		 
    Files.walk(pp).filter(path -> !Files.isDirectory(path)).forEach( path ->  {
		 
        try {
			 
            ZipEntry zipEntry = new ZipEntry(pp.relativize(path).toString());
				 
            zos.putNextEntry(zipEntry);
				 
            Files.copy(path, zos);
				 
            zos.closeEntry();
				 
        
			} catch(IOException e) {
			 
            e.printStackTrace();
				 
        
			} 
    
		});
		 
    zos.finish();
		 
    zos.close();
		 

	} 


}