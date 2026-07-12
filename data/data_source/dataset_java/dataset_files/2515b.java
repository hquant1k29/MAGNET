public class GPTCloneBench  {

public void onRequestPermissionsResult (int requestCode, String [] permissions, int [] grantResults)  {
	
    super.onRequestPermissionsResult (requestCode, permissions, grantResults);
		
    switch (requestCode)  {
		
        case REQUEST_READ_PHONE_STATE :  {
			
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
				
                    showToast("Permission granted.");
					
                    finish();
					
                    startActivity(getIntent());
					
                
				} else  {
				
                    showToast("The app was not allowed to get your phone state. Hence, it cannot function properly. Please consider granting it this permission" );
					
                
				}
            
			}
            
        case REQUEST_ACCESS_FINE_LOCATION :  {
			
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
				
                    showToast("Permission granted.");
					
                    finish();
					
                    startActivity(getIntent());
					
                
				} else  {
				
                    showToast("The app was not allowed to get your location. Hence, it cannot function properly. Please consider granting it this permission");
					
                
				}
            
			}        case REQUEST_WRITE_STORAGE :  {
			
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
				
                    showToast("Permission granted.");
					
                    finish();
					
                    startActivity(getIntent());
					
                
				} else  {
				
                    showToast("The app was not allowed to write to your storage. Hence, it cannot function properly. Please consider granting it this permission");
					
                
				}
            
			}
    
		}

	}


}