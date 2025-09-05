package com.org.ekart.service;

import com.org.ekart.dto.UserRequestDTO;
import com.org.ekart.dto.UserResponseDTO;

public interface UserService {

	   UserResponseDTO register(UserRequestDTO dto);
	   UserResponseDTO getById(Long id);
}
