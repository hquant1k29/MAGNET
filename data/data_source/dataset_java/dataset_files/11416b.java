public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    String text = new Scanner(inputStream, "UTF-8").useDelimiter("\\A").next();
		
    return text;
		

	}


}