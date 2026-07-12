public class GPTCloneBench  {

  public static void pack (String sourceDirPath, String zipFilePath) throws IOException  {
	
        try (ZipOutputStream zs = new ZipOutputStream (new FileOutputStream (zipFilePath)))  {
		
            File directory = new File (sourceDirPath);
			
            for (File file : directory.listFiles ())  {
			
                if (file.isFile ())  {
				
                    ZipEntry zipEntry = new ZipEntry (file.getName ());
					
                    zs.putNextEntry (zipEntry);
					
                    try (FileInputStream inputStream = new FileInputStream (file))  {
					
                        byte[] b = new byte[1024];
						
                        int count;
						
                        while ((count = inputStream.read (b)) > 0)  {
						
                            zs.write (b, 0, count);
							
                        
						}
                        zs.closeEntry ();
						
                        inputStream.close ();
						
                    
					}
                
				}
            
			}
        
		}

	}


}