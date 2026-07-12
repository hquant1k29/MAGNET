public class GPTCloneBench  {

 public void onRequestPermissionsResult (int requestCode, String [] permissions, int [] grantResults)  {
	
    super.onRequestPermissionsResult (requestCode, permissions, grantResults);
		
    switch (requestCode)  {
		
        case REQUEST_READ_PHONE_STATE :
             {
			
                if (grantResults.length > 0 && grantResults [0] == PackageManager.PERMISSION_GRANTED)  {
				
                    Toast.makeText (LoginActivity.this, "Permission achieved.", Toast.LENGTH_SHORT).show ();
					
                    finish ();
					
                    startActivity (getIntent ());
					
                
				} else  {
				
                    Toast.makeText (LoginActivity.this, "This app was not permitted to access your phone state. Without this permission, it cannot operate successfully. Please consider granting it access to continue using this app.", Toast.LENGTH_LONG).show ();
					
                
				}
            
			} case REQUEST_ACCESS_FINE_LOCATION :
             {
			
                if (grantResults.length > 0 && grantResults [0] == PackageManager.PERMISSION_GRANTED)  {
				
                    Toast.makeText (LoginActivity.this, "Permission approved.", Toast.LENGTH_SHORT).show ();
					
                    finish ();
					
                    startActivity (getIntent ());
					
                
				} else  {
				
                    Toast.makeText (LoginActivity.this, "Unfortunately, this app was not given permission to access your location. Without this permission, it cannot operate as intended. Please consider authorising it to keep using this app.", Toast.LENGTH_LONG).show ();
					
                
				}
            
			} case REQUEST_WRITE_STORAGE :
             {
			
                if (grantResults.length > 0 && grantResults [0] == PackageManager.PERMISSION_GRANTED)  {
				
                    Toast.makeText (LoginActivity.this, "Permission recognized.", Toast.LENGTH_SHORT).show ();
					
                    finish ();
					
                    startActivity (getIntent ());
					
                
				} else  {
				
                    Toast.makeText (LoginActivity.this, "This app was refused the right to write to your storage. Without this permission, it cannot operate accurately. Please consider allowing it this permission to continue using this app.", Toast.LENGTH_LONG).show ();
					
                
				}
            
			}
		}

	}


}