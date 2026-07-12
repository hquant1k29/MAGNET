public class GPTCloneBench  {

public static void main (String args [])  {
	
    Object sharedObjectA = new Object ();
		
    MyClass sampleA = new MyClass ();
		
    sampleA.myObject = sharedObjectA;
		
    MyClass sampleB = sampleA;
		
    System.out.println (sampleA.sharedObject == sampleB.sharedObject);
		
    System.out.println (sampleA == sampleB);
		

	}


}