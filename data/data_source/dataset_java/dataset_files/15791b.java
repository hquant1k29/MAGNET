public class GPTCloneBench  {

public static void main(String args[]) throws IOException, InterruptedException  {
	
    List<String> commandList = Collections.singletonList(args[0]);
		
    ProcessBuilder builder = new ProcessBuilder(commandList);
		
    final Process process = builder.start();
		
    try (InputStreamReader isr = new InputStreamReader(process.getInputStream());
		
         BufferedReader br = new BufferedReader(isr))  {
		
        br.lines().forEach(System.out::println);
			
    
		}
    System.out.println("Program terminated!");
		

	}


}