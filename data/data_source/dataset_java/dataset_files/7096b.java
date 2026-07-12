public class GPTCloneBench  {

 public FileVisitResult visitFile (Path file, BasicFileAttributes attrs) throws IOException  {
	
                Files.walk(file).forEach(System.out::println);
		
                return FileVisitResult.CONTINUE;
		

	}


}