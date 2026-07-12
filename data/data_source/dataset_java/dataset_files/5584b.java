public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults)  {
	
    if (requestCode == mRequestCode)  {
		
        if (grantResults.length > 0)  {
			
            boolean grantGranted = true;
				
            for (int grantResult : grantResults)  {
				
                if (grantResult != PackageManager.PERMISSION_GRANTED)  {
					
                    grantGranted = false;
						
                    break;
						
                
					}
            
				}
            if (grantGranted)  {
				
                mRequestPermissionListener.onSuccess();
					
            
				} else  {
				
                mRequestPermissionListener.onFailed();
					
            
				}
        
			} else  {
			
            mRequestPermissionListener.onFailed();
				
        
			}
    
		}

	}


}