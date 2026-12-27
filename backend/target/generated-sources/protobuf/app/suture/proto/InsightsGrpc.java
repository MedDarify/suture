package app.suture.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Reads across the services, says what it found and how sure it is. A person decides.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class InsightsGrpc {

  private InsightsGrpc() {}

  public static final java.lang.String SERVICE_NAME = "suture.Insights";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Findings> getListFindingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListFindings",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Findings.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Findings> getListFindingsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Findings> getListFindingsMethod;
    if ((getListFindingsMethod = InsightsGrpc.getListFindingsMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getListFindingsMethod = InsightsGrpc.getListFindingsMethod) == null) {
          InsightsGrpc.getListFindingsMethod = getListFindingsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Findings>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListFindings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Findings.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("ListFindings"))
              .build();
        }
      }
    }
    return getListFindingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Finding> getGetFindingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetFinding",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Finding.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Finding> getGetFindingMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Finding> getGetFindingMethod;
    if ((getGetFindingMethod = InsightsGrpc.getGetFindingMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getGetFindingMethod = InsightsGrpc.getGetFindingMethod) == null) {
          InsightsGrpc.getGetFindingMethod = getGetFindingMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Finding>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetFinding"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Finding.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("GetFinding"))
              .build();
        }
      }
    }
    return getGetFindingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.FindingDecision,
      app.suture.proto.Finding> getDecideMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Decide",
      requestType = app.suture.proto.FindingDecision.class,
      responseType = app.suture.proto.Finding.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.FindingDecision,
      app.suture.proto.Finding> getDecideMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.FindingDecision, app.suture.proto.Finding> getDecideMethod;
    if ((getDecideMethod = InsightsGrpc.getDecideMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getDecideMethod = InsightsGrpc.getDecideMethod) == null) {
          InsightsGrpc.getDecideMethod = getDecideMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.FindingDecision, app.suture.proto.Finding>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Decide"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.FindingDecision.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Finding.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("Decide"))
              .build();
        }
      }
    }
    return getDecideMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.Findings> getLookAgainMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "LookAgain",
      requestType = app.suture.proto.Empty.class,
      responseType = app.suture.proto.Findings.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.Findings> getLookAgainMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Empty, app.suture.proto.Findings> getLookAgainMethod;
    if ((getLookAgainMethod = InsightsGrpc.getLookAgainMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getLookAgainMethod = InsightsGrpc.getLookAgainMethod) == null) {
          InsightsGrpc.getLookAgainMethod = getLookAgainMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Empty, app.suture.proto.Findings>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "LookAgain"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Findings.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("LookAgain"))
              .build();
        }
      }
    }
    return getLookAgainMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.Rules> getListRulesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRules",
      requestType = app.suture.proto.Empty.class,
      responseType = app.suture.proto.Rules.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.Rules> getListRulesMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Empty, app.suture.proto.Rules> getListRulesMethod;
    if ((getListRulesMethod = InsightsGrpc.getListRulesMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getListRulesMethod = InsightsGrpc.getListRulesMethod) == null) {
          InsightsGrpc.getListRulesMethod = getListRulesMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Empty, app.suture.proto.Rules>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRules"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Rules.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("ListRules"))
              .build();
        }
      }
    }
    return getListRulesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Rule,
      app.suture.proto.Rule> getSaveRuleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveRule",
      requestType = app.suture.proto.Rule.class,
      responseType = app.suture.proto.Rule.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Rule,
      app.suture.proto.Rule> getSaveRuleMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Rule, app.suture.proto.Rule> getSaveRuleMethod;
    if ((getSaveRuleMethod = InsightsGrpc.getSaveRuleMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getSaveRuleMethod = InsightsGrpc.getSaveRuleMethod) == null) {
          InsightsGrpc.getSaveRuleMethod = getSaveRuleMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Rule, app.suture.proto.Rule>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveRule"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Rule.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Rule.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("SaveRule"))
              .build();
        }
      }
    }
    return getSaveRuleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Question,
      app.suture.proto.Answer> getAskMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Ask",
      requestType = app.suture.proto.Question.class,
      responseType = app.suture.proto.Answer.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Question,
      app.suture.proto.Answer> getAskMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Question, app.suture.proto.Answer> getAskMethod;
    if ((getAskMethod = InsightsGrpc.getAskMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getAskMethod = InsightsGrpc.getAskMethod) == null) {
          InsightsGrpc.getAskMethod = getAskMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Question, app.suture.proto.Answer>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Ask"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Question.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Answer.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("Ask"))
              .build();
        }
      }
    }
    return getAskMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.Questions> getListQuestionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListQuestions",
      requestType = app.suture.proto.Empty.class,
      responseType = app.suture.proto.Questions.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.Questions> getListQuestionsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Empty, app.suture.proto.Questions> getListQuestionsMethod;
    if ((getListQuestionsMethod = InsightsGrpc.getListQuestionsMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getListQuestionsMethod = InsightsGrpc.getListQuestionsMethod) == null) {
          InsightsGrpc.getListQuestionsMethod = getListQuestionsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Empty, app.suture.proto.Questions>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListQuestions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Questions.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("ListQuestions"))
              .build();
        }
      }
    }
    return getListQuestionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Answer> getGetAnswerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAnswer",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Answer.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Answer> getGetAnswerMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Answer> getGetAnswerMethod;
    if ((getGetAnswerMethod = InsightsGrpc.getGetAnswerMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getGetAnswerMethod = InsightsGrpc.getGetAnswerMethod) == null) {
          InsightsGrpc.getGetAnswerMethod = getGetAnswerMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Answer>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAnswer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Answer.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("GetAnswer"))
              .build();
        }
      }
    }
    return getGetAnswerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.Reports> getListReportsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListReports",
      requestType = app.suture.proto.Empty.class,
      responseType = app.suture.proto.Reports.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.Reports> getListReportsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Empty, app.suture.proto.Reports> getListReportsMethod;
    if ((getListReportsMethod = InsightsGrpc.getListReportsMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getListReportsMethod = InsightsGrpc.getListReportsMethod) == null) {
          InsightsGrpc.getListReportsMethod = getListReportsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Empty, app.suture.proto.Reports>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListReports"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Reports.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("ListReports"))
              .build();
        }
      }
    }
    return getListReportsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.ReportRequest,
      app.suture.proto.Report> getWriteReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "WriteReport",
      requestType = app.suture.proto.ReportRequest.class,
      responseType = app.suture.proto.Report.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.ReportRequest,
      app.suture.proto.Report> getWriteReportMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.ReportRequest, app.suture.proto.Report> getWriteReportMethod;
    if ((getWriteReportMethod = InsightsGrpc.getWriteReportMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getWriteReportMethod = InsightsGrpc.getWriteReportMethod) == null) {
          InsightsGrpc.getWriteReportMethod = getWriteReportMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.ReportRequest, app.suture.proto.Report>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "WriteReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.ReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Report.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("WriteReport"))
              .build();
        }
      }
    }
    return getWriteReportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Report> getGetReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetReport",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Report.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Report> getGetReportMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Report> getGetReportMethod;
    if ((getGetReportMethod = InsightsGrpc.getGetReportMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getGetReportMethod = InsightsGrpc.getGetReportMethod) == null) {
          InsightsGrpc.getGetReportMethod = getGetReportMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Report>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Report.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("GetReport"))
              .build();
        }
      }
    }
    return getGetReportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Report> getApproveReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ApproveReport",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Report.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Report> getApproveReportMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Report> getApproveReportMethod;
    if ((getApproveReportMethod = InsightsGrpc.getApproveReportMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getApproveReportMethod = InsightsGrpc.getApproveReportMethod) == null) {
          InsightsGrpc.getApproveReportMethod = getApproveReportMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Report>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ApproveReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Report.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("ApproveReport"))
              .build();
        }
      }
    }
    return getApproveReportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getDropReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DropReport",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getDropReportMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Empty> getDropReportMethod;
    if ((getDropReportMethod = InsightsGrpc.getDropReportMethod) == null) {
      synchronized (InsightsGrpc.class) {
        if ((getDropReportMethod = InsightsGrpc.getDropReportMethod) == null) {
          InsightsGrpc.getDropReportMethod = getDropReportMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DropReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new InsightsMethodDescriptorSupplier("DropReport"))
              .build();
        }
      }
    }
    return getDropReportMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InsightsStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InsightsStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InsightsStub>() {
        @java.lang.Override
        public InsightsStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InsightsStub(channel, callOptions);
        }
      };
    return InsightsStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static InsightsBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InsightsBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InsightsBlockingV2Stub>() {
        @java.lang.Override
        public InsightsBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InsightsBlockingV2Stub(channel, callOptions);
        }
      };
    return InsightsBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InsightsBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InsightsBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InsightsBlockingStub>() {
        @java.lang.Override
        public InsightsBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InsightsBlockingStub(channel, callOptions);
        }
      };
    return InsightsBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InsightsFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InsightsFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InsightsFutureStub>() {
        @java.lang.Override
        public InsightsFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InsightsFutureStub(channel, callOptions);
        }
      };
    return InsightsFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Reads across the services, says what it found and how sure it is. A person decides.
   * </pre>
   */
  public interface AsyncService {

    /**
     */
    default void listFindings(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Findings> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListFindingsMethod(), responseObserver);
    }

    /**
     */
    default void getFinding(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Finding> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetFindingMethod(), responseObserver);
    }

    /**
     */
    default void decide(app.suture.proto.FindingDecision request,
        io.grpc.stub.StreamObserver<app.suture.proto.Finding> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDecideMethod(), responseObserver);
    }

    /**
     */
    default void lookAgain(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.Findings> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getLookAgainMethod(), responseObserver);
    }

    /**
     */
    default void listRules(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.Rules> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRulesMethod(), responseObserver);
    }

    /**
     */
    default void saveRule(app.suture.proto.Rule request,
        io.grpc.stub.StreamObserver<app.suture.proto.Rule> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveRuleMethod(), responseObserver);
    }

    /**
     */
    default void ask(app.suture.proto.Question request,
        io.grpc.stub.StreamObserver<app.suture.proto.Answer> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAskMethod(), responseObserver);
    }

    /**
     */
    default void listQuestions(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.Questions> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListQuestionsMethod(), responseObserver);
    }

    /**
     */
    default void getAnswer(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Answer> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAnswerMethod(), responseObserver);
    }

    /**
     */
    default void listReports(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.Reports> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListReportsMethod(), responseObserver);
    }

    /**
     */
    default void writeReport(app.suture.proto.ReportRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Report> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getWriteReportMethod(), responseObserver);
    }

    /**
     */
    default void getReport(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Report> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetReportMethod(), responseObserver);
    }

    /**
     */
    default void approveReport(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Report> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getApproveReportMethod(), responseObserver);
    }

    /**
     */
    default void dropReport(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDropReportMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service Insights.
   * <pre>
   * Reads across the services, says what it found and how sure it is. A person decides.
   * </pre>
   */
  public static abstract class InsightsImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return InsightsGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service Insights.
   * <pre>
   * Reads across the services, says what it found and how sure it is. A person decides.
   * </pre>
   */
  public static final class InsightsStub
      extends io.grpc.stub.AbstractAsyncStub<InsightsStub> {
    private InsightsStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InsightsStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InsightsStub(channel, callOptions);
    }

    /**
     */
    public void listFindings(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Findings> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListFindingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getFinding(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Finding> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetFindingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void decide(app.suture.proto.FindingDecision request,
        io.grpc.stub.StreamObserver<app.suture.proto.Finding> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDecideMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void lookAgain(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.Findings> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getLookAgainMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listRules(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.Rules> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRulesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void saveRule(app.suture.proto.Rule request,
        io.grpc.stub.StreamObserver<app.suture.proto.Rule> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveRuleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void ask(app.suture.proto.Question request,
        io.grpc.stub.StreamObserver<app.suture.proto.Answer> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAskMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listQuestions(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.Questions> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListQuestionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAnswer(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Answer> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAnswerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listReports(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.Reports> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListReportsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void writeReport(app.suture.proto.ReportRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Report> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getWriteReportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getReport(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Report> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetReportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void approveReport(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Report> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getApproveReportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void dropReport(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDropReportMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service Insights.
   * <pre>
   * Reads across the services, says what it found and how sure it is. A person decides.
   * </pre>
   */
  public static final class InsightsBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<InsightsBlockingV2Stub> {
    private InsightsBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InsightsBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InsightsBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public app.suture.proto.Findings listFindings(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListFindingsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Finding getFinding(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetFindingMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Finding decide(app.suture.proto.FindingDecision request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDecideMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Findings lookAgain(app.suture.proto.Empty request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getLookAgainMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Rules listRules(app.suture.proto.Empty request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListRulesMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Rule saveRule(app.suture.proto.Rule request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSaveRuleMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Answer ask(app.suture.proto.Question request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getAskMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Questions listQuestions(app.suture.proto.Empty request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListQuestionsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Answer getAnswer(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetAnswerMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Reports listReports(app.suture.proto.Empty request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListReportsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Report writeReport(app.suture.proto.ReportRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getWriteReportMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Report getReport(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetReportMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Report approveReport(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getApproveReportMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty dropReport(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDropReportMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service Insights.
   * <pre>
   * Reads across the services, says what it found and how sure it is. A person decides.
   * </pre>
   */
  public static final class InsightsBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<InsightsBlockingStub> {
    private InsightsBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InsightsBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InsightsBlockingStub(channel, callOptions);
    }

    /**
     */
    public app.suture.proto.Findings listFindings(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListFindingsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Finding getFinding(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetFindingMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Finding decide(app.suture.proto.FindingDecision request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDecideMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Findings lookAgain(app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getLookAgainMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Rules listRules(app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRulesMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Rule saveRule(app.suture.proto.Rule request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveRuleMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Answer ask(app.suture.proto.Question request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAskMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Questions listQuestions(app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListQuestionsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Answer getAnswer(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAnswerMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Reports listReports(app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListReportsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Report writeReport(app.suture.proto.ReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getWriteReportMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Report getReport(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetReportMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Report approveReport(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getApproveReportMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty dropReport(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDropReportMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service Insights.
   * <pre>
   * Reads across the services, says what it found and how sure it is. A person decides.
   * </pre>
   */
  public static final class InsightsFutureStub
      extends io.grpc.stub.AbstractFutureStub<InsightsFutureStub> {
    private InsightsFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InsightsFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InsightsFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Findings> listFindings(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListFindingsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Finding> getFinding(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetFindingMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Finding> decide(
        app.suture.proto.FindingDecision request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDecideMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Findings> lookAgain(
        app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getLookAgainMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Rules> listRules(
        app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRulesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Rule> saveRule(
        app.suture.proto.Rule request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveRuleMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Answer> ask(
        app.suture.proto.Question request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAskMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Questions> listQuestions(
        app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListQuestionsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Answer> getAnswer(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAnswerMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Reports> listReports(
        app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListReportsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Report> writeReport(
        app.suture.proto.ReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getWriteReportMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Report> getReport(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetReportMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Report> approveReport(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getApproveReportMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> dropReport(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDropReportMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_FINDINGS = 0;
  private static final int METHODID_GET_FINDING = 1;
  private static final int METHODID_DECIDE = 2;
  private static final int METHODID_LOOK_AGAIN = 3;
  private static final int METHODID_LIST_RULES = 4;
  private static final int METHODID_SAVE_RULE = 5;
  private static final int METHODID_ASK = 6;
  private static final int METHODID_LIST_QUESTIONS = 7;
  private static final int METHODID_GET_ANSWER = 8;
  private static final int METHODID_LIST_REPORTS = 9;
  private static final int METHODID_WRITE_REPORT = 10;
  private static final int METHODID_GET_REPORT = 11;
  private static final int METHODID_APPROVE_REPORT = 12;
  private static final int METHODID_DROP_REPORT = 13;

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
        case METHODID_LIST_FINDINGS:
          serviceImpl.listFindings((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Findings>) responseObserver);
          break;
        case METHODID_GET_FINDING:
          serviceImpl.getFinding((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Finding>) responseObserver);
          break;
        case METHODID_DECIDE:
          serviceImpl.decide((app.suture.proto.FindingDecision) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Finding>) responseObserver);
          break;
        case METHODID_LOOK_AGAIN:
          serviceImpl.lookAgain((app.suture.proto.Empty) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Findings>) responseObserver);
          break;
        case METHODID_LIST_RULES:
          serviceImpl.listRules((app.suture.proto.Empty) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Rules>) responseObserver);
          break;
        case METHODID_SAVE_RULE:
          serviceImpl.saveRule((app.suture.proto.Rule) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Rule>) responseObserver);
          break;
        case METHODID_ASK:
          serviceImpl.ask((app.suture.proto.Question) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Answer>) responseObserver);
          break;
        case METHODID_LIST_QUESTIONS:
          serviceImpl.listQuestions((app.suture.proto.Empty) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Questions>) responseObserver);
          break;
        case METHODID_GET_ANSWER:
          serviceImpl.getAnswer((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Answer>) responseObserver);
          break;
        case METHODID_LIST_REPORTS:
          serviceImpl.listReports((app.suture.proto.Empty) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Reports>) responseObserver);
          break;
        case METHODID_WRITE_REPORT:
          serviceImpl.writeReport((app.suture.proto.ReportRequest) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Report>) responseObserver);
          break;
        case METHODID_GET_REPORT:
          serviceImpl.getReport((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Report>) responseObserver);
          break;
        case METHODID_APPROVE_REPORT:
          serviceImpl.approveReport((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Report>) responseObserver);
          break;
        case METHODID_DROP_REPORT:
          serviceImpl.dropReport((app.suture.proto.Id) request,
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
          getListFindingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Findings>(
                service, METHODID_LIST_FINDINGS)))
        .addMethod(
          getGetFindingMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Finding>(
                service, METHODID_GET_FINDING)))
        .addMethod(
          getDecideMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.FindingDecision,
              app.suture.proto.Finding>(
                service, METHODID_DECIDE)))
        .addMethod(
          getLookAgainMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Empty,
              app.suture.proto.Findings>(
                service, METHODID_LOOK_AGAIN)))
        .addMethod(
          getListRulesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Empty,
              app.suture.proto.Rules>(
                service, METHODID_LIST_RULES)))
        .addMethod(
          getSaveRuleMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Rule,
              app.suture.proto.Rule>(
                service, METHODID_SAVE_RULE)))
        .addMethod(
          getAskMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Question,
              app.suture.proto.Answer>(
                service, METHODID_ASK)))
        .addMethod(
          getListQuestionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Empty,
              app.suture.proto.Questions>(
                service, METHODID_LIST_QUESTIONS)))
        .addMethod(
          getGetAnswerMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Answer>(
                service, METHODID_GET_ANSWER)))
        .addMethod(
          getListReportsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Empty,
              app.suture.proto.Reports>(
                service, METHODID_LIST_REPORTS)))
        .addMethod(
          getWriteReportMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.ReportRequest,
              app.suture.proto.Report>(
                service, METHODID_WRITE_REPORT)))
        .addMethod(
          getGetReportMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Report>(
                service, METHODID_GET_REPORT)))
        .addMethod(
          getApproveReportMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Report>(
                service, METHODID_APPROVE_REPORT)))
        .addMethod(
          getDropReportMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Empty>(
                service, METHODID_DROP_REPORT)))
        .build();
  }

  private static abstract class InsightsBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InsightsBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return app.suture.proto.InsightsOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("Insights");
    }
  }

  private static final class InsightsFileDescriptorSupplier
      extends InsightsBaseDescriptorSupplier {
    InsightsFileDescriptorSupplier() {}
  }

  private static final class InsightsMethodDescriptorSupplier
      extends InsightsBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    InsightsMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (InsightsGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InsightsFileDescriptorSupplier())
              .addMethod(getListFindingsMethod())
              .addMethod(getGetFindingMethod())
              .addMethod(getDecideMethod())
              .addMethod(getLookAgainMethod())
              .addMethod(getListRulesMethod())
              .addMethod(getSaveRuleMethod())
              .addMethod(getAskMethod())
              .addMethod(getListQuestionsMethod())
              .addMethod(getGetAnswerMethod())
              .addMethod(getListReportsMethod())
              .addMethod(getWriteReportMethod())
              .addMethod(getGetReportMethod())
              .addMethod(getApproveReportMethod())
              .addMethod(getDropReportMethod())
              .build();
        }
      }
    }
    return result;
  }
}
