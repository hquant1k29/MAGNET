public class GPTCloneBench  {

public static void pack(String sourceDirPath, String zipFilePath) throws IOException {
	
    File f = new File(sourceDirPath);
		
   
    ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFilePath));
		     for (File file : f.listFiles())  {
		 
        zos.putNextEntry(new ZipEntry(file.getName()));
			 
        FileInputStream fis = new FileInputStream(file);
			         byte[] bytes = new byte[1024];
			 
        int length;
			
        while((length = fis.read(bytes)) >= 0)  {
			 
            zos.write(bytes, 0, length);
				 
        
			} 
        zos.closeEntry();
			 
        fis.close();
			 
    
		} 
    zos.close();
		

	} 


}