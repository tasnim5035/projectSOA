package com.project.service;

import java.util.Map;

import com.project.entities.Client;

public interface ClientService {

	
	public Map<String ,String> addClient(Client cl);

	Client getClientById(Long clientId);
}
