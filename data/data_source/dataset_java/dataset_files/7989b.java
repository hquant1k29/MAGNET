public class GPTCloneBench  {

 public static void main(String[] args) throws IOException, InterruptedException  {
	
    List<String> command = new ArrayList<String>();
		
    command.add(args[0]);
		
    ProcessBuilder builder = new ProcessBuilder(command);
		
    Map<String, String> env = builder.environment();
		
    Process proc = builder.start();
		    BufferedReader br = new BufferedReader(new InputStreamReader(proc.getInputStream()));
		
    String line;
		
    while ((line = br.readLine()) != null)  {
		
        System.out.println(line);
			
    
		}
    br.close();
		
    System.out.println("Program terminated!");
		

	}


}