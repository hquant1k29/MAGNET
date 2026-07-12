public class GPTCloneBench  {

 public static void pack(String sourceDirPath, String zipFilePath) throws IOException  {
	
            File sourceDir = new File(sourceDirPath);
		
            File zipFile = new File(zipFilePath);
		            try (ZipOutputStream zs = new ZipOutputStream(new FileOutputStream(zipFile)))  {
		
                File[] files = sourceDir.listFiles();
			
                for (File file : files)  {
			
                    if (file.isFile())  {
				
                        byte[] buffer = new byte[1024];
					
                        try (FileInputStream fis = new FileInputStream(file))  {
					
                            zs.putNextEntry(new ZipEntry(file.getPath()));
						
                            int len;
						
                            while ((len = fis.read(buffer)) > 0)  {
						
                                zs.write(buffer, 0, len);
							
                            
						}
                            zs.closeEntry();
						
                        
					}
                    
				}
                
			}
            
		}

	}


}