public class GPTCloneBench  {

 public void onRequestPermissionsResult (int requestCode,@NonNull
String [] permissions,@NonNull
int [] grantResults)  {
	
    if (requestCode == mRequestCode)  {
		
        int grantedCount = 0;
			
        if (grantResults.length > 0)  {
			
            for (int grantResult : grantResults)  {
				
                if (grantResult == PackageManager.PERMISSION_GRANTED)  {
					
                    grantedCount++;
						
                
					}else {
					 
                    mRequestPermissionListener.onFailed ();
						
                    return;
						
                
					}
            
				}
            if(grantedCount == grantResults.length) 
                mRequestPermissionListener.onSuccess ();
				
        
			} else  {
			
            mRequestPermissionListener.onFailed ();
				
        
			}
    
		}

	}


}