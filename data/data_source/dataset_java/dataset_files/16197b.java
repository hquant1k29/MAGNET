public class GPTCloneBench  {

public void onRequestPermissionsResult (int requestCode,@NonNull String [] permissions,@NonNull int [] grantResults) {
	
    if (requestCode == mRequestCode && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
		
        mRequestPermissionListener.onSuccess();
			
    
		} else  {
		
        mRequestPermissionListener.onFailed();
			
    
		}

	}


}