public class GPTCloneBench  {

@Override
protected void onActivityResult(int requestCode, int resultCode, Intent data) {
	
    super.onActivityResult(requestCode, resultCode, data);
		
    if(requestCode == IMAGE_REQUEST) {
		
        try  {
			
            Bitmap readImage = BitmapFactory.decodeFile(fileDir+"/temp.jpg");
				
            imageView.setImageBitmap(readImage);
				
        
			} catch (Exception e) {
			
            e.printStackTrace();
				
        
			}
    
		}

	}


}