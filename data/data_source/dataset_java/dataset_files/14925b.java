public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults)  {
	
    switch (requestCode)  {
		
        case MY_PERMISSIONS_REQUEST_READ_CONTACTS:  {
			
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
				
                loadContacts();
					
            
				} else  {
				
                Toast.makeText(MainActivity.this, "Failed to get permission.", Toast.LENGTH_SHORT).show();
					
            
				}
            return;
				
        
			}
    
		}

	}


}