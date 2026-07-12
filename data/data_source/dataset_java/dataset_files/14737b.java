public class GPTCloneBench  {

@Override
protected void onActivityResult(int reqCode, int resCode, Intent data) {
	
    super.onActivityResult(reqCode, resCode, data);
		
    if(reqCode == CAMERA_REQ) {
		
        try {
			
            Bitmap bmp = BitmapFactory.decodeFile(fileDir+"temp.jpg");
				
            imgView.setImageBitmap(bmp);
				
        
			} catch (Exception e) {
			
            Log.e("Exception",e.toString());
				
        
			}
    
		}

	}


}