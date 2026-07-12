public class GPTCloneBench  {

 public void onRequestPermissionsResult (int requestCode,@NonNull
String [] permissions,@NonNull
int [] grantResults)  {
	
    if (requestCode == REQUEST_CODE_CAMERA && grantResults [0] == PackageManager.PERMISSION_GRANTED)  {
		
        Log.d("TAG", "Camera permission granted");
			
    
		} else  {
		
        Log.d("TAG", "Camera permission denied");
			
    
		}

	}


}