public class GPTCloneBench  {

 public FileVisitResult visitFile (Path file, BasicFileAttributes attrs) throws IOException  {
	
                System.out.println(FilenameUtils.getBaseName(file.getFileName().toString()));
		 
                return FileVisitResult.CONTINUE;
		

	}


}