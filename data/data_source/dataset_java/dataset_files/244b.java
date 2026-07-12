public class GPTCloneBench  {

 public void onRequestPermissionsResult (int requestCode,@NonNull
String [] permissions,@NonNull
int [] grantResults)  {
	if (requestCode == mRequestCode)  {
		
            if (grantResults.length > 0)  {
			
                for (int i: grantResults)  {
				
                    if (i != PackageManager.PERMISSION_GRANTED)  {
					
                        mRequestPermissionListener.onFailed();
						
                        return;
						
                    
					}
                
				}
                mRequestPermissionListener.onSuccess();
				
            
			} else  {
			
                mRequestPermissionListener.onFailed();
				
            
			}
        
		}

	}


}