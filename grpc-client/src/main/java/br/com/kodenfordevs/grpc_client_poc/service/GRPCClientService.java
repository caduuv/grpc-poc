package br.com.kodenfordevs.grpc_client_poc.service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.kodenfordevs.grpc_server_poc.proto.HelloRequest;
import br.com.kodenfordevs.grpc_server_poc.proto.SimpleGrpc;

@RestController
public class GRPCClientService {

    private final SimpleGrpc.SimpleBlockingStub stub;

    public GRPCClientService(SimpleGrpc.SimpleBlockingStub stub) {
        this.stub = stub;
    }

    @GetMapping("/hello")
    public String sayHello(@RequestParam String name) {
        return stub.sayHello(HelloRequest.newBuilder().setName(name).build()).getMessage();
    }

}
