public class GPTCloneBench  {

public static void copyFolder(Path src, Path dest) throws IOException  {
	
    Stream<Path> files = Files.walk(src);
		    for(Path file: files.collect(Collectors.toList())) {
		
        Path targetPath = dest.resolve(src.relativize(file));
			
        Files.copy(file, targetPath);
			
    
		}

	}


}