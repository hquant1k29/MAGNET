public class GPTCloneBench  {

public static void main(String[] args) throws IOException, InterruptedException  {
	
    List<String> comm = Arrays.asList(args[0]);
		
    ProcessBuilder build = new ProcessBuilder(comm);
		
    Map<String, String> environment = build.environment();
		
    final Process proc = build.start();
		
    BufferedReader print = new BufferedReader(new InputStreamReader(proc.getInputStream()));
		
    String data;
		
    while ((data = print.readLine()) != null) System.out.println(data);
		
    System.out.println("Program terminated!");
		

	}


}