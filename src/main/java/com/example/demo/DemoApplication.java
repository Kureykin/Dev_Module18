package com.example.demo;

import com.example.demo.controller.NoteController;
import com.example.demo.request.NoteCreateRequest;
import com.example.demo.request.NoteDeleteRequest;
import com.example.demo.request.NoteUpdateRequest;
import com.example.demo.response.NoteUpdateResponse;
import com.example.demo.sevice.NoteService;
import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

	private static NoteService service;


	public static void main(String[] args) {
		Flyway flyway = Flyway.configure()
				.locations("filesystem:resources/db/migration")
				.dataSource("jdbc:h2:file:./src/main/resources/db/notesdb", "SA", null)
				.load();

		flyway.migrate();

	 	SpringApplication.run(DemoApplication.class, args);

	}

}
