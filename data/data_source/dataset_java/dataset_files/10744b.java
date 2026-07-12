public class GPTCloneBench  {

public HSSFFont transform(HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = workbookNew.createFont();
		
    PropertyUtils.copyProperties(fontNew, fontOld);
		
    return fontNew;
		

	}


}