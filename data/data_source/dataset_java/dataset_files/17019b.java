public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, String [] permissions, int [] grantResults)  {
	
    switch (requestCode)  {
		
        case mRequestCode:
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
			
                mRequestPermissionListener.onSuccess();
				
            
			} else  {
			
                mRequestPermissionListener.onFailed();
				
            
			}
            break;
			
        default:
            super.onRequestPermissionsResult(requestCode, permissions, grantResults);
			
    
		}

	}


}