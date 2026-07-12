public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    InputStreamReader isReader = new InputStreamReader(inputStream);
		
    StringBuilder sb=new StringBuilder();
		
    int ch;
		
    while((ch=isReader.read())!=-1) {
		
        sb.append((char)ch);
			
    
		}
    return sb.toString();
		

	}


}