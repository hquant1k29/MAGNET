public class GPTCloneBench  {

 public void onRequestPermissionsResult (int requestCode,@NonNull
String [] permissions,@NonNull
int [] grantResults)  {
	
   boolean granted = false;
		
   for (int grantResult : grantResults)  {
		
       if (grantResult == PackageManager.PERMISSION_GRANTED)  {
			
           granted = true;
				
           break;
				
        
			}
   
		}
   if (granted && requestCode == mRequestCode)
       mRequestPermissionListener.onSuccess();
		
   else
       mRequestPermissionListener.onFailed();
		

	}


}