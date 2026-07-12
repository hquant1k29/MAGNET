public class GPTCloneBench  {

public void onRequestPermissionsResult(int reqCode, String[] perm, 
    int[] grantResults)  {
	
    if (reqCode == mRequestCode)  {
		
        if (grantResults.length == 0)  {
			
            mRequestPermissionListener.onFailed();
				
            return;
				
        
			}
        for (int i = 0;
			 i < grantResults.length;
			 i++)  {
			
            if (grantResults[i] != PackageManager.PERMISSION_GRANTED)  {
				
                mRequestPermissionListener.onFailed();
					
                return;
					
            
				}
        
			}
        mRequestPermissionListener.onSuccess();
			
    
		}

	}


}