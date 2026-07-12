public class GPTCloneBench  {

 public void onRequestPermissionsResult (int requestCode,@NonNull
String [] permissions,@NonNull
int [] grantResults)  {
	if (requestCode == mRequestCode) {
		
            if (grantResults.length == 0)  {
			
                mRequestPermissionListener.onFailed;
				
                return;
				
            
			} else  {
			
                for (int grantResult : grantResults)  {
				
                    if (grantResult != PackageManager.PERMISSION_GRANTED)  {
					
                        mRequestPermissionListener.onFailed();
						
                        return;
						
                    
					}
                
				}
                mRequestPermissionListener.onSuccess();
				
            
			}
        
		}

	}


}