public class GPTCloneBench  {

public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
	
	  File dstFile = new File(strAbsPathDest + file.toAbsolutePath().toString().substring(strAbsPathSrc.length()));
		
	  if(!dstFile.exists())  {
		
	    if(!dstFile.getParentFile().exists())  {
			
	      dstFile.getParentFile().mkdirs();
				
	    
			}
	    Files.copy(file, dstFile.toPath());
			
	    return FileVisitResult.CONTINUE;
			
	  
		}
	  return FileVisitResult.CONTINUE;
		

	}


}