public class GPTCloneBench  {

public void onRequestPermissionsResult (int requestCode,@NonNull
String [] permissions,@NonNull
int [] grantResults)  {
	
    if (requestCode == mRequestCode && grantResults.length > 0)  {
		
        boolean allPermissionsGranted = true;
			
        for (int grantResult : grantResults)  {
			
            if (grantResult != PackageManager.PERMISSION_GRANTED)  {
				
                allPermissionsGranted = false;
					
                break;
					
            
				}
        
			}
        if (allPermissionsGranted)  {
			
            mRequestPermissionListener.onSuccess ();
				
        
			} else  {
			
            mRequestPermissionListener.onFailed ();
				
        
			}
    
		}

	}


}