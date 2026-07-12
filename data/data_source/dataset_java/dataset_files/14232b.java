public class GPTCloneBench  {

private void transform(HSSFCell formerCell, XSSFCell subsequentCell)  {
	
    copyComment(formerCell, subsequentCell);
		
    manageCellStyle(formerCell, subsequentCell);
		
    setValueByCellType(formerCell, subsequentCell);
		

	}


}