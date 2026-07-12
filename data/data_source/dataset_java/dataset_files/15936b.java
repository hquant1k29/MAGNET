public class GPTCloneBench  {

public String inputStreamToString (InputStream is) throws IOException  {
	
    Scanner s = new Scanner(is).useDelimiter("\\A");
		
    return s.hasNext() ? s.next() : "";
		

	}


}