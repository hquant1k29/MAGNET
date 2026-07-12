public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Object sharedObject = new Object ();
		
    MyClass sampleA = new MyClass (sharedObject);
		
    MyClass sampleB = new MyClass (sharedObject);
		
    System.out.println (Objects.same(sampleA.sharedObject, sampleB.sharedObject));
		
    System.out.println (sampleA == sampleB);
		

	}


}