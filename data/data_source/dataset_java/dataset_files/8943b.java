public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId,@RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    try  {
		
        Product product = productService.getProduct(request.getProductId());
			
        return new ResponseEntity<>(product, HttpStatus.OK);
			
    
		} catch (NoSuchElementException e)  {
		
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
			
    
		}

	}


}