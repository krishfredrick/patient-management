package com.example.billingservice.grpc;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.stub.StreamObserver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class BillingGrpcService extends BillingServiceGrpc.BillingServiceImplBase {

    private static final Logger log = LoggerFactory.getLogger(BillingGrpcService.class);

    @Override
    public void createBillingAccount(
            BillingRequest request,
            StreamObserver<BillingResponse> responseObserver) {

        log.info("REQUEST RECEIVED");

        BillingResponse response = BillingResponse.newBuilder()
                .setStatus("ACTIVE")
                .setAccountId("79123")
                .build();

        log.info("BEFORE onNext");
        responseObserver.onNext(response);
        log.info(response.toString());

        log.info("BEFORE onCompleted");
        responseObserver.onCompleted();

        log.info("RPC COMPLETED");
    }
}
