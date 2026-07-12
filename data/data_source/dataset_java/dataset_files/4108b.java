public class GPTCloneBench  {

public void onRequestPermissionsResult (int requestCode,@NonNull
String [] permissions,@NonNull
int [] grantResults)  {
	
    super.onRequestPermissionsResult (requestCode, permissions, grantResults);
		
    if (requestCode == REQUEST_CODE_STORAGE && grantResults [0] == PackageManager.PERMISSION_GRANTED)  {
		
    
		} else  {
		
    
		}

	}


}