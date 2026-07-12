public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, String [] permissions, int [] grantResults) {
	
    if(requestCode == mRequestCode) {
		
        int i = 0;
			
        while(i < grantResults.length) {
			
            if(grantResults[i] != PackageManager.PERMISSION_GRANTED) {
				
                mRequestPermissionListener.onFailed();
					
                return;
					
            
				}
            i++;
				
        
			}
        mRequestPermissionListener.onSuccess();
			
    
		}

	}


}