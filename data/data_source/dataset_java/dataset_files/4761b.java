public class GPTCloneBench  {

 public void onRequestPermissionsResult (int requestCode,@NonNull
String [] permissions,@NonNull
int [] grantResults)  {
	if (requestCode == mRequestCode)  {
		
            if (grantResults.length > 0)  {
			
                for (int i=0;
				 i<grantResults.length;
				 i++)  {
				
                    if (grantResults[i] == PackageManager.PERMISSION_DENIED)  {
					
                        mRequestPermissionListener.onFailure();
						
                        return;
						
                    
					}
                
				}
                mRequestPermissionListener.onSuccess();
				
            
			}
        
		} else  {
		
            mRequestPermissionListener.onFailed();
			
        
		}

	}


}