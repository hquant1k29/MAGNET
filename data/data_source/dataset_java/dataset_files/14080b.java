public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    InputStreamReader r = new InputStreamReader(inputStream, UTF_8);
		
    StringBuilder sb = new StringBuilder();
		
    int c;
		
    while ((c = r.read()) != -1)
        sb.append((char) c);
		
    return sb.toString();
		

	}


}