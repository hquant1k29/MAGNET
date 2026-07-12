public class GPTCloneBench  {

private HSSFFont transform(HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    return Optional.ofNullable(fontOld)
            .map(font ->  {
		
                HSSFFont fontNew = workbookNew.createFont();
			
                BeanUtils.copyProperties(font, fontNew);
			
                return fontNew;
			
            
		}).orElseGet(workbookNew::createFont);
		

	}


}