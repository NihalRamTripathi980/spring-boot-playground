package com.nihal.practice_35.__21;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import com.corebridge.hash.enums.HashingAlgorithm;
import com.corebridge.hash.implementation.DefaultHashFunction;

@SpringBootApplication()
@EnableAsync
@EnableTransactionManagement
public class Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {


		DefaultHashFunction hashFunction = new DefaultHashFunction(HashingAlgorithm.SHA_256);
		String dataToHash = "This is the data to be hashed.";
		String hash = hashFunction.hash(dataToHash);
		System.out.println("Generated Hash: " + hash);

		boolean isHashVerified = hashFunction.verify(hash, dataToHash);
		System.out.println("Hash Verified: " + isHashVerified);
	}
}
