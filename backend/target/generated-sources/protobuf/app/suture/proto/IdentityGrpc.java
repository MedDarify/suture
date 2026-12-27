package app.suture.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class IdentityGrpc {

  private IdentityGrpc() {}

  public static final java.lang.String SERVICE_NAME = "suture.Identity";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.AppState> getGetStateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetState",
      requestType = app.suture.proto.Empty.class,
      responseType = app.suture.proto.AppState.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.AppState> getGetStateMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Empty, app.suture.proto.AppState> getGetStateMethod;
    if ((getGetStateMethod = IdentityGrpc.getGetStateMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getGetStateMethod = IdentityGrpc.getGetStateMethod) == null) {
          IdentityGrpc.getGetStateMethod = getGetStateMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Empty, app.suture.proto.AppState>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetState"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.AppState.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("GetState"))
              .build();
        }
      }
    }
    return getGetStateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.SetUpRequest,
      app.suture.proto.Session> getSetUpMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetUp",
      requestType = app.suture.proto.SetUpRequest.class,
      responseType = app.suture.proto.Session.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.SetUpRequest,
      app.suture.proto.Session> getSetUpMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.SetUpRequest, app.suture.proto.Session> getSetUpMethod;
    if ((getSetUpMethod = IdentityGrpc.getSetUpMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getSetUpMethod = IdentityGrpc.getSetUpMethod) == null) {
          IdentityGrpc.getSetUpMethod = getSetUpMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.SetUpRequest, app.suture.proto.Session>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetUp"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.SetUpRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Session.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("SetUp"))
              .build();
        }
      }
    }
    return getSetUpMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.SignInRequest,
      app.suture.proto.Session> getSignInMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SignIn",
      requestType = app.suture.proto.SignInRequest.class,
      responseType = app.suture.proto.Session.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.SignInRequest,
      app.suture.proto.Session> getSignInMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.SignInRequest, app.suture.proto.Session> getSignInMethod;
    if ((getSignInMethod = IdentityGrpc.getSignInMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getSignInMethod = IdentityGrpc.getSignInMethod) == null) {
          IdentityGrpc.getSignInMethod = getSignInMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.SignInRequest, app.suture.proto.Session>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SignIn"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.SignInRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Session.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("SignIn"))
              .build();
        }
      }
    }
    return getSignInMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Token,
      app.suture.proto.Me> getWhoIsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "WhoIs",
      requestType = app.suture.proto.Token.class,
      responseType = app.suture.proto.Me.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Token,
      app.suture.proto.Me> getWhoIsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Token, app.suture.proto.Me> getWhoIsMethod;
    if ((getWhoIsMethod = IdentityGrpc.getWhoIsMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getWhoIsMethod = IdentityGrpc.getWhoIsMethod) == null) {
          IdentityGrpc.getWhoIsMethod = getWhoIsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Token, app.suture.proto.Me>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "WhoIs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Token.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Me.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("WhoIs"))
              .build();
        }
      }
    }
    return getWhoIsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Token,
      app.suture.proto.Empty> getSignOutMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SignOut",
      requestType = app.suture.proto.Token.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Token,
      app.suture.proto.Empty> getSignOutMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Token, app.suture.proto.Empty> getSignOutMethod;
    if ((getSignOutMethod = IdentityGrpc.getSignOutMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getSignOutMethod = IdentityGrpc.getSignOutMethod) == null) {
          IdentityGrpc.getSignOutMethod = getSignOutMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Token, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SignOut"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Token.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("SignOut"))
              .build();
        }
      }
    }
    return getSignOutMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.PasswordChange,
      app.suture.proto.Empty> getChangePasswordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangePassword",
      requestType = app.suture.proto.PasswordChange.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.PasswordChange,
      app.suture.proto.Empty> getChangePasswordMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.PasswordChange, app.suture.proto.Empty> getChangePasswordMethod;
    if ((getChangePasswordMethod = IdentityGrpc.getChangePasswordMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getChangePasswordMethod = IdentityGrpc.getChangePasswordMethod) == null) {
          IdentityGrpc.getChangePasswordMethod = getChangePasswordMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.PasswordChange, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangePassword"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.PasswordChange.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("ChangePassword"))
              .build();
        }
      }
    }
    return getChangePasswordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.People> getListPeopleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPeople",
      requestType = app.suture.proto.Empty.class,
      responseType = app.suture.proto.People.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.People> getListPeopleMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Empty, app.suture.proto.People> getListPeopleMethod;
    if ((getListPeopleMethod = IdentityGrpc.getListPeopleMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getListPeopleMethod = IdentityGrpc.getListPeopleMethod) == null) {
          IdentityGrpc.getListPeopleMethod = getListPeopleMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Empty, app.suture.proto.People>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPeople"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.People.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("ListPeople"))
              .build();
        }
      }
    }
    return getListPeopleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.InviteRequest,
      app.suture.proto.InviteLink> getInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Invite",
      requestType = app.suture.proto.InviteRequest.class,
      responseType = app.suture.proto.InviteLink.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.InviteRequest,
      app.suture.proto.InviteLink> getInviteMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.InviteRequest, app.suture.proto.InviteLink> getInviteMethod;
    if ((getInviteMethod = IdentityGrpc.getInviteMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getInviteMethod = IdentityGrpc.getInviteMethod) == null) {
          IdentityGrpc.getInviteMethod = getInviteMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.InviteRequest, app.suture.proto.InviteLink>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Invite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.InviteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.InviteLink.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("Invite"))
              .build();
        }
      }
    }
    return getInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Token,
      app.suture.proto.InviteView> getGetInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetInvite",
      requestType = app.suture.proto.Token.class,
      responseType = app.suture.proto.InviteView.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Token,
      app.suture.proto.InviteView> getGetInviteMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Token, app.suture.proto.InviteView> getGetInviteMethod;
    if ((getGetInviteMethod = IdentityGrpc.getGetInviteMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getGetInviteMethod = IdentityGrpc.getGetInviteMethod) == null) {
          IdentityGrpc.getGetInviteMethod = getGetInviteMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Token, app.suture.proto.InviteView>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Token.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.InviteView.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("GetInvite"))
              .build();
        }
      }
    }
    return getGetInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.AcceptRequest,
      app.suture.proto.Session> getAcceptInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AcceptInvite",
      requestType = app.suture.proto.AcceptRequest.class,
      responseType = app.suture.proto.Session.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.AcceptRequest,
      app.suture.proto.Session> getAcceptInviteMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.AcceptRequest, app.suture.proto.Session> getAcceptInviteMethod;
    if ((getAcceptInviteMethod = IdentityGrpc.getAcceptInviteMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getAcceptInviteMethod = IdentityGrpc.getAcceptInviteMethod) == null) {
          IdentityGrpc.getAcceptInviteMethod = getAcceptInviteMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.AcceptRequest, app.suture.proto.Session>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AcceptInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.AcceptRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Session.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("AcceptInvite"))
              .build();
        }
      }
    }
    return getAcceptInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getCancelInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelInvite",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getCancelInviteMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Empty> getCancelInviteMethod;
    if ((getCancelInviteMethod = IdentityGrpc.getCancelInviteMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getCancelInviteMethod = IdentityGrpc.getCancelInviteMethod) == null) {
          IdentityGrpc.getCancelInviteMethod = getCancelInviteMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("CancelInvite"))
              .build();
        }
      }
    }
    return getCancelInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.PersonChange,
      app.suture.proto.Empty> getChangePersonMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangePerson",
      requestType = app.suture.proto.PersonChange.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.PersonChange,
      app.suture.proto.Empty> getChangePersonMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.PersonChange, app.suture.proto.Empty> getChangePersonMethod;
    if ((getChangePersonMethod = IdentityGrpc.getChangePersonMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getChangePersonMethod = IdentityGrpc.getChangePersonMethod) == null) {
          IdentityGrpc.getChangePersonMethod = getChangePersonMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.PersonChange, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangePerson"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.PersonChange.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("ChangePerson"))
              .build();
        }
      }
    }
    return getChangePersonMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Organization,
      app.suture.proto.Organization> getSaveOrganizationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveOrganization",
      requestType = app.suture.proto.Organization.class,
      responseType = app.suture.proto.Organization.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Organization,
      app.suture.proto.Organization> getSaveOrganizationMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Organization, app.suture.proto.Organization> getSaveOrganizationMethod;
    if ((getSaveOrganizationMethod = IdentityGrpc.getSaveOrganizationMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getSaveOrganizationMethod = IdentityGrpc.getSaveOrganizationMethod) == null) {
          IdentityGrpc.getSaveOrganizationMethod = getSaveOrganizationMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Organization, app.suture.proto.Organization>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveOrganization"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Organization.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Organization.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("SaveOrganization"))
              .build();
        }
      }
    }
    return getSaveOrganizationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Activity> getListActivityMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListActivity",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Activity.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Activity> getListActivityMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Activity> getListActivityMethod;
    if ((getListActivityMethod = IdentityGrpc.getListActivityMethod) == null) {
      synchronized (IdentityGrpc.class) {
        if ((getListActivityMethod = IdentityGrpc.getListActivityMethod) == null) {
          IdentityGrpc.getListActivityMethod = getListActivityMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Activity>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListActivity"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Activity.getDefaultInstance()))
              .setSchemaDescriptor(new IdentityMethodDescriptorSupplier("ListActivity"))
              .build();
        }
      }
    }
    return getListActivityMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static IdentityStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<IdentityStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<IdentityStub>() {
        @java.lang.Override
        public IdentityStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new IdentityStub(channel, callOptions);
        }
      };
    return IdentityStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static IdentityBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<IdentityBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<IdentityBlockingV2Stub>() {
        @java.lang.Override
        public IdentityBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new IdentityBlockingV2Stub(channel, callOptions);
        }
      };
    return IdentityBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static IdentityBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<IdentityBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<IdentityBlockingStub>() {
        @java.lang.Override
        public IdentityBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new IdentityBlockingStub(channel, callOptions);
        }
      };
    return IdentityBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static IdentityFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<IdentityFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<IdentityFutureStub>() {
        @java.lang.Override
        public IdentityFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new IdentityFutureStub(channel, callOptions);
        }
      };
    return IdentityFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void getState(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.AppState> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetStateMethod(), responseObserver);
    }

    /**
     */
    default void setUp(app.suture.proto.SetUpRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Session> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetUpMethod(), responseObserver);
    }

    /**
     */
    default void signIn(app.suture.proto.SignInRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Session> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSignInMethod(), responseObserver);
    }

    /**
     */
    default void whoIs(app.suture.proto.Token request,
        io.grpc.stub.StreamObserver<app.suture.proto.Me> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getWhoIsMethod(), responseObserver);
    }

    /**
     */
    default void signOut(app.suture.proto.Token request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSignOutMethod(), responseObserver);
    }

    /**
     */
    default void changePassword(app.suture.proto.PasswordChange request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangePasswordMethod(), responseObserver);
    }

    /**
     */
    default void listPeople(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.People> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPeopleMethod(), responseObserver);
    }

    /**
     */
    default void invite(app.suture.proto.InviteRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.InviteLink> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInviteMethod(), responseObserver);
    }

    /**
     */
    default void getInvite(app.suture.proto.Token request,
        io.grpc.stub.StreamObserver<app.suture.proto.InviteView> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetInviteMethod(), responseObserver);
    }

    /**
     */
    default void acceptInvite(app.suture.proto.AcceptRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Session> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAcceptInviteMethod(), responseObserver);
    }

    /**
     */
    default void cancelInvite(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelInviteMethod(), responseObserver);
    }

    /**
     */
    default void changePerson(app.suture.proto.PersonChange request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangePersonMethod(), responseObserver);
    }

    /**
     */
    default void saveOrganization(app.suture.proto.Organization request,
        io.grpc.stub.StreamObserver<app.suture.proto.Organization> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveOrganizationMethod(), responseObserver);
    }

    /**
     */
    default void listActivity(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Activity> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListActivityMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service Identity.
   */
  public static abstract class IdentityImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return IdentityGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service Identity.
   */
  public static final class IdentityStub
      extends io.grpc.stub.AbstractAsyncStub<IdentityStub> {
    private IdentityStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected IdentityStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new IdentityStub(channel, callOptions);
    }

    /**
     */
    public void getState(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.AppState> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetStateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void setUp(app.suture.proto.SetUpRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Session> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetUpMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void signIn(app.suture.proto.SignInRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Session> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSignInMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void whoIs(app.suture.proto.Token request,
        io.grpc.stub.StreamObserver<app.suture.proto.Me> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getWhoIsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void signOut(app.suture.proto.Token request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSignOutMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void changePassword(app.suture.proto.PasswordChange request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangePasswordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listPeople(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.People> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPeopleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void invite(app.suture.proto.InviteRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.InviteLink> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getInvite(app.suture.proto.Token request,
        io.grpc.stub.StreamObserver<app.suture.proto.InviteView> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void acceptInvite(app.suture.proto.AcceptRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Session> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAcceptInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void cancelInvite(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void changePerson(app.suture.proto.PersonChange request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangePersonMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void saveOrganization(app.suture.proto.Organization request,
        io.grpc.stub.StreamObserver<app.suture.proto.Organization> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveOrganizationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listActivity(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Activity> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListActivityMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service Identity.
   */
  public static final class IdentityBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<IdentityBlockingV2Stub> {
    private IdentityBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected IdentityBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new IdentityBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public app.suture.proto.AppState getState(app.suture.proto.Empty request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetStateMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Session setUp(app.suture.proto.SetUpRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSetUpMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Session signIn(app.suture.proto.SignInRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSignInMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Me whoIs(app.suture.proto.Token request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getWhoIsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty signOut(app.suture.proto.Token request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSignOutMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty changePassword(app.suture.proto.PasswordChange request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getChangePasswordMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.People listPeople(app.suture.proto.Empty request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListPeopleMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.InviteLink invite(app.suture.proto.InviteRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getInviteMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.InviteView getInvite(app.suture.proto.Token request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetInviteMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Session acceptInvite(app.suture.proto.AcceptRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getAcceptInviteMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty cancelInvite(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCancelInviteMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty changePerson(app.suture.proto.PersonChange request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getChangePersonMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Organization saveOrganization(app.suture.proto.Organization request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSaveOrganizationMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Activity listActivity(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListActivityMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service Identity.
   */
  public static final class IdentityBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<IdentityBlockingStub> {
    private IdentityBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected IdentityBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new IdentityBlockingStub(channel, callOptions);
    }

    /**
     */
    public app.suture.proto.AppState getState(app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetStateMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Session setUp(app.suture.proto.SetUpRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetUpMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Session signIn(app.suture.proto.SignInRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSignInMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Me whoIs(app.suture.proto.Token request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getWhoIsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty signOut(app.suture.proto.Token request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSignOutMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty changePassword(app.suture.proto.PasswordChange request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangePasswordMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.People listPeople(app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPeopleMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.InviteLink invite(app.suture.proto.InviteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInviteMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.InviteView getInvite(app.suture.proto.Token request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetInviteMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Session acceptInvite(app.suture.proto.AcceptRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAcceptInviteMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty cancelInvite(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelInviteMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty changePerson(app.suture.proto.PersonChange request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangePersonMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Organization saveOrganization(app.suture.proto.Organization request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveOrganizationMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Activity listActivity(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListActivityMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service Identity.
   */
  public static final class IdentityFutureStub
      extends io.grpc.stub.AbstractFutureStub<IdentityFutureStub> {
    private IdentityFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected IdentityFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new IdentityFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.AppState> getState(
        app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetStateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Session> setUp(
        app.suture.proto.SetUpRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetUpMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Session> signIn(
        app.suture.proto.SignInRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSignInMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Me> whoIs(
        app.suture.proto.Token request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getWhoIsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> signOut(
        app.suture.proto.Token request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSignOutMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> changePassword(
        app.suture.proto.PasswordChange request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangePasswordMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.People> listPeople(
        app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPeopleMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.InviteLink> invite(
        app.suture.proto.InviteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInviteMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.InviteView> getInvite(
        app.suture.proto.Token request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetInviteMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Session> acceptInvite(
        app.suture.proto.AcceptRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAcceptInviteMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> cancelInvite(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelInviteMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> changePerson(
        app.suture.proto.PersonChange request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangePersonMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Organization> saveOrganization(
        app.suture.proto.Organization request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveOrganizationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Activity> listActivity(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListActivityMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_STATE = 0;
  private static final int METHODID_SET_UP = 1;
  private static final int METHODID_SIGN_IN = 2;
  private static final int METHODID_WHO_IS = 3;
  private static final int METHODID_SIGN_OUT = 4;
  private static final int METHODID_CHANGE_PASSWORD = 5;
  private static final int METHODID_LIST_PEOPLE = 6;
  private static final int METHODID_INVITE = 7;
  private static final int METHODID_GET_INVITE = 8;
  private static final int METHODID_ACCEPT_INVITE = 9;
  private static final int METHODID_CANCEL_INVITE = 10;
  private static final int METHODID_CHANGE_PERSON = 11;
  private static final int METHODID_SAVE_ORGANIZATION = 12;
  private static final int METHODID_LIST_ACTIVITY = 13;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_STATE:
          serviceImpl.getState((app.suture.proto.Empty) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.AppState>) responseObserver);
          break;
        case METHODID_SET_UP:
          serviceImpl.setUp((app.suture.proto.SetUpRequest) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Session>) responseObserver);
          break;
        case METHODID_SIGN_IN:
          serviceImpl.signIn((app.suture.proto.SignInRequest) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Session>) responseObserver);
          break;
        case METHODID_WHO_IS:
          serviceImpl.whoIs((app.suture.proto.Token) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Me>) responseObserver);
          break;
        case METHODID_SIGN_OUT:
          serviceImpl.signOut((app.suture.proto.Token) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_CHANGE_PASSWORD:
          serviceImpl.changePassword((app.suture.proto.PasswordChange) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_LIST_PEOPLE:
          serviceImpl.listPeople((app.suture.proto.Empty) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.People>) responseObserver);
          break;
        case METHODID_INVITE:
          serviceImpl.invite((app.suture.proto.InviteRequest) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.InviteLink>) responseObserver);
          break;
        case METHODID_GET_INVITE:
          serviceImpl.getInvite((app.suture.proto.Token) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.InviteView>) responseObserver);
          break;
        case METHODID_ACCEPT_INVITE:
          serviceImpl.acceptInvite((app.suture.proto.AcceptRequest) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Session>) responseObserver);
          break;
        case METHODID_CANCEL_INVITE:
          serviceImpl.cancelInvite((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_CHANGE_PERSON:
          serviceImpl.changePerson((app.suture.proto.PersonChange) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_SAVE_ORGANIZATION:
          serviceImpl.saveOrganization((app.suture.proto.Organization) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Organization>) responseObserver);
          break;
        case METHODID_LIST_ACTIVITY:
          serviceImpl.listActivity((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Activity>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getGetStateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Empty,
              app.suture.proto.AppState>(
                service, METHODID_GET_STATE)))
        .addMethod(
          getSetUpMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.SetUpRequest,
              app.suture.proto.Session>(
                service, METHODID_SET_UP)))
        .addMethod(
          getSignInMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.SignInRequest,
              app.suture.proto.Session>(
                service, METHODID_SIGN_IN)))
        .addMethod(
          getWhoIsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Token,
              app.suture.proto.Me>(
                service, METHODID_WHO_IS)))
        .addMethod(
          getSignOutMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Token,
              app.suture.proto.Empty>(
                service, METHODID_SIGN_OUT)))
        .addMethod(
          getChangePasswordMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.PasswordChange,
              app.suture.proto.Empty>(
                service, METHODID_CHANGE_PASSWORD)))
        .addMethod(
          getListPeopleMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Empty,
              app.suture.proto.People>(
                service, METHODID_LIST_PEOPLE)))
        .addMethod(
          getInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.InviteRequest,
              app.suture.proto.InviteLink>(
                service, METHODID_INVITE)))
        .addMethod(
          getGetInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Token,
              app.suture.proto.InviteView>(
                service, METHODID_GET_INVITE)))
        .addMethod(
          getAcceptInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.AcceptRequest,
              app.suture.proto.Session>(
                service, METHODID_ACCEPT_INVITE)))
        .addMethod(
          getCancelInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Empty>(
                service, METHODID_CANCEL_INVITE)))
        .addMethod(
          getChangePersonMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.PersonChange,
              app.suture.proto.Empty>(
                service, METHODID_CHANGE_PERSON)))
        .addMethod(
          getSaveOrganizationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Organization,
              app.suture.proto.Organization>(
                service, METHODID_SAVE_ORGANIZATION)))
        .addMethod(
          getListActivityMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Activity>(
                service, METHODID_LIST_ACTIVITY)))
        .build();
  }

  private static abstract class IdentityBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    IdentityBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return app.suture.proto.IdentityOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("Identity");
    }
  }

  private static final class IdentityFileDescriptorSupplier
      extends IdentityBaseDescriptorSupplier {
    IdentityFileDescriptorSupplier() {}
  }

  private static final class IdentityMethodDescriptorSupplier
      extends IdentityBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    IdentityMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (IdentityGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new IdentityFileDescriptorSupplier())
              .addMethod(getGetStateMethod())
              .addMethod(getSetUpMethod())
              .addMethod(getSignInMethod())
              .addMethod(getWhoIsMethod())
              .addMethod(getSignOutMethod())
              .addMethod(getChangePasswordMethod())
              .addMethod(getListPeopleMethod())
              .addMethod(getInviteMethod())
              .addMethod(getGetInviteMethod())
              .addMethod(getAcceptInviteMethod())
              .addMethod(getCancelInviteMethod())
              .addMethod(getChangePersonMethod())
              .addMethod(getSaveOrganizationMethod())
              .addMethod(getListActivityMethod())
              .build();
        }
      }
    }
    return result;
  }
}
