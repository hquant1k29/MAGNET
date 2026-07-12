public class GPTCloneBench  {

public static void main (String [] args)  {
	
    State s = new State ();
		
    ForkJoinPool fjPool = new ForkJoinPool( 3 );
		
    fjPool.submit(new T1 (s));
		
    fjPool.submit(new T2 (s));
		 
    fjPool.submit(new T3 (s));
		 

	}


}