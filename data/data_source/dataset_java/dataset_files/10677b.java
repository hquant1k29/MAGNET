public class GPTCloneBench  {

public static void main (String [] args)  {
	
    State s = new State ();
		
    ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(3);
		
    scheduledExecutorService.scheduleAtFixedRate(new T1 (s), 0, 1, TimeUnit.MILLISECONDS);
		
    scheduledExecutorService.scheduleAtFixedRate(new T2 (s), 0, 1, TimeUnit.MILLISECONDS);
		
    scheduledExecutorService.scheduleAtFixedRate(new T3 (s), 0, 1, TimeUnit.MILLISECONDS);
		

	}


}