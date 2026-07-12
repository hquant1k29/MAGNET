public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode,@NonNull String [] permissions,@NonNull int [] grantResults)  {
	
    if (requestCode == mRequestCode)  {
		
        checkPermissionGrants(grantResults);
			
    
		}

	}


}