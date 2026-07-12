public class GPTCloneBench  {

public static void copyFolder(Path src, Path dest) throws IOException  {
	
    Files.walk(src)
      .map(srcPath -> new SimpleImmutableEntry<>(srcPath, dest.resolve(src.relativize(srcPath))))
      .forEach(pair ->  {
		
          try  {
			
            Files.copy(pair.getKey(), pair.getValue());
				
          
			} catch (IOException e)  {
			
            throw new RuntimeException(e);
				
          
			}
      
		});
		

	}


}