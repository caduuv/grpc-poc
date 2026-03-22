package br.com.kodenfordevs.grpc_server_poc;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.grpc.server.port=0")
class GrpcServerPocApplicationTests {

	@Test
	void contextLoads() {
	}

}
