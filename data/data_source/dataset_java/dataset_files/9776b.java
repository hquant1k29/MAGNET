public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode,@NonNull String [] permissions,@NonNull int [] grantResults)  {
	
  PermissionResultHandler resultHandler = getPermissionResultHandler();
		
  resultHandler.handleResult(requestCode, mRequestCode, grantResults, mRequestPermissionListener);
		

	}


}