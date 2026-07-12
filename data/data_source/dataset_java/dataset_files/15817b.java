public class GPTCloneBench  {

public static void main(String[] args) throws IOException, InterruptedException  {
	
    List<String> command = List.of(args[0]);
		
    ProcessBuilder pb = new ProcessBuilder(command);
		
    final Process process = pb.start();
		
    try (InputStreamReader isr = new InputStreamReader(process.getInputStream());
		
         BufferedReader reader = new BufferedReader(isr))  {
		
        reader.lines().forEach(System.out::println);
			
    
		}
    System.out.println("Program terminated!");
		

	}


}