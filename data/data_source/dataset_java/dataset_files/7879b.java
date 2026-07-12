public class GPTCloneBench  {

public void onRequestPermissionsResult (int requestCode,@NonNull String [] permissions,@NonNull int [] grantResults)  {
	
    if(requestCode == mRequestCode && grantResults != null && grantResults.length > 0)  {
		
        int result = grantResults[0];
			
        for (int grantResult : grantResults)  {
			
            result = result & grantResult;
				
        
			}
        if (result != PackageManager.PERMISSION_GRANTED)  {
			
            mRequestPermissionListener.onFailed();
				
        
			} else  {
			
            mRequestPermissionListener.onSuccess();
				
        
			}
    
		}

	}


}