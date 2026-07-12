public class GPTCloneBench  {

 public void onRequestPermissionsResult (int requestCode,@NonNull
String [] permissions,@NonNull
int [] grantResults)  {
	if (requestCode == mRequestCode)  {
		
            if (grantResults.length == 0)  {
			
                mRequestPermissionListener.onFailed();
				
            
			} else  {
			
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


}