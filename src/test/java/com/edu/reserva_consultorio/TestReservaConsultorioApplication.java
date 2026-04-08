package com.edu.reserva_consultorio;

import org.springframework.boot.SpringApplication;

public class TestReservaConsultorioApplication {

	public static void main(String[] args) {
		SpringApplication.from(ReservaConsultorioApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
