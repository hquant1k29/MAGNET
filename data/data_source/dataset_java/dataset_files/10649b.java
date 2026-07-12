public class GPTCloneBench  {

private HSSFFont transform(HSSFWorkbook workbook, XSSFFont fontOld)  {
	
    HSSFFont fontNew = workbook.createFont();
		
    for (Method m : fontOld.getClass().getDeclaredMethods())  {
		
        try  {
			
            fontNew.getClass().getDeclaredMethod(m.getName()).invoke(fontNew, m.invoke(fontOld));
				
        
			} catch (Exception e)  {
			
            // Ignore if the method does not exist in new font
        
			}
    
		}
    return fontNew;
		

	}


}