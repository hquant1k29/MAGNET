public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults)  {
	
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		
    switch (requestCode)  {
		
        case MY_PERMISSIONS_REQUEST_READ_CONTACTS:  {
			
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
				
                // permission was granted
            
				} else  {
				
                // permission was denied
            
				}
            return;
				
        
			}
    
		}

	}


}