public class GPTCloneBench  {

public static void copyFolder(Path src, Path dest) throws IOException  {
	
    Files.walk(src).map(
        pathSrc -> new Pair<>(pathSrc, dest.resolve(src.relativize(pathSrc)))
    ).filter(
        pair -> !Files.isDirectory(pair.getValue())
    ).forEach(
        pair ->  {
		
            try  {
			
                Files.copy(pair.getKey(), pair.getValue());
				
            
			} catch (IOException e)  {
			
                throw new IllegalStateException(e);
				
            
			}
        
		}
    );
		

	}


}