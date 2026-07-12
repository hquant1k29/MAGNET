public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    Path src = Paths.get("/path/to/source/dir");
		
    Path dest = Paths.get("/path/to/dest/dir");
		
    List < Path > files = Files.walk (src).collect (toList ());
		
    List < Path > dests = files.stream ().map (src :: relativize).map (dest :: resolve).collect (toList ());
		
    for (int i = 0;
		
    i < files.size ();
		 i ++)  {
		
        Files.copy (files.get (i), dests.get (i));
			
    
		}

	}


}