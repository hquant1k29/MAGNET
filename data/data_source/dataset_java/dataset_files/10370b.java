public class GPTCloneBench  {

 public static void copyFolder(Path src, Path dest)
 {
	
     try
      {
		
         List<Path> files = Files.walk(src)
                            .collect(Collectors.toList());
			
         for(Path file : files)
          {
			
             if(Files.isDirectory(file))
              {
				
                 Path newDir = dest.resolve(src.relativize(file));
					
                 if(Files.notExists(newDir))
                     Files.createDirectory(newDir);
					
             
				}
             else
              {
				
                 Path newFile = dest.resolve(src.relativize(file));
					
                 Files.copy(file, newFile, StandardCopyOption.REPLACE_EXISTING);
					
             
				}
         
			}
     
		} catch (IOException e)
      {
		
         System.err.println("IOException occurred: " + e.getMessage());
			
     
		}

	}


}