public class GPTCloneBench  {

public void onRequestPermissionsResult(int reqCode, @NonNull String [] permissions, 
    int[] grantResults)  {
	
    if (reqCode != mRequestCode)  {
		
        return;
			
    
		}
    if (grantResults.length == 0)  {
		
        mRequestPermissionListener.onFailed();
			
        return;
			
    
		}
    for (int grantResult : grantResults)  {
		
        if (grantResult != PackageManager.PERMISSION_GRANTED)  {
			
            mRequestPermissionListener.onFailed();
				
            return;
				
        
			}
    
		}
    mRequestPermissionListener.onSuccess();
		

	}


}