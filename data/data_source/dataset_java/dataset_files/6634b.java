public class GPTCloneBench  {

 public static void main (String args [])  {
	
    Object sharedObject = new Object ();
		
    MyClass sampleA = new MyClass ();
		
    MyClass sampleB = new MyClass ();
		
    sampleA.myObject = sharedObject;
		
    sampleB.myObject = sharedObject;
		
    System.out.println (Objects.equals(sampleA.sharedObject, sampleB.sharedObject));
		
    System.out.println (sampleA == sampleB);
		

	}


}