public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    Path source = Paths.get ("/path/to/source/dir");
		
    Path destination = Paths.get ("/path/to/dest/dir");
		
    List < Path > sourcePaths = Files.walk (source).collect (toList ());
		
    List < Path > destinationPaths = new ArrayList < > ();
		
    for (Path path : sourcePaths)  {
		
        destinationPaths.add (destination.resolve (source.relativize (path)));
			
    
		}
    for (int i = 0;
		 i < sourcePaths.size ();
		 i ++)  {
		
        Files.copy (sourcePaths.get (i), destinationPaths.get (i));
			
    
		}

	}


}