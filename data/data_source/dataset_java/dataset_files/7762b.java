public class GPTCloneBench  {

 public static void main(String[] args) throws IOException, InterruptedException  {
	
    List<String> command = new ArrayList<>();
		
    command.add(args[0]);
		
    ProcessBuilder builder = new ProcessBuilder(command);
		
    Map<String, String> env = builder.environment();
		
    Process proc = builder.start();
		
    try (InputStream is = proc.getInputStream();
		
        InputStreamReader isr = new InputStreamReader(is);
		
        BufferedReader br = new BufferedReader(isr))  {
		            String line;
			
            while ((line = br.readLine()) != null)  {
			
                System.out.println(line);
				
            
			}
    
		}
    System.out.println("Program terminated!");
		

	}


}