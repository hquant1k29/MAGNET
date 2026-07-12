public class GPTCloneBench  {

    public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        StringBuilder result = new StringBuilder (UTF_8);
		
        InputStreamReader reader = new InputStreamReader(inputStream);
		
        char[] buffer = new char[1];
		
        boolean flag = false;
		
        char c;
		
        while(reader.read(buffer)!=-1) {
		
            c = buffer[0];
			
            result.append(flag ? System.getProperty ("line.separator") : "").append(c);
			
            flag = true;
			
        
		}
        return result.toString();
		

	}


}