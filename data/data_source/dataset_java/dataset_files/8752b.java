public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId,@RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
	try  {
		
    	Optional<Product> productOptional = productService.getProduct(request.getProductId());
			
    	if (productOptional.isPresent())  {
			
        	return new ResponseEntity<>(productOptional.get(), HttpStatus.OK);
				
    	
			}
    
		} catch (Exception e)  {
		
    	return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
			
    
		}

	}


}