public class GPTCloneBench  {

public static void main (String [] args)  {
	
    State s = new State ();
		
    Thread t1 = new Thread (new T1 (s));
		
    t1.start ();
		
    Thread t2 = new Thread (new T2 (s));
		
    t2.start ();
		
    Thread t3 = new Thread (new T3 (s));
		
    t3.start ();
		

	}


}