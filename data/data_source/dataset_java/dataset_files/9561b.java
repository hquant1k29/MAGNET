public class GPTCloneBench  {

public void onRequestPermissionsResult (int requestCode,@NonNull
String [] permissions,@NonNull
int [] grantResults)  {
	
    int index = getIndex(requestCode);
		
    if (index != 0)  {
		
        performChecks (index);
			
    
		}

	}


}