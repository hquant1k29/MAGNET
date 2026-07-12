public class GPTCloneBench  {

 public FileVisitResult visitFile (Path file, BasicFileAttributes attrs) throws IOException  {
	
                Files.list(file).forEach(System.out::println);
		
                return FileVisitResult.CONTINUE;
		

	}


}