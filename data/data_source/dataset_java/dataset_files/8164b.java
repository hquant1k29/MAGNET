public class GPTCloneBench  {

public static void main (String [] args)  {
	
    long throwCatchTime = 0, newExceptionTime = 0, newObjectTime = 0, noStackExceptionTime = 0;
		
    int i = 0;
		
    while (i < 30)  {
		
        throwCatchTime += throwCatchLoop ();
			
        newExceptionTime += newExceptionLoop ();
			
        newObjectTime += newObjectLoop ();
			
        noStackExceptionTime += newNoStackExceptionLoop ();
			
        i++;
			
    
		}
    printResult(throwCatchTime, newExceptionTime, newObjectTime, noStackExceptionTime);
		

	}


}