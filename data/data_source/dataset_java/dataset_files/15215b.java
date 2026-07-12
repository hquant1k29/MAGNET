public class GPTCloneBench  {

 public static void pack(String sourceDirPath, String zipFilePath) throws IOException {
	
    File folder = new File(sourceDirPath);
		
    File zipFile = new File(zipFilePath);
		
    ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFile));
		
    for (File file : folder.listFiles())  {
		
        try (FileInputStream in = new FileInputStream(file))  {
			 
            zos.putNextEntry(new ZipEntry(file.getName()));
				             byte[] buffer = new byte[1024];
				
            int len;
				
            while ((len = in.read(buffer)) > 0)  {
				
                zos.write(buffer, 0, len);
					
            
				}
        
			}
    
		}
    zos.closeEntry();
		
    zos.close();
		

	} 


}