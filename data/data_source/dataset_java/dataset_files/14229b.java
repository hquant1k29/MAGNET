public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Object sharedObject = new Object ();
		
    MyClass sampleA = new MyClass ();
		
    MyClass sampleB = new MyClass ();
		
    sampleA.assignSharedObject(sharedObject);
		
    sampleB.assignSharedObject(sharedObject);
		
    System.out.println (sampleA.sharedObject == sampleB.sharedObject);
		
    System.out.println (sampleA.equals(sampleB));
		

	}


}