package org.mind.service;

import org.mind.model.RegisterModel;
import org.mind.repository.RegisterRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class RegisterServiceImpl implements RegisterService{

	@Autowired
	RegisterRepo regRepo;
	
	@Override
	public int add(RegisterModel rm) {
		return regRepo.add(rm);
	}

}
