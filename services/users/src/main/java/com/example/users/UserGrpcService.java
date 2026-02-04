package com.example.users;

import com.example.proto.UserProto.GetUserRequest;
import com.example.proto.UserProto.GetUserResponse;
import com.example.proto.UserServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class UserGrpcService extends UserServiceGrpc.UserServiceImplBase {

  @Override
  public void getUser(GetUserRequest request, StreamObserver<GetUserResponse> responseObserver) {
    GetUserResponse response =
        GetUserResponse.newBuilder()
            .setUserId(request.getUserId())
            .setName("User " + request.getUserId())
            .setEmail(request.getUserId() + "@example.com")
            .build();

    responseObserver.onNext(response);
    responseObserver.onCompleted();
  }
}
