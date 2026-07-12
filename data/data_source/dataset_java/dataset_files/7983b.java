public class GPTCloneBench  {

    public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        DataInputStream stream = new DataInputStream(inputStream);
		
        StringBuilder result = new StringBuilder (UTF_8);
		
        String line;
		
        boolean flag = false;
		
        while((line=stream.readLine())!=null)  {
		
            result.append(flag ? System.getProperty ("line.separator") : "").append(line);
			
            flag = true;
			
        
		}
        return result.toString();
		

	}


}