public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Object sharedObject = new Object ();
		
    MyClass sampleA = new MyClass ();
		
    MyClass sampleB = new MyClass ();
		
    sampleA.setSampleObject(sharedObject);
		
    sampleB.setSampleObject(sharedObject);
		
    System.out.println (sampleA.sharedObject == sampleB.sharedObject);
		
    System.out.println (sampleA.equals(sampleB));
		

	}


}