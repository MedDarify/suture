package app.suture.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Patients and what happened to them.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class CareGrpc {

  private CareGrpc() {}

  public static final java.lang.String SERVICE_NAME = "suture.Care";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Patients> getListPatientsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPatients",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Patients.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Patients> getListPatientsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Patients> getListPatientsMethod;
    if ((getListPatientsMethod = CareGrpc.getListPatientsMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getListPatientsMethod = CareGrpc.getListPatientsMethod) == null) {
          CareGrpc.getListPatientsMethod = getListPatientsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Patients>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPatients"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Patients.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("ListPatients"))
              .build();
        }
      }
    }
    return getListPatientsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.PatientFile> getGetPatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPatient",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.PatientFile.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.PatientFile> getGetPatientMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.PatientFile> getGetPatientMethod;
    if ((getGetPatientMethod = CareGrpc.getGetPatientMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getGetPatientMethod = CareGrpc.getGetPatientMethod) == null) {
          CareGrpc.getGetPatientMethod = getGetPatientMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.PatientFile>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.PatientFile.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("GetPatient"))
              .build();
        }
      }
    }
    return getGetPatientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Patient,
      app.suture.proto.Patient> getSavePatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SavePatient",
      requestType = app.suture.proto.Patient.class,
      responseType = app.suture.proto.Patient.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Patient,
      app.suture.proto.Patient> getSavePatientMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Patient, app.suture.proto.Patient> getSavePatientMethod;
    if ((getSavePatientMethod = CareGrpc.getSavePatientMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getSavePatientMethod = CareGrpc.getSavePatientMethod) == null) {
          CareGrpc.getSavePatientMethod = getSavePatientMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Patient, app.suture.proto.Patient>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SavePatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Patient.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Patient.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("SavePatient"))
              .build();
        }
      }
    }
    return getSavePatientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Allergy,
      app.suture.proto.Empty> getAddAllergyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddAllergy",
      requestType = app.suture.proto.Allergy.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Allergy,
      app.suture.proto.Empty> getAddAllergyMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Allergy, app.suture.proto.Empty> getAddAllergyMethod;
    if ((getAddAllergyMethod = CareGrpc.getAddAllergyMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getAddAllergyMethod = CareGrpc.getAddAllergyMethod) == null) {
          CareGrpc.getAddAllergyMethod = getAddAllergyMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Allergy, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddAllergy"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Allergy.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("AddAllergy"))
              .build();
        }
      }
    }
    return getAddAllergyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Medicine,
      app.suture.proto.Empty> getAddMedicineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddMedicine",
      requestType = app.suture.proto.Medicine.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Medicine,
      app.suture.proto.Empty> getAddMedicineMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Medicine, app.suture.proto.Empty> getAddMedicineMethod;
    if ((getAddMedicineMethod = CareGrpc.getAddMedicineMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getAddMedicineMethod = CareGrpc.getAddMedicineMethod) == null) {
          CareGrpc.getAddMedicineMethod = getAddMedicineMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Medicine, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddMedicine"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Medicine.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("AddMedicine"))
              .build();
        }
      }
    }
    return getAddMedicineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Renewal,
      app.suture.proto.Empty> getRenewMedicineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RenewMedicine",
      requestType = app.suture.proto.Renewal.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Renewal,
      app.suture.proto.Empty> getRenewMedicineMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Renewal, app.suture.proto.Empty> getRenewMedicineMethod;
    if ((getRenewMedicineMethod = CareGrpc.getRenewMedicineMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getRenewMedicineMethod = CareGrpc.getRenewMedicineMethod) == null) {
          CareGrpc.getRenewMedicineMethod = getRenewMedicineMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Renewal, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RenewMedicine"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Renewal.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("RenewMedicine"))
              .build();
        }
      }
    }
    return getRenewMedicineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getStopMedicineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StopMedicine",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getStopMedicineMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Empty> getStopMedicineMethod;
    if ((getStopMedicineMethod = CareGrpc.getStopMedicineMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getStopMedicineMethod = CareGrpc.getStopMedicineMethod) == null) {
          CareGrpc.getStopMedicineMethod = getStopMedicineMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StopMedicine"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("StopMedicine"))
              .build();
        }
      }
    }
    return getStopMedicineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getSeeResultMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SeeResult",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getSeeResultMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Empty> getSeeResultMethod;
    if ((getSeeResultMethod = CareGrpc.getSeeResultMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getSeeResultMethod = CareGrpc.getSeeResultMethod) == null) {
          CareGrpc.getSeeResultMethod = getSeeResultMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SeeResult"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("SeeResult"))
              .build();
        }
      }
    }
    return getSeeResultMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Message,
      app.suture.proto.Empty> getSendMessageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendMessage",
      requestType = app.suture.proto.Message.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Message,
      app.suture.proto.Empty> getSendMessageMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Message, app.suture.proto.Empty> getSendMessageMethod;
    if ((getSendMessageMethod = CareGrpc.getSendMessageMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getSendMessageMethod = CareGrpc.getSendMessageMethod) == null) {
          CareGrpc.getSendMessageMethod = getSendMessageMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Message, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendMessage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Message.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("SendMessage"))
              .build();
        }
      }
    }
    return getSendMessageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.ClinicalWork> getGetWorkMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetWork",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.ClinicalWork.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.ClinicalWork> getGetWorkMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.ClinicalWork> getGetWorkMethod;
    if ((getGetWorkMethod = CareGrpc.getGetWorkMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getGetWorkMethod = CareGrpc.getGetWorkMethod) == null) {
          CareGrpc.getGetWorkMethod = getGetWorkMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.ClinicalWork>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetWork"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.ClinicalWork.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("GetWork"))
              .build();
        }
      }
    }
    return getGetWorkMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.VisitFile> getGetVisitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetVisit",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.VisitFile.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.VisitFile> getGetVisitMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.VisitFile> getGetVisitMethod;
    if ((getGetVisitMethod = CareGrpc.getGetVisitMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getGetVisitMethod = CareGrpc.getGetVisitMethod) == null) {
          CareGrpc.getGetVisitMethod = getGetVisitMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.VisitFile>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetVisit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.VisitFile.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("GetVisit"))
              .build();
        }
      }
    }
    return getGetVisitMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Visit> getStartVisitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StartVisit",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Visit.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Visit> getStartVisitMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Visit> getStartVisitMethod;
    if ((getStartVisitMethod = CareGrpc.getStartVisitMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getStartVisitMethod = CareGrpc.getStartVisitMethod) == null) {
          CareGrpc.getStartVisitMethod = getStartVisitMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Visit>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StartVisit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Visit.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("StartVisit"))
              .build();
        }
      }
    }
    return getStartVisitMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Visit,
      app.suture.proto.VisitFile> getSaveNoteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveNote",
      requestType = app.suture.proto.Visit.class,
      responseType = app.suture.proto.VisitFile.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Visit,
      app.suture.proto.VisitFile> getSaveNoteMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Visit, app.suture.proto.VisitFile> getSaveNoteMethod;
    if ((getSaveNoteMethod = CareGrpc.getSaveNoteMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getSaveNoteMethod = CareGrpc.getSaveNoteMethod) == null) {
          CareGrpc.getSaveNoteMethod = getSaveNoteMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Visit, app.suture.proto.VisitFile>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveNote"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Visit.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.VisitFile.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("SaveNote"))
              .build();
        }
      }
    }
    return getSaveNoteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Settle,
      app.suture.proto.VisitFile> getSettleMedicineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SettleMedicine",
      requestType = app.suture.proto.Settle.class,
      responseType = app.suture.proto.VisitFile.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Settle,
      app.suture.proto.VisitFile> getSettleMedicineMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Settle, app.suture.proto.VisitFile> getSettleMedicineMethod;
    if ((getSettleMedicineMethod = CareGrpc.getSettleMedicineMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getSettleMedicineMethod = CareGrpc.getSettleMedicineMethod) == null) {
          CareGrpc.getSettleMedicineMethod = getSettleMedicineMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Settle, app.suture.proto.VisitFile>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SettleMedicine"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Settle.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.VisitFile.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("SettleMedicine"))
              .build();
        }
      }
    }
    return getSettleMedicineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Visit> getSignVisitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SignVisit",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Visit.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Visit> getSignVisitMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Visit> getSignVisitMethod;
    if ((getSignVisitMethod = CareGrpc.getSignVisitMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getSignVisitMethod = CareGrpc.getSignVisitMethod) == null) {
          CareGrpc.getSignVisitMethod = getSignVisitMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Visit>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SignVisit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Visit.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("SignVisit"))
              .build();
        }
      }
    }
    return getSignVisitMethod;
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
    if ((getSearchMethod = CareGrpc.getSearchMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getSearchMethod = CareGrpc.getSearchMethod) == null) {
          CareGrpc.getSearchMethod = getSearchMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Hits>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Search"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Hits.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("Search"))
              .build();
        }
      }
    }
    return getSearchMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.PatientCounts> getGetCountsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCounts",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.PatientCounts.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.PatientCounts> getGetCountsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.PatientCounts> getGetCountsMethod;
    if ((getGetCountsMethod = CareGrpc.getGetCountsMethod) == null) {
      synchronized (CareGrpc.class) {
        if ((getGetCountsMethod = CareGrpc.getGetCountsMethod) == null) {
          CareGrpc.getGetCountsMethod = getGetCountsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.PatientCounts>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCounts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.PatientCounts.getDefaultInstance()))
              .setSchemaDescriptor(new CareMethodDescriptorSupplier("GetCounts"))
              .build();
        }
      }
    }
    return getGetCountsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CareStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CareStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CareStub>() {
        @java.lang.Override
        public CareStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CareStub(channel, callOptions);
        }
      };
    return CareStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static CareBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CareBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CareBlockingV2Stub>() {
        @java.lang.Override
        public CareBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CareBlockingV2Stub(channel, callOptions);
        }
      };
    return CareBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CareBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CareBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CareBlockingStub>() {
        @java.lang.Override
        public CareBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CareBlockingStub(channel, callOptions);
        }
      };
    return CareBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CareFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CareFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CareFutureStub>() {
        @java.lang.Override
        public CareFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CareFutureStub(channel, callOptions);
        }
      };
    return CareFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Patients and what happened to them.
   * </pre>
   */
  public interface AsyncService {

    /**
     */
    default void listPatients(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Patients> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPatientsMethod(), responseObserver);
    }

    /**
     */
    default void getPatient(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.PatientFile> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPatientMethod(), responseObserver);
    }

    /**
     */
    default void savePatient(app.suture.proto.Patient request,
        io.grpc.stub.StreamObserver<app.suture.proto.Patient> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSavePatientMethod(), responseObserver);
    }

    /**
     */
    default void addAllergy(app.suture.proto.Allergy request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddAllergyMethod(), responseObserver);
    }

    /**
     */
    default void addMedicine(app.suture.proto.Medicine request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddMedicineMethod(), responseObserver);
    }

    /**
     */
    default void renewMedicine(app.suture.proto.Renewal request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRenewMedicineMethod(), responseObserver);
    }

    /**
     */
    default void stopMedicine(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStopMedicineMethod(), responseObserver);
    }

    /**
     */
    default void seeResult(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSeeResultMethod(), responseObserver);
    }

    /**
     */
    default void sendMessage(app.suture.proto.Message request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendMessageMethod(), responseObserver);
    }

    /**
     */
    default void getWork(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.ClinicalWork> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetWorkMethod(), responseObserver);
    }

    /**
     */
    default void getVisit(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.VisitFile> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetVisitMethod(), responseObserver);
    }

    /**
     */
    default void startVisit(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Visit> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStartVisitMethod(), responseObserver);
    }

    /**
     */
    default void saveNote(app.suture.proto.Visit request,
        io.grpc.stub.StreamObserver<app.suture.proto.VisitFile> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveNoteMethod(), responseObserver);
    }

    /**
     */
    default void settleMedicine(app.suture.proto.Settle request,
        io.grpc.stub.StreamObserver<app.suture.proto.VisitFile> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSettleMedicineMethod(), responseObserver);
    }

    /**
     */
    default void signVisit(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Visit> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSignVisitMethod(), responseObserver);
    }

    /**
     */
    default void search(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Hits> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchMethod(), responseObserver);
    }

    /**
     */
    default void getCounts(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.PatientCounts> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCountsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service Care.
   * <pre>
   * Patients and what happened to them.
   * </pre>
   */
  public static abstract class CareImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return CareGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service Care.
   * <pre>
   * Patients and what happened to them.
   * </pre>
   */
  public static final class CareStub
      extends io.grpc.stub.AbstractAsyncStub<CareStub> {
    private CareStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CareStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CareStub(channel, callOptions);
    }

    /**
     */
    public void listPatients(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Patients> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPatientsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getPatient(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.PatientFile> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPatientMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void savePatient(app.suture.proto.Patient request,
        io.grpc.stub.StreamObserver<app.suture.proto.Patient> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSavePatientMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addAllergy(app.suture.proto.Allergy request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddAllergyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addMedicine(app.suture.proto.Medicine request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddMedicineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void renewMedicine(app.suture.proto.Renewal request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRenewMedicineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void stopMedicine(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStopMedicineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void seeResult(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSeeResultMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void sendMessage(app.suture.proto.Message request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendMessageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getWork(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.ClinicalWork> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetWorkMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getVisit(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.VisitFile> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetVisitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void startVisit(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Visit> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStartVisitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void saveNote(app.suture.proto.Visit request,
        io.grpc.stub.StreamObserver<app.suture.proto.VisitFile> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveNoteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void settleMedicine(app.suture.proto.Settle request,
        io.grpc.stub.StreamObserver<app.suture.proto.VisitFile> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSettleMedicineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void signVisit(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Visit> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSignVisitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void search(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Hits> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCounts(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.PatientCounts> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCountsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service Care.
   * <pre>
   * Patients and what happened to them.
   * </pre>
   */
  public static final class CareBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<CareBlockingV2Stub> {
    private CareBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CareBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CareBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public app.suture.proto.Patients listPatients(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListPatientsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.PatientFile getPatient(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetPatientMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Patient savePatient(app.suture.proto.Patient request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSavePatientMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty addAllergy(app.suture.proto.Allergy request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getAddAllergyMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty addMedicine(app.suture.proto.Medicine request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getAddMedicineMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty renewMedicine(app.suture.proto.Renewal request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getRenewMedicineMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty stopMedicine(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getStopMedicineMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty seeResult(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSeeResultMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty sendMessage(app.suture.proto.Message request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSendMessageMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.ClinicalWork getWork(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetWorkMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.VisitFile getVisit(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetVisitMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Visit startVisit(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getStartVisitMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.VisitFile saveNote(app.suture.proto.Visit request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSaveNoteMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.VisitFile settleMedicine(app.suture.proto.Settle request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSettleMedicineMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Visit signVisit(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSignVisitMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Hits search(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSearchMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.PatientCounts getCounts(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetCountsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service Care.
   * <pre>
   * Patients and what happened to them.
   * </pre>
   */
  public static final class CareBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<CareBlockingStub> {
    private CareBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CareBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CareBlockingStub(channel, callOptions);
    }

    /**
     */
    public app.suture.proto.Patients listPatients(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPatientsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.PatientFile getPatient(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPatientMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Patient savePatient(app.suture.proto.Patient request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSavePatientMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty addAllergy(app.suture.proto.Allergy request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddAllergyMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty addMedicine(app.suture.proto.Medicine request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddMedicineMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty renewMedicine(app.suture.proto.Renewal request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRenewMedicineMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty stopMedicine(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStopMedicineMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty seeResult(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSeeResultMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty sendMessage(app.suture.proto.Message request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendMessageMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.ClinicalWork getWork(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetWorkMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.VisitFile getVisit(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetVisitMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Visit startVisit(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStartVisitMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.VisitFile saveNote(app.suture.proto.Visit request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveNoteMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.VisitFile settleMedicine(app.suture.proto.Settle request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSettleMedicineMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Visit signVisit(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSignVisitMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Hits search(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.PatientCounts getCounts(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCountsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service Care.
   * <pre>
   * Patients and what happened to them.
   * </pre>
   */
  public static final class CareFutureStub
      extends io.grpc.stub.AbstractFutureStub<CareFutureStub> {
    private CareFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CareFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CareFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Patients> listPatients(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPatientsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.PatientFile> getPatient(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPatientMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Patient> savePatient(
        app.suture.proto.Patient request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSavePatientMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> addAllergy(
        app.suture.proto.Allergy request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddAllergyMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> addMedicine(
        app.suture.proto.Medicine request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddMedicineMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> renewMedicine(
        app.suture.proto.Renewal request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRenewMedicineMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> stopMedicine(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStopMedicineMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> seeResult(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSeeResultMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> sendMessage(
        app.suture.proto.Message request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendMessageMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.ClinicalWork> getWork(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetWorkMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.VisitFile> getVisit(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetVisitMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Visit> startVisit(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStartVisitMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.VisitFile> saveNote(
        app.suture.proto.Visit request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveNoteMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.VisitFile> settleMedicine(
        app.suture.proto.Settle request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSettleMedicineMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Visit> signVisit(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSignVisitMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Hits> search(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.PatientCounts> getCounts(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCountsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_PATIENTS = 0;
  private static final int METHODID_GET_PATIENT = 1;
  private static final int METHODID_SAVE_PATIENT = 2;
  private static final int METHODID_ADD_ALLERGY = 3;
  private static final int METHODID_ADD_MEDICINE = 4;
  private static final int METHODID_RENEW_MEDICINE = 5;
  private static final int METHODID_STOP_MEDICINE = 6;
  private static final int METHODID_SEE_RESULT = 7;
  private static final int METHODID_SEND_MESSAGE = 8;
  private static final int METHODID_GET_WORK = 9;
  private static final int METHODID_GET_VISIT = 10;
  private static final int METHODID_START_VISIT = 11;
  private static final int METHODID_SAVE_NOTE = 12;
  private static final int METHODID_SETTLE_MEDICINE = 13;
  private static final int METHODID_SIGN_VISIT = 14;
  private static final int METHODID_SEARCH = 15;
  private static final int METHODID_GET_COUNTS = 16;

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
        case METHODID_LIST_PATIENTS:
          serviceImpl.listPatients((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Patients>) responseObserver);
          break;
        case METHODID_GET_PATIENT:
          serviceImpl.getPatient((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.PatientFile>) responseObserver);
          break;
        case METHODID_SAVE_PATIENT:
          serviceImpl.savePatient((app.suture.proto.Patient) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Patient>) responseObserver);
          break;
        case METHODID_ADD_ALLERGY:
          serviceImpl.addAllergy((app.suture.proto.Allergy) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_ADD_MEDICINE:
          serviceImpl.addMedicine((app.suture.proto.Medicine) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_RENEW_MEDICINE:
          serviceImpl.renewMedicine((app.suture.proto.Renewal) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_STOP_MEDICINE:
          serviceImpl.stopMedicine((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_SEE_RESULT:
          serviceImpl.seeResult((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_SEND_MESSAGE:
          serviceImpl.sendMessage((app.suture.proto.Message) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_GET_WORK:
          serviceImpl.getWork((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.ClinicalWork>) responseObserver);
          break;
        case METHODID_GET_VISIT:
          serviceImpl.getVisit((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.VisitFile>) responseObserver);
          break;
        case METHODID_START_VISIT:
          serviceImpl.startVisit((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Visit>) responseObserver);
          break;
        case METHODID_SAVE_NOTE:
          serviceImpl.saveNote((app.suture.proto.Visit) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.VisitFile>) responseObserver);
          break;
        case METHODID_SETTLE_MEDICINE:
          serviceImpl.settleMedicine((app.suture.proto.Settle) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.VisitFile>) responseObserver);
          break;
        case METHODID_SIGN_VISIT:
          serviceImpl.signVisit((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Visit>) responseObserver);
          break;
        case METHODID_SEARCH:
          serviceImpl.search((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Hits>) responseObserver);
          break;
        case METHODID_GET_COUNTS:
          serviceImpl.getCounts((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.PatientCounts>) responseObserver);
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
          getListPatientsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Patients>(
                service, METHODID_LIST_PATIENTS)))
        .addMethod(
          getGetPatientMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.PatientFile>(
                service, METHODID_GET_PATIENT)))
        .addMethod(
          getSavePatientMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Patient,
              app.suture.proto.Patient>(
                service, METHODID_SAVE_PATIENT)))
        .addMethod(
          getAddAllergyMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Allergy,
              app.suture.proto.Empty>(
                service, METHODID_ADD_ALLERGY)))
        .addMethod(
          getAddMedicineMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Medicine,
              app.suture.proto.Empty>(
                service, METHODID_ADD_MEDICINE)))
        .addMethod(
          getRenewMedicineMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Renewal,
              app.suture.proto.Empty>(
                service, METHODID_RENEW_MEDICINE)))
        .addMethod(
          getStopMedicineMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Empty>(
                service, METHODID_STOP_MEDICINE)))
        .addMethod(
          getSeeResultMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Empty>(
                service, METHODID_SEE_RESULT)))
        .addMethod(
          getSendMessageMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Message,
              app.suture.proto.Empty>(
                service, METHODID_SEND_MESSAGE)))
        .addMethod(
          getGetWorkMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.ClinicalWork>(
                service, METHODID_GET_WORK)))
        .addMethod(
          getGetVisitMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.VisitFile>(
                service, METHODID_GET_VISIT)))
        .addMethod(
          getStartVisitMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Visit>(
                service, METHODID_START_VISIT)))
        .addMethod(
          getSaveNoteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Visit,
              app.suture.proto.VisitFile>(
                service, METHODID_SAVE_NOTE)))
        .addMethod(
          getSettleMedicineMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Settle,
              app.suture.proto.VisitFile>(
                service, METHODID_SETTLE_MEDICINE)))
        .addMethod(
          getSignVisitMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Visit>(
                service, METHODID_SIGN_VISIT)))
        .addMethod(
          getSearchMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Hits>(
                service, METHODID_SEARCH)))
        .addMethod(
          getGetCountsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.PatientCounts>(
                service, METHODID_GET_COUNTS)))
        .build();
  }

  private static abstract class CareBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CareBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return app.suture.proto.CareOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("Care");
    }
  }

  private static final class CareFileDescriptorSupplier
      extends CareBaseDescriptorSupplier {
    CareFileDescriptorSupplier() {}
  }

  private static final class CareMethodDescriptorSupplier
      extends CareBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    CareMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (CareGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CareFileDescriptorSupplier())
              .addMethod(getListPatientsMethod())
              .addMethod(getGetPatientMethod())
              .addMethod(getSavePatientMethod())
              .addMethod(getAddAllergyMethod())
              .addMethod(getAddMedicineMethod())
              .addMethod(getRenewMedicineMethod())
              .addMethod(getStopMedicineMethod())
              .addMethod(getSeeResultMethod())
              .addMethod(getSendMessageMethod())
              .addMethod(getGetWorkMethod())
              .addMethod(getGetVisitMethod())
              .addMethod(getStartVisitMethod())
              .addMethod(getSaveNoteMethod())
              .addMethod(getSettleMedicineMethod())
              .addMethod(getSignVisitMethod())
              .addMethod(getSearchMethod())
              .addMethod(getGetCountsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
