public class GPTCloneBench  {

 public static void main (String [] args)  {
	
	Scanner scanner = new Scanner (System.in);
		
	String line = scanner.nextLine ();
		
	int trys = Integer.parseInt (line.trim());
		
	PriorityQueue<Double> pq = new PriorityQueue<>();
		
	for (int i = 0;
		
	i < trys;
		 i ++)  {
		
	    pq.add(processTry(scanner));
			
	    System.out.println (pq.poll());
			
	
		}
	scanner.close ();
		

	}


}