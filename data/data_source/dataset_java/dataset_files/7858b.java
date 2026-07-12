public class GPTCloneBench  {

public static void main(String[] args) throws IOException, InterruptedException  {
	
    List<String> comm = new ArrayList<>();
		
    comm.add(args[0]);
		
    ProcessBuilder build = new ProcessBuilder(comm);
		
    Map<String, String> env = build.environment();
		
    final Process proc = build.start();
		
    BufferedReader br = new BufferedReader(new InputStreamReader(proc.getInputStream()));
		
    String ln;
		
    while ((ln = br.readLine()) != null)  {
		
        System.out.println(ln);
			
    
		}
    System.out.println("Program terminated!");
		

	}


}