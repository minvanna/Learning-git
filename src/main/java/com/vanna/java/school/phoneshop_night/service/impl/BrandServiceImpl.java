package com.vanna.java.school.phoneshop_night.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import com.vanna.java.school.phoneshop_night.entity.Brand;
import com.vanna.java.school.phoneshop_night.exception.ApiException;
import com.vanna.java.school.phoneshop_night.exception.ResourceNotFoundException;
import com.vanna.java.school.phoneshop_night.repository.BrandRepository;
import com.vanna.java.school.phoneshop_night.service.BrandService;

@Service
public class BrandServiceImpl implements BrandService{
	@Autowired
	private BrandRepository brandRepository;
	
	
	
	

	@Override
	public Brand create(Brand brand) {
		return brandRepository.save(brand);
	}





	@Override
	public Brand getById(Integer id) {
		/*
		Optional<Brand> brandOptional = brandRepository.findById(id);
		if(brandOptional.isPresent()) {
			return brandOptional.get();
		}
	    //throw new HttpClientErrorException(HttpStatus.NOT_FOUND,    "Brand with id = " + id + " not found");
		throw new HttpClientErrorException(HttpStatus.NOT_FOUND,  String.format( "Brand with id = %d not found" ,id));
		*/
		return brandRepository.findById(id)
				//.orElseThrow(() -> new HttpClientErrorException(HttpStatus.NOT_FOUND,  String.format( "Brand with id = %d not found" ,id)));
				.orElseThrow(()    ->    new ResourceNotFoundException("Brand", id));
	}





	@Override
	public Brand update(Integer id, Brand brandUpdate) {
		// TODO Auto-generated method stub
		Brand brand = getById(id);
		brand.setName(brandUpdate.getName()); // @TOO improve update
		return brandRepository.save(brand);
	}
	
}




