package com.example.checkout;

import com.example.checkout.proto.UserProto.GetUserRequest;
import com.example.checkout.proto.UserProto.GetUserResponse;
import com.example.checkout.proto.UserServiceGrpc;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
public class UserClientService {
  
  @GrpcClient("users")
  private UserServiceGrpc.UserServiceBlockingStub userServiceStub;
  
  public GetUserResponse getUser(String userId) {
    GetUserRequest request = GetUserRequest.newBuilder()
        .setUserId(userId)
        .build();
    return userServiceStub.getUser(request);
  }
}