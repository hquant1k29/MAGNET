public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults)  {
	
    if (requestCode == mRequestCode)  {
		
        if (grantResults.length > 0)  {
			
            boolean grantDenied = false;
				
            for (int grantResult : grantResults)  {
				
                if (grantResult != PackageManager.PERMISSION_GRANTED)  {
					
                    grantDenied = true;
						
                    break;
						
                
					}
            
				}
            if (grantDenied)  {
				
                mRequestPermissionListener.onFailed();
					
            
				} else  {
				
                mRequestPermissionListener.onSuccess();
					
            
				}
        
			} else  {
			
            mRequestPermissionListener.onFailed();
				
        
			}
    
		}

	}


}