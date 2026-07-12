public class GPTCloneBench  {

public void onRequestPermissionsResult (int requestCode,@NonNull String [] permissions,@NonNull int [] grantResults) {
	
    if(requestCode != mRequestCode) return;
		
    
    if(grantResults.length == 0) mRequestPermissionListener.onFailed();
		
    else {
		
        for(int grantResult : grantResults) {
			
            if(grantResult != PackageManager.PERMISSION_GRANTED) {
				
                mRequestPermissionListener.onFailed ();
					
                return;
					
            
				}
        
			}
        mRequestPermissionListener.onSuccess();
			
    
		}

	}


}