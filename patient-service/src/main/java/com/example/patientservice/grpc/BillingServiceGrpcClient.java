package com.example.patientservice.grpc;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;


@Slf4j
@Service
public class BillingServiceGrpcClient {

    private final BillingServiceGrpc.BillingServiceBlockingStub blockingStub;

    public BillingServiceGrpcClient(
            @Value("${billing.service.address:localhost}")  String address,
            @Value("${billing.service.gprc.port:9001}") int serverPort
        ) {
        log.info("Connection Billing Service GRPC service at {}:{}", address, serverPort);
        ManagedChannel channel = ManagedChannelBuilder.forAddress(address, serverPort).usePlaintext()
                .build();
        this.blockingStub = BillingServiceGrpc.newBlockingStub(channel);
    }

    public BillingResponse createBillingAccount(String patientId, String name, String email){
        BillingRequest request = BillingRequest.newBuilder()
                .setName(name)
                .setEmail(email)
                .setPatientId(patientId)
                .build();

        BillingResponse response = blockingStub.createBillingAccount(request);
        log.info("Received response from grpc: {}", response);
        return response;
    }
}
