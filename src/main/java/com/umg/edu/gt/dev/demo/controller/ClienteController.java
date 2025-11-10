package com.umg.edu.gt.dev.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.NativeWebRequest;

import com.umg.edu.gt.dev.model.Cliente;
import com.umg.edu.gt.dev.model.ClienteInput;
import com.umg.edu.gt.dev.spec.ClientesApi;

import jakarta.validation.Valid;

@RestController
public class ClienteController implements ClientesApi {
	

	@Override
	public Optional<NativeWebRequest> getRequest() {
		// TODO Auto-generated method stub
		return ClientesApi.super.getRequest();
	}

	@Override
	public ResponseEntity<List<Cliente>> clientesGet() {
		// TODO Auto-generated method stub
		return ClientesApi.super.clientesGet();
	}

	@Override
	public ResponseEntity<Cliente> clientesIdGet(Integer id) {
		// TODO Auto-generated method stub
		return ClientesApi.super.clientesIdGet(id);
	}

	@Override
	public ResponseEntity<Cliente> clientesPost(@Valid ClienteInput clienteInput) {
		// TODO Auto-generated method stub
		return ClientesApi.super.clientesPost(clienteInput);
	}

	
	
}
