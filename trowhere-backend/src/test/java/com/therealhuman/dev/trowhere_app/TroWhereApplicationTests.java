package com.therealhuman.dev.trowhere_app;

import java.util.Scanner;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TroWhereApplicationTests {

	@Test
	void contextLoads() {
        try (Scanner input = new Scanner(System.in)) {
            String text = input.nextLine();
        }
	}

}
