public class GPTCloneBench  {

    public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
		
        StringBuilder result = new StringBuilder (UTF_8);
		
        String line = "";
		
        boolean flag = false;
		
        while((line= reader.readLine())!=null)  {
		
            if(flag)  {
			
                result.append(System.getProperty ("line.separator"));
				
                flag = true;
				
            
			}
            result.append(line);
			
        
		}
        return result.toString();
		

	}


}