public class GPTCloneBench  {

 public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        Reader in = new InputStreamReader(inputStream);
		 
        Writer writer = new StringWriter();
		 
        char [] buffer = new char [1024];
		
        int n;
		
        while ((n = in.read(buffer)) != -1)  {
		
            writer.write(buffer, 0, n);
			
        
		}
        return writer.toString();
		

	}


}