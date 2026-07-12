public class GPTCloneBench  {

public static void main (String [] args)  {
	
    State s = new State ();
		
    Thread t1 = new Thread (new T1 (s.clone()));
		
    Thread t2 = new Thread (new T2 (s.clone()));
		
    Thread t3 = new Thread (new T3 (s.clone()));
		
    t1.start ();
		
    t2.start ();
		
    t3.start ();
		

	}


}