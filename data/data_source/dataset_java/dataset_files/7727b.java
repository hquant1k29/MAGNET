public class GPTCloneBench  {

 public static void main(String[] args) throws IOException, InterruptedException  {
	
    List<String> command = new ArrayList<>();
		
    command.add(args[0]);
		
    ProcessBuilder builder = new ProcessBuilder(command);
		
    Map<String, String> environ = builder.environment();
		
    Process process = builder.start();
		
    InputStream is = process.getInputStream();
		
    Reader reader = new InputStreamReader(is);
		
    BufferedReader br = new BufferedReader(reader);
		
    try  {
		
        String line;
			
        while ((line = br.readLine()) != null)  {
			
            System.out.println(line);
				
        
			}
        System.out.println("Program terminated!");
			
    
		} finally  {
		
        br.close();
			
    
		}

	}


}