public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    Charset inputCharset = StandardCharsets.UTF_8;
		
    Reader reader = new InputStreamReader(inputStream, inputCharset);
		
    CharBuffer temp = CharBuffer.allocate(1024);
		  
    StringBuilder stringBuffer = new StringBuilder();
		
    while(reader.read(temp) != -1)  {
		
    	temp.flip();
			
        stringBuffer.append(temp);
			
        temp.clear();
			
    
		}
    return stringBuffer.toString();
		

	}


}