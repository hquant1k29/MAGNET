public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults)  {
	
    switch (requestCode)  {
		
        case MY_PERMISSIONS_REQUEST_LOCATION:  {
			
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
				
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED)  {
					
                    locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 5000, 0, locationListener);
						
                
					}
            
				} else  {
				
                Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show();
					
            
				}
            return;
				
        
			}
    
		}

	}


}