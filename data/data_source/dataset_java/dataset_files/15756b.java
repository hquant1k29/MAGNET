public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    Scanner scanner = new Scanner(inputStream, UTF_8).useDelimiter("\\A");
		
    return scanner.hasNext() ? scanner.next() : "";
		

	}


}