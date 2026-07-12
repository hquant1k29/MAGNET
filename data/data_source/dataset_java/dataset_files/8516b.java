public class GPTCloneBench  {

 public static void pack(String sourceDirPath, String zipFilePath) throws IOException {
	
    ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFilePath));
		
    Path pathSource = Paths.get(sourceDirPath);
		
    Files.find(pathSource,Integer.MAX_VALUE,(path,attrs)->attrs.isRegularFile())
    .forEach(path ->  {
		
        try  {
			
            ZipEntry entry = new ZipEntry(pathSource.relativize(path).toString());
				
            zos.putNextEntry(entry);
				
            Files.copy(path,zos);
				
            zos.closeEntry();
				
        
			} catch (IOException e)  {
			
            e.printStackTrace();
				
        
			}
    
		});
		
    zos.close();
		

	}


}