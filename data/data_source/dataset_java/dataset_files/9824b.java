public class GPTCloneBench  {

public static void main (String args [])  {
	
    Object sharedObjectA = new Object ();
		
    MyClass sampleA = new MyClass (sharedObjectA);
		
    MyClass sampleB = new MyClass (sharedObjectA);
		
    System.out.println (sampleA.sharedObject == sampleB.sharedObject);
		
    System.out.println (sampleA == sampleB);
		

	}


}