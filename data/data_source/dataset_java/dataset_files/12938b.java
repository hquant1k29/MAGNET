public class GPTCloneBench  {

public void copyFolder(File source, File target) throws IOException  {
	
    Path src = source.toPath();
		
    for (Path path : (Iterable<Path>) Files.walk(src)::iterator)  {
		
        Path dst = Paths.get(target.toPath().toString(), path.toString().substring(src.toString().length()));
			
        Files.copy(path, dst);
			
    
		}

	}


}