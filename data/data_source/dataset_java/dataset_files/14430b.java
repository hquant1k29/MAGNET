public class GPTCloneBench  {

 public static void pack(String sourceDirPath, String zipFilePath) throws IOException  {
	
            byte[] buffer = new byte[1024];
		
            FileOutputStream fos = new FileOutputStream(zipFilePath);
		
            ZipOutputStream zos = new ZipOutputStream(fos);
		
            File dir = new File(sourceDirPath);
		
            File[] files = dir.listFiles();
		
            for (File file : files)  {
		
                if (file.isFile())  {
			
                    FileInputStream fis = new FileInputStream(file);
				
                    zos.putNextEntry(new ZipEntry(file.getName()));
				
                    int length;
				
                    while ((length = fis.read(buffer)) > 0)  {
				
                        zos.write(buffer, 0, length);
					
                    
				}
                    zos.closeEntry();
				
                    fis.close();
				
                
			}
            
		}
            zos.close();
		

	}


}