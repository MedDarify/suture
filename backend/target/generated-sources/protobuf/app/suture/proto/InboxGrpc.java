package app.suture.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class InboxGrpc {

  private InboxGrpc() {}

  public static final java.lang.String SERVICE_NAME = "suture.Inbox";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Event,
      app.suture.proto.Empty> getTakeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Take",
      requestType = app.suture.proto.Event.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Event,
      app.suture.proto.Empty> getTakeMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Event, app.suture.proto.Empty> getTakeMethod;
    if ((getTakeMethod = InboxGrpc.getTakeMethod) == null) {
      synchronized (InboxGrpc.class) {
        if ((getTakeMethod = InboxGrpc.getTakeMethod) == null) {
          InboxGrpc.getTakeMethod = getTakeMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Event, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Take"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Event.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new InboxMethodDescriptorSupplier("Take"))
              .build();
        }
      }
    }
    return getTakeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InboxStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InboxStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InboxStub>() {
        @java.lang.Override
        public InboxStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InboxStub(channel, callOptions);
        }
      };
    return InboxStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static InboxBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InboxBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InboxBlockingV2Stub>() {
        @java.lang.Override
        public InboxBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InboxBlockingV2Stub(channel, callOptions);
        }
      };
    return InboxBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InboxBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InboxBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InboxBlockingStub>() {
        @java.lang.Override
        public InboxBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InboxBlockingStub(channel, callOptions);
        }
      };
    return InboxBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InboxFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InboxFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InboxFutureStub>() {
        @java.lang.Override
        public InboxFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InboxFutureStub(channel, callOptions);
        }
      };
    return InboxFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void take(app.suture.proto.Event request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTakeMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service Inbox.
   */
  public static abstract class InboxImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return InboxGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service Inbox.
   */
  public static final class InboxStub
      extends io.grpc.stub.AbstractAsyncStub<InboxStub> {
    private InboxStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InboxStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InboxStub(channel, callOptions);
    }

    /**
     */
    public void take(app.suture.proto.Event request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTakeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service Inbox.
   */
  public static final class InboxBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<InboxBlockingV2Stub> {
    private InboxBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InboxBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InboxBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public app.suture.proto.Empty take(app.suture.proto.Event request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getTakeMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service Inbox.
   */
  public static final class InboxBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<InboxBlockingStub> {
    private InboxBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InboxBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InboxBlockingStub(channel, callOptions);
    }

    /**
     */
    public app.suture.proto.Empty take(app.suture.proto.Event request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTakeMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service Inbox.
   */
  public static final class InboxFutureStub
      extends io.grpc.stub.AbstractFutureStub<InboxFutureStub> {
    private InboxFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InboxFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InboxFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> take(
        app.suture.proto.Event request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTakeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_TAKE = 0;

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
        case METHODID_TAKE:
          serviceImpl.take((app.suture.proto.Event) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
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
          getTakeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Event,
              app.suture.proto.Empty>(
                service, METHODID_TAKE)))
        .build();
  }

  private static abstract class InboxBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InboxBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return app.suture.proto.Common.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("Inbox");
    }
  }

  private static final class InboxFileDescriptorSupplier
      extends InboxBaseDescriptorSupplier {
    InboxFileDescriptorSupplier() {}
  }

  private static final class InboxMethodDescriptorSupplier
      extends InboxBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    InboxMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (InboxGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InboxFileDescriptorSupplier())
              .addMethod(getTakeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
