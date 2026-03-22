package br.com.kodenfordevs.grpc_client_poc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.grpc.client.GrpcChannelFactory;

import br.com.kodenfordevs.grpc_server_poc.proto.SimpleGrpc;

@SpringBootApplication
public class GrpcClientPocApplication {

	public static void main(String[] args) {
		SpringApplication.run(GrpcClientPocApplication.class, args);
	}

	@Bean
	SimpleGrpc.SimpleBlockingStub stub(GrpcChannelFactory channels) {
		return SimpleGrpc.newBlockingStub(channels.createChannel("0.0.0.0:9090"));
	}

}
