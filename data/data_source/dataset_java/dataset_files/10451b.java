public class GPTCloneBench  {

public static void main (String [] args)  {
	
    State s = new State ();
		
    ExecutorService service = Executors.newFixedThreadPool(3);
		
    service.submit(new T1 (s));
		
    service.submit(new T2 (s));
		 
    service.submit(new T3 (s));
		

	}


}