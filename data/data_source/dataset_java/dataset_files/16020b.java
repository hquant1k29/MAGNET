public class GPTCloneBench  {

 public static void copyFolder(Path src, Path dest)  {
	
    File srcDirectory = new File(src);
		    File[] srcList = srcDirectory.listFiles();
		
    
    if (srcList != null)  {
		
        for(File source : srcList)  {
			
            File destDir = new File(dest, src.relativize(source.toPath()));
				
            if (source.isDirectory())  {
				
                destDir.mkdirs();
					
            
				} else  {
				
                try  {
					
                    Files.copy(source.toPath(), destDir.toPath());
						
                
					} catch (IOException e)  {
					
                    System.out.println("IOException");
						
                
					}
            
				}
            copyFolder(source.toPath(), destDir.toPath());
				
        
			}
    
		}

	}


}