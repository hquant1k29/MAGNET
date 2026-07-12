public class GPTCloneBench  {

public static void main (String [] args)  {
	
    long throwCatchTime = 0, newExceptionTime = 0, newObjectTime = 0, noStackExceptionTime = 0;
		
    int i = 0;
		
    do  {
		
        throwCatchTime += throwCatchLoop ();
			
        newExceptionTime += newExceptionLoop ();
			
        newObjectTime += newObjectLoop ();
			
        noStackExceptionTime += newNoStackExceptionLoop ();
			
        i++;
			
    
		} while (i < 30);
		
    printResult(throwCatchTime, newExceptionTime, newObjectTime, noStackExceptionTime);
		

	}


}