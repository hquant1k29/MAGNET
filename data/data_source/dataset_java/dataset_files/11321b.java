public class GPTCloneBench  {

public static void main (String [] args)  {
	
    State s = new State ();
		
    ThreadPoolExecutor threadPool = (ThreadPoolExecutor) Executors.newFixedThreadPool(3);
		
    threadPool.execute( new T1 (s));
		
    threadPool.execute( new T2 (s));
		
    threadPool.execute( new T3 (s));
		

	}


}