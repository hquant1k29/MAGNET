public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, String [] permissions,int [] grantResults) {
	
    if(requestCode == mRequestCode) {
		
        if(grantResults.length > 0) {
			
            if(Stream.of(grantResults).reduce((a, b) -> a * b).orElse(-1) == PackageManager.PERMISSION_GRANTED)
                mRequestPermissionListener.onSuccess();
				
            else
                mRequestPermissionListener.onFailed();
				
        
			}
        else mRequestPermissionListener.onFailed();
			
    
		}

	}


}