public class GPTCloneBench  {

  public FileVisitResult postVisitDirectory (Path directory, IOException ioException) throws IOException  {
	if (ioException == null)  {
		 
        Files.delete(directory);
			 
        return FileVisitResult.CONTINUE;
			 
    
		}

	}


}