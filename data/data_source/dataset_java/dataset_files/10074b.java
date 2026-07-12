public class GPTCloneBench  {

 static long countLines(InputStream is) throws IOException  {
	
        try ( BufferedReader br = new BufferedReader(new InputStreamReader(is)))  {
		
            int lines = 0;
			
            while (br.readLine() != null)
            lines++;
			
            return lines;
			
        
		}

	}


}