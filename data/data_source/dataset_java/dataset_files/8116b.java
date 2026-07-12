public class GPTCloneBench  {

 public FileVisitResult visitFile (Path file, BasicFileAttributes attrs) throws IOException  {
	
                Path targetFile = Files.copy(file, Paths.get("copyOf:" + file));
		
                System.out.println(targetFile);
		
                return FileVisitResult.CONTINUE;
		

	}


}