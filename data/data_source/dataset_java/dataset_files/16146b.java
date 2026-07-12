public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults)  {
	
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		
    for (int i = 0;
		 i < permissions.length;
		 i++)  {
		
        if (grantResults[i] == PackageManager.PERMISSION_GRANTED)  {
			
            // Do something here.
        
			} else  {
			
            // Do something else here.
        
			}
    
		}

	}


}