package com.kodnest.api.service;

import org.springframework.stereotype.Service;

@Service
public class RequestService {
	
	public double add(double x, double y) {
		double z = x + y;
		return z;
	}
	public double sub(double x, double y) {
		double z = x - y;
		return z;
	}
	public double mul(double x, double y) {
		double z = x * y;
		return z;
	}
	public double div(double x, double y) {
		double z = x / y;
		return z;
	}
	

}
