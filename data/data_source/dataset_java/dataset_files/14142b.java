public class GPTCloneBench  {

private String getContactName(Context context, String phone_number)  {
	
    String contactName = "";
		
    String selection = ContactsContract.CommonDataKinds.Phone.NUMBER + " = ?";
		
    Cursor cursor = context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, selection, new String[]  {
		 phone_number 
		}, null);
		
    if(cursor.moveToFirst())  {
		
        contactName = cursor.getString(cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME));
			
        cursor.close();
			
    
		}
    return contactName;
		

	}


}