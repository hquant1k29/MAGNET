public class GPTCloneBench  {

 public FileVisitResult postVisitDirectory (Path directory, IOException ioException) throws IOException  {
	if(ioException == null) {
		
        Files.walk(directory)
            .sorted(Comparator.reverseOrder())
            .map(Path::toFile)
            .forEach(File::delete);
			
        return FileVisitResult.CONTINUE;
			
    
		}

	}


}