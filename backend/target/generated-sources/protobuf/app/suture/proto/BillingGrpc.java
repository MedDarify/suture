package app.suture.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Claims, denials, appeals and money. Every amount is in whole cents.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class BillingGrpc {

  private BillingGrpc() {}

  public static final java.lang.String SERVICE_NAME = "suture.Billing";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.MoneyMonth> getGetMonthMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMonth",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.MoneyMonth.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.MoneyMonth> getGetMonthMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.MoneyMonth> getGetMonthMethod;
    if ((getGetMonthMethod = BillingGrpc.getGetMonthMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getGetMonthMethod = BillingGrpc.getGetMonthMethod) == null) {
          BillingGrpc.getGetMonthMethod = getGetMonthMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.MoneyMonth>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMonth"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.MoneyMonth.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("GetMonth"))
              .build();
        }
      }
    }
    return getGetMonthMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Revenue> getGetRevenueMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRevenue",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Revenue.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Revenue> getGetRevenueMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Revenue> getGetRevenueMethod;
    if ((getGetRevenueMethod = BillingGrpc.getGetRevenueMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getGetRevenueMethod = BillingGrpc.getGetRevenueMethod) == null) {
          BillingGrpc.getGetRevenueMethod = getGetRevenueMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Revenue>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRevenue"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Revenue.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("GetRevenue"))
              .build();
        }
      }
    }
    return getGetRevenueMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Claims> getListClaimsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListClaims",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Claims.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Claims> getListClaimsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Claims> getListClaimsMethod;
    if ((getListClaimsMethod = BillingGrpc.getListClaimsMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getListClaimsMethod = BillingGrpc.getListClaimsMethod) == null) {
          BillingGrpc.getListClaimsMethod = getListClaimsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Claims>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListClaims"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Claims.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("ListClaims"))
              .build();
        }
      }
    }
    return getListClaimsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.ClaimFile> getGetClaimMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetClaim",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.ClaimFile.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.ClaimFile> getGetClaimMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.ClaimFile> getGetClaimMethod;
    if ((getGetClaimMethod = BillingGrpc.getGetClaimMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getGetClaimMethod = BillingGrpc.getGetClaimMethod) == null) {
          BillingGrpc.getGetClaimMethod = getGetClaimMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.ClaimFile>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetClaim"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.ClaimFile.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("GetClaim"))
              .build();
        }
      }
    }
    return getGetClaimMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Ids,
      app.suture.proto.Moved> getSendClaimsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendClaims",
      requestType = app.suture.proto.Ids.class,
      responseType = app.suture.proto.Moved.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Ids,
      app.suture.proto.Moved> getSendClaimsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Ids, app.suture.proto.Moved> getSendClaimsMethod;
    if ((getSendClaimsMethod = BillingGrpc.getSendClaimsMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getSendClaimsMethod = BillingGrpc.getSendClaimsMethod) == null) {
          BillingGrpc.getSendClaimsMethod = getSendClaimsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Ids, app.suture.proto.Moved>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendClaims"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Ids.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Moved.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("SendClaims"))
              .build();
        }
      }
    }
    return getSendClaimsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.ClaimFix,
      app.suture.proto.Claim> getFixClaimMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "FixClaim",
      requestType = app.suture.proto.ClaimFix.class,
      responseType = app.suture.proto.Claim.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.ClaimFix,
      app.suture.proto.Claim> getFixClaimMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.ClaimFix, app.suture.proto.Claim> getFixClaimMethod;
    if ((getFixClaimMethod = BillingGrpc.getFixClaimMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getFixClaimMethod = BillingGrpc.getFixClaimMethod) == null) {
          BillingGrpc.getFixClaimMethod = getFixClaimMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.ClaimFix, app.suture.proto.Claim>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FixClaim"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.ClaimFix.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Claim.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("FixClaim"))
              .build();
        }
      }
    }
    return getFixClaimMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Reason,
      app.suture.proto.Claim> getWriteOffMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "WriteOff",
      requestType = app.suture.proto.Reason.class,
      responseType = app.suture.proto.Claim.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Reason,
      app.suture.proto.Claim> getWriteOffMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Reason, app.suture.proto.Claim> getWriteOffMethod;
    if ((getWriteOffMethod = BillingGrpc.getWriteOffMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getWriteOffMethod = BillingGrpc.getWriteOffMethod) == null) {
          BillingGrpc.getWriteOffMethod = getWriteOffMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Reason, app.suture.proto.Claim>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "WriteOff"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Reason.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Claim.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("WriteOff"))
              .build();
        }
      }
    }
    return getWriteOffMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Appeals> getGetAppealsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAppeals",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Appeals.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Appeals> getGetAppealsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Appeals> getGetAppealsMethod;
    if ((getGetAppealsMethod = BillingGrpc.getGetAppealsMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getGetAppealsMethod = BillingGrpc.getGetAppealsMethod) == null) {
          BillingGrpc.getGetAppealsMethod = getGetAppealsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Appeals>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAppeals"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Appeals.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("GetAppeals"))
              .build();
        }
      }
    }
    return getGetAppealsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Ids,
      app.suture.proto.Batch> getApproveAppealsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ApproveAppeals",
      requestType = app.suture.proto.Ids.class,
      responseType = app.suture.proto.Batch.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Ids,
      app.suture.proto.Batch> getApproveAppealsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Ids, app.suture.proto.Batch> getApproveAppealsMethod;
    if ((getApproveAppealsMethod = BillingGrpc.getApproveAppealsMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getApproveAppealsMethod = BillingGrpc.getApproveAppealsMethod) == null) {
          BillingGrpc.getApproveAppealsMethod = getApproveAppealsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Ids, app.suture.proto.Batch>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ApproveAppeals"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Ids.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Batch.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("ApproveAppeals"))
              .build();
        }
      }
    }
    return getApproveAppealsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Batch> getUndoBatchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UndoBatch",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Batch.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Batch> getUndoBatchMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Batch> getUndoBatchMethod;
    if ((getUndoBatchMethod = BillingGrpc.getUndoBatchMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getUndoBatchMethod = BillingGrpc.getUndoBatchMethod) == null) {
          BillingGrpc.getUndoBatchMethod = getUndoBatchMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Batch>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UndoBatch"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Batch.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("UndoBatch"))
              .build();
        }
      }
    }
    return getUndoBatchMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.Batches> getListBatchesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListBatches",
      requestType = app.suture.proto.Empty.class,
      responseType = app.suture.proto.Batches.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.Batches> getListBatchesMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Empty, app.suture.proto.Batches> getListBatchesMethod;
    if ((getListBatchesMethod = BillingGrpc.getListBatchesMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getListBatchesMethod = BillingGrpc.getListBatchesMethod) == null) {
          BillingGrpc.getListBatchesMethod = getListBatchesMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Empty, app.suture.proto.Batches>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListBatches"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Batches.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("ListBatches"))
              .build();
        }
      }
    }
    return getListBatchesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Deposits> getListDepositsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListDeposits",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Deposits.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Deposits> getListDepositsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Deposits> getListDepositsMethod;
    if ((getListDepositsMethod = BillingGrpc.getListDepositsMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getListDepositsMethod = BillingGrpc.getListDepositsMethod) == null) {
          BillingGrpc.getListDepositsMethod = getListDepositsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Deposits>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListDeposits"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Deposits.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("ListDeposits"))
              .build();
        }
      }
    }
    return getListDepositsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.DepositFile> getGetDepositMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDeposit",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.DepositFile.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.DepositFile> getGetDepositMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.DepositFile> getGetDepositMethod;
    if ((getGetDepositMethod = BillingGrpc.getGetDepositMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getGetDepositMethod = BillingGrpc.getGetDepositMethod) == null) {
          BillingGrpc.getGetDepositMethod = getGetDepositMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.DepositFile>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDeposit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.DepositFile.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("GetDeposit"))
              .build();
        }
      }
    }
    return getGetDepositMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Reason,
      app.suture.proto.Deposit> getSettleDepositMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SettleDeposit",
      requestType = app.suture.proto.Reason.class,
      responseType = app.suture.proto.Deposit.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Reason,
      app.suture.proto.Deposit> getSettleDepositMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Reason, app.suture.proto.Deposit> getSettleDepositMethod;
    if ((getSettleDepositMethod = BillingGrpc.getSettleDepositMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getSettleDepositMethod = BillingGrpc.getSettleDepositMethod) == null) {
          BillingGrpc.getSettleDepositMethod = getSettleDepositMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Reason, app.suture.proto.Deposit>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SettleDeposit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Reason.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Deposit.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("SettleDeposit"))
              .build();
        }
      }
    }
    return getSettleDepositMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Invoices> getListInvoicesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListInvoices",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Invoices.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Invoices> getListInvoicesMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Invoices> getListInvoicesMethod;
    if ((getListInvoicesMethod = BillingGrpc.getListInvoicesMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getListInvoicesMethod = BillingGrpc.getListInvoicesMethod) == null) {
          BillingGrpc.getListInvoicesMethod = getListInvoicesMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Invoices>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListInvoices"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Invoices.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("ListInvoices"))
              .build();
        }
      }
    }
    return getListInvoicesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.PaymentRequest,
      app.suture.proto.Invoice> getTakePaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TakePayment",
      requestType = app.suture.proto.PaymentRequest.class,
      responseType = app.suture.proto.Invoice.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.PaymentRequest,
      app.suture.proto.Invoice> getTakePaymentMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.PaymentRequest, app.suture.proto.Invoice> getTakePaymentMethod;
    if ((getTakePaymentMethod = BillingGrpc.getTakePaymentMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getTakePaymentMethod = BillingGrpc.getTakePaymentMethod) == null) {
          BillingGrpc.getTakePaymentMethod = getTakePaymentMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.PaymentRequest, app.suture.proto.Invoice>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TakePayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.PaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Invoice.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("TakePayment"))
              .build();
        }
      }
    }
    return getTakePaymentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.PaymentRequest,
      app.suture.proto.Invoice> getRefundMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Refund",
      requestType = app.suture.proto.PaymentRequest.class,
      responseType = app.suture.proto.Invoice.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.PaymentRequest,
      app.suture.proto.Invoice> getRefundMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.PaymentRequest, app.suture.proto.Invoice> getRefundMethod;
    if ((getRefundMethod = BillingGrpc.getRefundMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getRefundMethod = BillingGrpc.getRefundMethod) == null) {
          BillingGrpc.getRefundMethod = getRefundMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.PaymentRequest, app.suture.proto.Invoice>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Refund"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.PaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Invoice.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("Refund"))
              .build();
        }
      }
    }
    return getRefundMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.PatientMoney> getGetPatientMoneyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPatientMoney",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.PatientMoney.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.PatientMoney> getGetPatientMoneyMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.PatientMoney> getGetPatientMoneyMethod;
    if ((getGetPatientMoneyMethod = BillingGrpc.getGetPatientMoneyMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getGetPatientMoneyMethod = BillingGrpc.getGetPatientMoneyMethod) == null) {
          BillingGrpc.getGetPatientMoneyMethod = getGetPatientMoneyMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.PatientMoney>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPatientMoney"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.PatientMoney.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("GetPatientMoney"))
              .build();
        }
      }
    }
    return getGetPatientMoneyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Comparison> getCompareMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Compare",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Comparison.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Comparison> getCompareMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Comparison> getCompareMethod;
    if ((getCompareMethod = BillingGrpc.getCompareMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getCompareMethod = BillingGrpc.getCompareMethod) == null) {
          BillingGrpc.getCompareMethod = getCompareMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Comparison>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Compare"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Comparison.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("Compare"))
              .build();
        }
      }
    }
    return getCompareMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Hits> getSearchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Search",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Hits.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Hits> getSearchMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Hits> getSearchMethod;
    if ((getSearchMethod = BillingGrpc.getSearchMethod) == null) {
      synchronized (BillingGrpc.class) {
        if ((getSearchMethod = BillingGrpc.getSearchMethod) == null) {
          BillingGrpc.getSearchMethod = getSearchMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Hits>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Search"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Hits.getDefaultInstance()))
              .setSchemaDescriptor(new BillingMethodDescriptorSupplier("Search"))
              .build();
        }
      }
    }
    return getSearchMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BillingStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingStub>() {
        @java.lang.Override
        public BillingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingStub(channel, callOptions);
        }
      };
    return BillingStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static BillingBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingBlockingV2Stub>() {
        @java.lang.Override
        public BillingBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingBlockingV2Stub(channel, callOptions);
        }
      };
    return BillingBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BillingBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingBlockingStub>() {
        @java.lang.Override
        public BillingBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingBlockingStub(channel, callOptions);
        }
      };
    return BillingBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BillingFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingFutureStub>() {
        @java.lang.Override
        public BillingFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingFutureStub(channel, callOptions);
        }
      };
    return BillingFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Claims, denials, appeals and money. Every amount is in whole cents.
   * </pre>
   */
  public interface AsyncService {

    /**
     */
    default void getMonth(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.MoneyMonth> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMonthMethod(), responseObserver);
    }

    /**
     */
    default void getRevenue(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Revenue> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRevenueMethod(), responseObserver);
    }

    /**
     */
    default void listClaims(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Claims> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListClaimsMethod(), responseObserver);
    }

    /**
     */
    default void getClaim(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.ClaimFile> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetClaimMethod(), responseObserver);
    }

    /**
     */
    default void sendClaims(app.suture.proto.Ids request,
        io.grpc.stub.StreamObserver<app.suture.proto.Moved> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendClaimsMethod(), responseObserver);
    }

    /**
     */
    default void fixClaim(app.suture.proto.ClaimFix request,
        io.grpc.stub.StreamObserver<app.suture.proto.Claim> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFixClaimMethod(), responseObserver);
    }

    /**
     */
    default void writeOff(app.suture.proto.Reason request,
        io.grpc.stub.StreamObserver<app.suture.proto.Claim> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getWriteOffMethod(), responseObserver);
    }

    /**
     */
    default void getAppeals(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Appeals> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAppealsMethod(), responseObserver);
    }

    /**
     */
    default void approveAppeals(app.suture.proto.Ids request,
        io.grpc.stub.StreamObserver<app.suture.proto.Batch> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getApproveAppealsMethod(), responseObserver);
    }

    /**
     */
    default void undoBatch(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Batch> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUndoBatchMethod(), responseObserver);
    }

    /**
     */
    default void listBatches(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.Batches> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListBatchesMethod(), responseObserver);
    }

    /**
     */
    default void listDeposits(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Deposits> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListDepositsMethod(), responseObserver);
    }

    /**
     */
    default void getDeposit(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.DepositFile> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDepositMethod(), responseObserver);
    }

    /**
     */
    default void settleDeposit(app.suture.proto.Reason request,
        io.grpc.stub.StreamObserver<app.suture.proto.Deposit> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSettleDepositMethod(), responseObserver);
    }

    /**
     */
    default void listInvoices(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Invoices> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListInvoicesMethod(), responseObserver);
    }

    /**
     */
    default void takePayment(app.suture.proto.PaymentRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Invoice> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTakePaymentMethod(), responseObserver);
    }

    /**
     */
    default void refund(app.suture.proto.PaymentRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Invoice> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRefundMethod(), responseObserver);
    }

    /**
     */
    default void getPatientMoney(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.PatientMoney> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPatientMoneyMethod(), responseObserver);
    }

    /**
     */
    default void compare(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Comparison> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCompareMethod(), responseObserver);
    }

    /**
     */
    default void search(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Hits> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service Billing.
   * <pre>
   * Claims, denials, appeals and money. Every amount is in whole cents.
   * </pre>
   */
  public static abstract class BillingImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return BillingGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service Billing.
   * <pre>
   * Claims, denials, appeals and money. Every amount is in whole cents.
   * </pre>
   */
  public static final class BillingStub
      extends io.grpc.stub.AbstractAsyncStub<BillingStub> {
    private BillingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingStub(channel, callOptions);
    }

    /**
     */
    public void getMonth(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.MoneyMonth> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMonthMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getRevenue(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Revenue> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRevenueMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listClaims(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Claims> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListClaimsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getClaim(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.ClaimFile> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetClaimMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void sendClaims(app.suture.proto.Ids request,
        io.grpc.stub.StreamObserver<app.suture.proto.Moved> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendClaimsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void fixClaim(app.suture.proto.ClaimFix request,
        io.grpc.stub.StreamObserver<app.suture.proto.Claim> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFixClaimMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void writeOff(app.suture.proto.Reason request,
        io.grpc.stub.StreamObserver<app.suture.proto.Claim> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getWriteOffMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAppeals(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Appeals> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAppealsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void approveAppeals(app.suture.proto.Ids request,
        io.grpc.stub.StreamObserver<app.suture.proto.Batch> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getApproveAppealsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void undoBatch(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Batch> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUndoBatchMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listBatches(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.Batches> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListBatchesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listDeposits(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Deposits> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListDepositsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getDeposit(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.DepositFile> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDepositMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void settleDeposit(app.suture.proto.Reason request,
        io.grpc.stub.StreamObserver<app.suture.proto.Deposit> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSettleDepositMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listInvoices(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Invoices> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListInvoicesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void takePayment(app.suture.proto.PaymentRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Invoice> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTakePaymentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void refund(app.suture.proto.PaymentRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Invoice> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRefundMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getPatientMoney(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.PatientMoney> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPatientMoneyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void compare(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Comparison> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCompareMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void search(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Hits> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service Billing.
   * <pre>
   * Claims, denials, appeals and money. Every amount is in whole cents.
   * </pre>
   */
  public static final class BillingBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<BillingBlockingV2Stub> {
    private BillingBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public app.suture.proto.MoneyMonth getMonth(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetMonthMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Revenue getRevenue(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetRevenueMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Claims listClaims(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListClaimsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.ClaimFile getClaim(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetClaimMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Moved sendClaims(app.suture.proto.Ids request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSendClaimsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Claim fixClaim(app.suture.proto.ClaimFix request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getFixClaimMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Claim writeOff(app.suture.proto.Reason request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getWriteOffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Appeals getAppeals(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetAppealsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Batch approveAppeals(app.suture.proto.Ids request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getApproveAppealsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Batch undoBatch(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUndoBatchMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Batches listBatches(app.suture.proto.Empty request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListBatchesMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Deposits listDeposits(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListDepositsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.DepositFile getDeposit(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetDepositMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Deposit settleDeposit(app.suture.proto.Reason request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSettleDepositMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Invoices listInvoices(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListInvoicesMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Invoice takePayment(app.suture.proto.PaymentRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getTakePaymentMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Invoice refund(app.suture.proto.PaymentRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getRefundMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.PatientMoney getPatientMoney(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetPatientMoneyMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Comparison compare(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCompareMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Hits search(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSearchMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service Billing.
   * <pre>
   * Claims, denials, appeals and money. Every amount is in whole cents.
   * </pre>
   */
  public static final class BillingBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<BillingBlockingStub> {
    private BillingBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingBlockingStub(channel, callOptions);
    }

    /**
     */
    public app.suture.proto.MoneyMonth getMonth(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMonthMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Revenue getRevenue(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRevenueMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Claims listClaims(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListClaimsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.ClaimFile getClaim(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetClaimMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Moved sendClaims(app.suture.proto.Ids request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendClaimsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Claim fixClaim(app.suture.proto.ClaimFix request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFixClaimMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Claim writeOff(app.suture.proto.Reason request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getWriteOffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Appeals getAppeals(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAppealsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Batch approveAppeals(app.suture.proto.Ids request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getApproveAppealsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Batch undoBatch(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUndoBatchMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Batches listBatches(app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListBatchesMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Deposits listDeposits(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListDepositsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.DepositFile getDeposit(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDepositMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Deposit settleDeposit(app.suture.proto.Reason request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSettleDepositMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Invoices listInvoices(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListInvoicesMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Invoice takePayment(app.suture.proto.PaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTakePaymentMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Invoice refund(app.suture.proto.PaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRefundMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.PatientMoney getPatientMoney(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPatientMoneyMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Comparison compare(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCompareMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Hits search(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service Billing.
   * <pre>
   * Claims, denials, appeals and money. Every amount is in whole cents.
   * </pre>
   */
  public static final class BillingFutureStub
      extends io.grpc.stub.AbstractFutureStub<BillingFutureStub> {
    private BillingFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.MoneyMonth> getMonth(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMonthMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Revenue> getRevenue(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRevenueMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Claims> listClaims(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListClaimsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.ClaimFile> getClaim(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetClaimMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Moved> sendClaims(
        app.suture.proto.Ids request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendClaimsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Claim> fixClaim(
        app.suture.proto.ClaimFix request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFixClaimMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Claim> writeOff(
        app.suture.proto.Reason request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getWriteOffMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Appeals> getAppeals(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAppealsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Batch> approveAppeals(
        app.suture.proto.Ids request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getApproveAppealsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Batch> undoBatch(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUndoBatchMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Batches> listBatches(
        app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListBatchesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Deposits> listDeposits(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListDepositsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.DepositFile> getDeposit(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDepositMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Deposit> settleDeposit(
        app.suture.proto.Reason request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSettleDepositMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Invoices> listInvoices(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListInvoicesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Invoice> takePayment(
        app.suture.proto.PaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTakePaymentMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Invoice> refund(
        app.suture.proto.PaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRefundMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.PatientMoney> getPatientMoney(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPatientMoneyMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Comparison> compare(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCompareMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Hits> search(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_MONTH = 0;
  private static final int METHODID_GET_REVENUE = 1;
  private static final int METHODID_LIST_CLAIMS = 2;
  private static final int METHODID_GET_CLAIM = 3;
  private static final int METHODID_SEND_CLAIMS = 4;
  private static final int METHODID_FIX_CLAIM = 5;
  private static final int METHODID_WRITE_OFF = 6;
  private static final int METHODID_GET_APPEALS = 7;
  private static final int METHODID_APPROVE_APPEALS = 8;
  private static final int METHODID_UNDO_BATCH = 9;
  private static final int METHODID_LIST_BATCHES = 10;
  private static final int METHODID_LIST_DEPOSITS = 11;
  private static final int METHODID_GET_DEPOSIT = 12;
  private static final int METHODID_SETTLE_DEPOSIT = 13;
  private static final int METHODID_LIST_INVOICES = 14;
  private static final int METHODID_TAKE_PAYMENT = 15;
  private static final int METHODID_REFUND = 16;
  private static final int METHODID_GET_PATIENT_MONEY = 17;
  private static final int METHODID_COMPARE = 18;
  private static final int METHODID_SEARCH = 19;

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
        case METHODID_GET_MONTH:
          serviceImpl.getMonth((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.MoneyMonth>) responseObserver);
          break;
        case METHODID_GET_REVENUE:
          serviceImpl.getRevenue((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Revenue>) responseObserver);
          break;
        case METHODID_LIST_CLAIMS:
          serviceImpl.listClaims((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Claims>) responseObserver);
          break;
        case METHODID_GET_CLAIM:
          serviceImpl.getClaim((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.ClaimFile>) responseObserver);
          break;
        case METHODID_SEND_CLAIMS:
          serviceImpl.sendClaims((app.suture.proto.Ids) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Moved>) responseObserver);
          break;
        case METHODID_FIX_CLAIM:
          serviceImpl.fixClaim((app.suture.proto.ClaimFix) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Claim>) responseObserver);
          break;
        case METHODID_WRITE_OFF:
          serviceImpl.writeOff((app.suture.proto.Reason) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Claim>) responseObserver);
          break;
        case METHODID_GET_APPEALS:
          serviceImpl.getAppeals((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Appeals>) responseObserver);
          break;
        case METHODID_APPROVE_APPEALS:
          serviceImpl.approveAppeals((app.suture.proto.Ids) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Batch>) responseObserver);
          break;
        case METHODID_UNDO_BATCH:
          serviceImpl.undoBatch((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Batch>) responseObserver);
          break;
        case METHODID_LIST_BATCHES:
          serviceImpl.listBatches((app.suture.proto.Empty) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Batches>) responseObserver);
          break;
        case METHODID_LIST_DEPOSITS:
          serviceImpl.listDeposits((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Deposits>) responseObserver);
          break;
        case METHODID_GET_DEPOSIT:
          serviceImpl.getDeposit((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.DepositFile>) responseObserver);
          break;
        case METHODID_SETTLE_DEPOSIT:
          serviceImpl.settleDeposit((app.suture.proto.Reason) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Deposit>) responseObserver);
          break;
        case METHODID_LIST_INVOICES:
          serviceImpl.listInvoices((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Invoices>) responseObserver);
          break;
        case METHODID_TAKE_PAYMENT:
          serviceImpl.takePayment((app.suture.proto.PaymentRequest) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Invoice>) responseObserver);
          break;
        case METHODID_REFUND:
          serviceImpl.refund((app.suture.proto.PaymentRequest) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Invoice>) responseObserver);
          break;
        case METHODID_GET_PATIENT_MONEY:
          serviceImpl.getPatientMoney((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.PatientMoney>) responseObserver);
          break;
        case METHODID_COMPARE:
          serviceImpl.compare((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Comparison>) responseObserver);
          break;
        case METHODID_SEARCH:
          serviceImpl.search((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Hits>) responseObserver);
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
          getGetMonthMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.MoneyMonth>(
                service, METHODID_GET_MONTH)))
        .addMethod(
          getGetRevenueMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Revenue>(
                service, METHODID_GET_REVENUE)))
        .addMethod(
          getListClaimsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Claims>(
                service, METHODID_LIST_CLAIMS)))
        .addMethod(
          getGetClaimMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.ClaimFile>(
                service, METHODID_GET_CLAIM)))
        .addMethod(
          getSendClaimsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Ids,
              app.suture.proto.Moved>(
                service, METHODID_SEND_CLAIMS)))
        .addMethod(
          getFixClaimMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.ClaimFix,
              app.suture.proto.Claim>(
                service, METHODID_FIX_CLAIM)))
        .addMethod(
          getWriteOffMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Reason,
              app.suture.proto.Claim>(
                service, METHODID_WRITE_OFF)))
        .addMethod(
          getGetAppealsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Appeals>(
                service, METHODID_GET_APPEALS)))
        .addMethod(
          getApproveAppealsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Ids,
              app.suture.proto.Batch>(
                service, METHODID_APPROVE_APPEALS)))
        .addMethod(
          getUndoBatchMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Batch>(
                service, METHODID_UNDO_BATCH)))
        .addMethod(
          getListBatchesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Empty,
              app.suture.proto.Batches>(
                service, METHODID_LIST_BATCHES)))
        .addMethod(
          getListDepositsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Deposits>(
                service, METHODID_LIST_DEPOSITS)))
        .addMethod(
          getGetDepositMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.DepositFile>(
                service, METHODID_GET_DEPOSIT)))
        .addMethod(
          getSettleDepositMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Reason,
              app.suture.proto.Deposit>(
                service, METHODID_SETTLE_DEPOSIT)))
        .addMethod(
          getListInvoicesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Invoices>(
                service, METHODID_LIST_INVOICES)))
        .addMethod(
          getTakePaymentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.PaymentRequest,
              app.suture.proto.Invoice>(
                service, METHODID_TAKE_PAYMENT)))
        .addMethod(
          getRefundMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.PaymentRequest,
              app.suture.proto.Invoice>(
                service, METHODID_REFUND)))
        .addMethod(
          getGetPatientMoneyMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.PatientMoney>(
                service, METHODID_GET_PATIENT_MONEY)))
        .addMethod(
          getCompareMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Comparison>(
                service, METHODID_COMPARE)))
        .addMethod(
          getSearchMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Hits>(
                service, METHODID_SEARCH)))
        .build();
  }

  private static abstract class BillingBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BillingBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return app.suture.proto.BillingOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("Billing");
    }
  }

  private static final class BillingFileDescriptorSupplier
      extends BillingBaseDescriptorSupplier {
    BillingFileDescriptorSupplier() {}
  }

  private static final class BillingMethodDescriptorSupplier
      extends BillingBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    BillingMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (BillingGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BillingFileDescriptorSupplier())
              .addMethod(getGetMonthMethod())
              .addMethod(getGetRevenueMethod())
              .addMethod(getListClaimsMethod())
              .addMethod(getGetClaimMethod())
              .addMethod(getSendClaimsMethod())
              .addMethod(getFixClaimMethod())
              .addMethod(getWriteOffMethod())
              .addMethod(getGetAppealsMethod())
              .addMethod(getApproveAppealsMethod())
              .addMethod(getUndoBatchMethod())
              .addMethod(getListBatchesMethod())
              .addMethod(getListDepositsMethod())
              .addMethod(getGetDepositMethod())
              .addMethod(getSettleDepositMethod())
              .addMethod(getListInvoicesMethod())
              .addMethod(getTakePaymentMethod())
              .addMethod(getRefundMethod())
              .addMethod(getGetPatientMoneyMethod())
              .addMethod(getCompareMethod())
              .addMethod(getSearchMethod())
              .build();
        }
      }
    }
    return result;
  }
}
