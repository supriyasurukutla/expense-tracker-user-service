package com.supriya.user_service;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.supriya.user_service.repository.UserRepository;

@SpringBootTest(
	    properties = {
	            "jwt.secret=test-secret-key-test-secret-key",
	            "jwt.expiration=3600000"
	        }
	    )
@EnableAutoConfiguration(exclude = {
	    DataSourceAutoConfiguration.class,
	    HibernateJpaAutoConfiguration.class
	})
class UserServiceApplicationTests {

	@Test
	void contextLoads() {
	}
	
	  @Configuration
	    static class MockConfig {

	        @Bean
	        UserRepository userRepository() {
	            return Mockito.mock(UserRepository.class);
	        }
	    }

}
