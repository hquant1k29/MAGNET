public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    ProcessBuilder processBuilder = new ProcessBuilder(args[0]);
		
    final Process process = processBuilder.start();
		
    new Thread(() -> new BufferedReader(new InputStreamReader(process.getInputStream()))
            .lines().forEach(System.out::println)).start();
		
    process.waitFor();
		
    System.out.println("Program terminated!");
		

	}


}