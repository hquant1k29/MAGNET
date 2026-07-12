public class GPTCloneBench  {

 public FileVisitResult visitFile (Path file, BasicFileAttributes attrs) throws IOException  {
	
                System.out.println(Files.getLastModifiedTime(file));
		 
                return FileVisitResult.CONTINUE;
		

	}


}