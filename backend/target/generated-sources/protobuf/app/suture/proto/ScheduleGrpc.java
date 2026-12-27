package app.suture.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Clinics, rooms, staff and the calendar.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class ScheduleGrpc {

  private ScheduleGrpc() {}

  public static final java.lang.String SERVICE_NAME = "suture.Schedule";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.Clinics> getListClinicsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListClinics",
      requestType = app.suture.proto.Empty.class,
      responseType = app.suture.proto.Clinics.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Empty,
      app.suture.proto.Clinics> getListClinicsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Empty, app.suture.proto.Clinics> getListClinicsMethod;
    if ((getListClinicsMethod = ScheduleGrpc.getListClinicsMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getListClinicsMethod = ScheduleGrpc.getListClinicsMethod) == null) {
          ScheduleGrpc.getListClinicsMethod = getListClinicsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Empty, app.suture.proto.Clinics>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListClinics"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Clinics.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("ListClinics"))
              .build();
        }
      }
    }
    return getListClinicsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.ClinicFile> getGetClinicMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetClinic",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.ClinicFile.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.ClinicFile> getGetClinicMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.ClinicFile> getGetClinicMethod;
    if ((getGetClinicMethod = ScheduleGrpc.getGetClinicMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getGetClinicMethod = ScheduleGrpc.getGetClinicMethod) == null) {
          ScheduleGrpc.getGetClinicMethod = getGetClinicMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.ClinicFile>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetClinic"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.ClinicFile.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("GetClinic"))
              .build();
        }
      }
    }
    return getGetClinicMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Clinic,
      app.suture.proto.Clinic> getSaveClinicMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveClinic",
      requestType = app.suture.proto.Clinic.class,
      responseType = app.suture.proto.Clinic.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Clinic,
      app.suture.proto.Clinic> getSaveClinicMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Clinic, app.suture.proto.Clinic> getSaveClinicMethod;
    if ((getSaveClinicMethod = ScheduleGrpc.getSaveClinicMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getSaveClinicMethod = ScheduleGrpc.getSaveClinicMethod) == null) {
          ScheduleGrpc.getSaveClinicMethod = getSaveClinicMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Clinic, app.suture.proto.Clinic>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveClinic"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Clinic.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Clinic.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("SaveClinic"))
              .build();
        }
      }
    }
    return getSaveClinicMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.ClosedDay,
      app.suture.proto.Empty> getAddClosedDayMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddClosedDay",
      requestType = app.suture.proto.ClosedDay.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.ClosedDay,
      app.suture.proto.Empty> getAddClosedDayMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.ClosedDay, app.suture.proto.Empty> getAddClosedDayMethod;
    if ((getAddClosedDayMethod = ScheduleGrpc.getAddClosedDayMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getAddClosedDayMethod = ScheduleGrpc.getAddClosedDayMethod) == null) {
          ScheduleGrpc.getAddClosedDayMethod = getAddClosedDayMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.ClosedDay, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddClosedDay"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.ClosedDay.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("AddClosedDay"))
              .build();
        }
      }
    }
    return getAddClosedDayMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getRemoveClosedDayMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RemoveClosedDay",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getRemoveClosedDayMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Empty> getRemoveClosedDayMethod;
    if ((getRemoveClosedDayMethod = ScheduleGrpc.getRemoveClosedDayMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getRemoveClosedDayMethod = ScheduleGrpc.getRemoveClosedDayMethod) == null) {
          ScheduleGrpc.getRemoveClosedDayMethod = getRemoveClosedDayMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RemoveClosedDay"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("RemoveClosedDay"))
              .build();
        }
      }
    }
    return getRemoveClosedDayMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Calendar> getGetCalendarMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCalendar",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Calendar.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Calendar> getGetCalendarMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Calendar> getGetCalendarMethod;
    if ((getGetCalendarMethod = ScheduleGrpc.getGetCalendarMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getGetCalendarMethod = ScheduleGrpc.getGetCalendarMethod) == null) {
          ScheduleGrpc.getGetCalendarMethod = getGetCalendarMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Calendar>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCalendar"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Calendar.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("GetCalendar"))
              .build();
        }
      }
    }
    return getGetCalendarMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Month> getGetMonthMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMonth",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Month.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Month> getGetMonthMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Month> getGetMonthMethod;
    if ((getGetMonthMethod = ScheduleGrpc.getGetMonthMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getGetMonthMethod = ScheduleGrpc.getGetMonthMethod) == null) {
          ScheduleGrpc.getGetMonthMethod = getGetMonthMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Month>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMonth"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Month.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("GetMonth"))
              .build();
        }
      }
    }
    return getGetMonthMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Appointment> getGetAppointmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAppointment",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Appointment.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Appointment> getGetAppointmentMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Appointment> getGetAppointmentMethod;
    if ((getGetAppointmentMethod = ScheduleGrpc.getGetAppointmentMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getGetAppointmentMethod = ScheduleGrpc.getGetAppointmentMethod) == null) {
          ScheduleGrpc.getGetAppointmentMethod = getGetAppointmentMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Appointment>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAppointment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Appointment.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("GetAppointment"))
              .build();
        }
      }
    }
    return getGetAppointmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Calendar> getListForPatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListForPatient",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Calendar.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Calendar> getListForPatientMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Calendar> getListForPatientMethod;
    if ((getListForPatientMethod = ScheduleGrpc.getListForPatientMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getListForPatientMethod = ScheduleGrpc.getListForPatientMethod) == null) {
          ScheduleGrpc.getListForPatientMethod = getListForPatientMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Calendar>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListForPatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Calendar.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("ListForPatient"))
              .build();
        }
      }
    }
    return getListForPatientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.SlotRequest,
      app.suture.proto.Slots> getFindSlotsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "FindSlots",
      requestType = app.suture.proto.SlotRequest.class,
      responseType = app.suture.proto.Slots.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.SlotRequest,
      app.suture.proto.Slots> getFindSlotsMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.SlotRequest, app.suture.proto.Slots> getFindSlotsMethod;
    if ((getFindSlotsMethod = ScheduleGrpc.getFindSlotsMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getFindSlotsMethod = ScheduleGrpc.getFindSlotsMethod) == null) {
          ScheduleGrpc.getFindSlotsMethod = getFindSlotsMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.SlotRequest, app.suture.proto.Slots>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FindSlots"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.SlotRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Slots.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("FindSlots"))
              .build();
        }
      }
    }
    return getFindSlotsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.BookRequest,
      app.suture.proto.Appointment> getBookMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Book",
      requestType = app.suture.proto.BookRequest.class,
      responseType = app.suture.proto.Appointment.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.BookRequest,
      app.suture.proto.Appointment> getBookMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.BookRequest, app.suture.proto.Appointment> getBookMethod;
    if ((getBookMethod = ScheduleGrpc.getBookMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getBookMethod = ScheduleGrpc.getBookMethod) == null) {
          ScheduleGrpc.getBookMethod = getBookMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.BookRequest, app.suture.proto.Appointment>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Book"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.BookRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Appointment.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("Book"))
              .build();
        }
      }
    }
    return getBookMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.MoveRequest,
      app.suture.proto.Appointment> getMoveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Move",
      requestType = app.suture.proto.MoveRequest.class,
      responseType = app.suture.proto.Appointment.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.MoveRequest,
      app.suture.proto.Appointment> getMoveMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.MoveRequest, app.suture.proto.Appointment> getMoveMethod;
    if ((getMoveMethod = ScheduleGrpc.getMoveMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getMoveMethod = ScheduleGrpc.getMoveMethod) == null) {
          ScheduleGrpc.getMoveMethod = getMoveMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.MoveRequest, app.suture.proto.Appointment>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Move"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.MoveRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Appointment.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("Move"))
              .build();
        }
      }
    }
    return getMoveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.StatusChange,
      app.suture.proto.Appointment> getSetStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetStatus",
      requestType = app.suture.proto.StatusChange.class,
      responseType = app.suture.proto.Appointment.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.StatusChange,
      app.suture.proto.Appointment> getSetStatusMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.StatusChange, app.suture.proto.Appointment> getSetStatusMethod;
    if ((getSetStatusMethod = ScheduleGrpc.getSetStatusMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getSetStatusMethod = ScheduleGrpc.getSetStatusMethod) == null) {
          ScheduleGrpc.getSetStatusMethod = getSetStatusMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.StatusChange, app.suture.proto.Appointment>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.StatusChange.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Appointment.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("SetStatus"))
              .build();
        }
      }
    }
    return getSetStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Waiting> getListWaitingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListWaiting",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Waiting.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Waiting> getListWaitingMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Waiting> getListWaitingMethod;
    if ((getListWaitingMethod = ScheduleGrpc.getListWaitingMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getListWaitingMethod = ScheduleGrpc.getListWaitingMethod) == null) {
          ScheduleGrpc.getListWaitingMethod = getListWaitingMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Waiting>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListWaiting"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Waiting.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("ListWaiting"))
              .build();
        }
      }
    }
    return getListWaitingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.WaitingRow,
      app.suture.proto.WaitingRow> getAddWaitingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddWaiting",
      requestType = app.suture.proto.WaitingRow.class,
      responseType = app.suture.proto.WaitingRow.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.WaitingRow,
      app.suture.proto.WaitingRow> getAddWaitingMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.WaitingRow, app.suture.proto.WaitingRow> getAddWaitingMethod;
    if ((getAddWaitingMethod = ScheduleGrpc.getAddWaitingMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getAddWaitingMethod = ScheduleGrpc.getAddWaitingMethod) == null) {
          ScheduleGrpc.getAddWaitingMethod = getAddWaitingMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.WaitingRow, app.suture.proto.WaitingRow>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddWaiting"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.WaitingRow.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.WaitingRow.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("AddWaiting"))
              .build();
        }
      }
    }
    return getAddWaitingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getDropWaitingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DropWaiting",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getDropWaitingMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Empty> getDropWaitingMethod;
    if ((getDropWaitingMethod = ScheduleGrpc.getDropWaitingMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getDropWaitingMethod = ScheduleGrpc.getDropWaitingMethod) == null) {
          ScheduleGrpc.getDropWaitingMethod = getDropWaitingMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DropWaiting"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("DropWaiting"))
              .build();
        }
      }
    }
    return getDropWaitingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.StaffList> getListStaffMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListStaff",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.StaffList.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.StaffList> getListStaffMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.StaffList> getListStaffMethod;
    if ((getListStaffMethod = ScheduleGrpc.getListStaffMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getListStaffMethod = ScheduleGrpc.getListStaffMethod) == null) {
          ScheduleGrpc.getListStaffMethod = getListStaffMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.StaffList>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListStaff"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.StaffList.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("ListStaff"))
              .build();
        }
      }
    }
    return getListStaffMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.StaffFile> getGetStaffMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetStaff",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.StaffFile.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.StaffFile> getGetStaffMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.StaffFile> getGetStaffMethod;
    if ((getGetStaffMethod = ScheduleGrpc.getGetStaffMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getGetStaffMethod = ScheduleGrpc.getGetStaffMethod) == null) {
          ScheduleGrpc.getGetStaffMethod = getGetStaffMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.StaffFile>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetStaff"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.StaffFile.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("GetStaff"))
              .build();
        }
      }
    }
    return getGetStaffMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.StaffMember,
      app.suture.proto.StaffMember> getSaveStaffMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveStaff",
      requestType = app.suture.proto.StaffMember.class,
      responseType = app.suture.proto.StaffMember.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.StaffMember,
      app.suture.proto.StaffMember> getSaveStaffMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.StaffMember, app.suture.proto.StaffMember> getSaveStaffMethod;
    if ((getSaveStaffMethod = ScheduleGrpc.getSaveStaffMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getSaveStaffMethod = ScheduleGrpc.getSaveStaffMethod) == null) {
          ScheduleGrpc.getSaveStaffMethod = getSaveStaffMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.StaffMember, app.suture.proto.StaffMember>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveStaff"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.StaffMember.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.StaffMember.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("SaveStaff"))
              .build();
        }
      }
    }
    return getSaveStaffMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Week> getGetWeekMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetWeek",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Week.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Week> getGetWeekMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Week> getGetWeekMethod;
    if ((getGetWeekMethod = ScheduleGrpc.getGetWeekMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getGetWeekMethod = ScheduleGrpc.getGetWeekMethod) == null) {
          ScheduleGrpc.getGetWeekMethod = getGetWeekMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Week>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetWeek"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Week.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("GetWeek"))
              .build();
        }
      }
    }
    return getGetWeekMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Shift,
      app.suture.proto.Shift> getSaveShiftMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveShift",
      requestType = app.suture.proto.Shift.class,
      responseType = app.suture.proto.Shift.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Shift,
      app.suture.proto.Shift> getSaveShiftMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Shift, app.suture.proto.Shift> getSaveShiftMethod;
    if ((getSaveShiftMethod = ScheduleGrpc.getSaveShiftMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getSaveShiftMethod = ScheduleGrpc.getSaveShiftMethod) == null) {
          ScheduleGrpc.getSaveShiftMethod = getSaveShiftMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Shift, app.suture.proto.Shift>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveShift"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Shift.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Shift.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("SaveShift"))
              .build();
        }
      }
    }
    return getSaveShiftMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getDropShiftMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DropShift",
      requestType = app.suture.proto.Id.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Id,
      app.suture.proto.Empty> getDropShiftMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Id, app.suture.proto.Empty> getDropShiftMethod;
    if ((getDropShiftMethod = ScheduleGrpc.getDropShiftMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getDropShiftMethod = ScheduleGrpc.getDropShiftMethod) == null) {
          ScheduleGrpc.getDropShiftMethod = getDropShiftMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Id, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DropShift"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("DropShift"))
              .build();
        }
      }
    }
    return getDropShiftMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Published> getPublishWeekMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PublishWeek",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Published.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Published> getPublishWeekMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Published> getPublishWeekMethod;
    if ((getPublishWeekMethod = ScheduleGrpc.getPublishWeekMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getPublishWeekMethod = ScheduleGrpc.getPublishWeekMethod) == null) {
          ScheduleGrpc.getPublishWeekMethod = getPublishWeekMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Published>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PublishWeek"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Published.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("PublishWeek"))
              .build();
        }
      }
    }
    return getPublishWeekMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.TimeOffList> getListTimeOffMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListTimeOff",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.TimeOffList.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.TimeOffList> getListTimeOffMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.TimeOffList> getListTimeOffMethod;
    if ((getListTimeOffMethod = ScheduleGrpc.getListTimeOffMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getListTimeOffMethod = ScheduleGrpc.getListTimeOffMethod) == null) {
          ScheduleGrpc.getListTimeOffMethod = getListTimeOffMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.TimeOffList>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListTimeOff"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.TimeOffList.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("ListTimeOff"))
              .build();
        }
      }
    }
    return getListTimeOffMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.TimeOff,
      app.suture.proto.TimeOff> getAskTimeOffMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AskTimeOff",
      requestType = app.suture.proto.TimeOff.class,
      responseType = app.suture.proto.TimeOff.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.TimeOff,
      app.suture.proto.TimeOff> getAskTimeOffMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.TimeOff, app.suture.proto.TimeOff> getAskTimeOffMethod;
    if ((getAskTimeOffMethod = ScheduleGrpc.getAskTimeOffMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getAskTimeOffMethod = ScheduleGrpc.getAskTimeOffMethod) == null) {
          ScheduleGrpc.getAskTimeOffMethod = getAskTimeOffMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.TimeOff, app.suture.proto.TimeOff>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AskTimeOff"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.TimeOff.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.TimeOff.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("AskTimeOff"))
              .build();
        }
      }
    }
    return getAskTimeOffMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Decision,
      app.suture.proto.Empty> getDecideTimeOffMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DecideTimeOff",
      requestType = app.suture.proto.Decision.class,
      responseType = app.suture.proto.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Decision,
      app.suture.proto.Empty> getDecideTimeOffMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Decision, app.suture.proto.Empty> getDecideTimeOffMethod;
    if ((getDecideTimeOffMethod = ScheduleGrpc.getDecideTimeOffMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getDecideTimeOffMethod = ScheduleGrpc.getDecideTimeOffMethod) == null) {
          ScheduleGrpc.getDecideTimeOffMethod = getDecideTimeOffMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Decision, app.suture.proto.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DecideTimeOff"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Decision.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("DecideTimeOff"))
              .build();
        }
      }
    }
    return getDecideTimeOffMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Flow> getGetFlowMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetFlow",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Flow.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Flow> getGetFlowMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Flow> getGetFlowMethod;
    if ((getGetFlowMethod = ScheduleGrpc.getGetFlowMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getGetFlowMethod = ScheduleGrpc.getGetFlowMethod) == null) {
          ScheduleGrpc.getGetFlowMethod = getGetFlowMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Flow>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetFlow"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Flow.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("GetFlow"))
              .build();
        }
      }
    }
    return getGetFlowMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Pulse> getGetPulseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPulse",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Pulse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Pulse> getGetPulseMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Pulse> getGetPulseMethod;
    if ((getGetPulseMethod = ScheduleGrpc.getGetPulseMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getGetPulseMethod = ScheduleGrpc.getGetPulseMethod) == null) {
          ScheduleGrpc.getGetPulseMethod = getGetPulseMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Pulse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPulse"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Pulse.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("GetPulse"))
              .build();
        }
      }
    }
    return getGetPulseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Load> getGetLoadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLoad",
      requestType = app.suture.proto.Find.class,
      responseType = app.suture.proto.Load.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.Find,
      app.suture.proto.Load> getGetLoadMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.Find, app.suture.proto.Load> getGetLoadMethod;
    if ((getGetLoadMethod = ScheduleGrpc.getGetLoadMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getGetLoadMethod = ScheduleGrpc.getGetLoadMethod) == null) {
          ScheduleGrpc.getGetLoadMethod = getGetLoadMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.Find, app.suture.proto.Load>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLoad"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Find.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.Load.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("GetLoad"))
              .build();
        }
      }
    }
    return getGetLoadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<app.suture.proto.FillRequest,
      app.suture.proto.FillPlan> getFillDayMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "FillDay",
      requestType = app.suture.proto.FillRequest.class,
      responseType = app.suture.proto.FillPlan.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<app.suture.proto.FillRequest,
      app.suture.proto.FillPlan> getFillDayMethod() {
    io.grpc.MethodDescriptor<app.suture.proto.FillRequest, app.suture.proto.FillPlan> getFillDayMethod;
    if ((getFillDayMethod = ScheduleGrpc.getFillDayMethod) == null) {
      synchronized (ScheduleGrpc.class) {
        if ((getFillDayMethod = ScheduleGrpc.getFillDayMethod) == null) {
          ScheduleGrpc.getFillDayMethod = getFillDayMethod =
              io.grpc.MethodDescriptor.<app.suture.proto.FillRequest, app.suture.proto.FillPlan>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FillDay"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.FillRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  app.suture.proto.FillPlan.getDefaultInstance()))
              .setSchemaDescriptor(new ScheduleMethodDescriptorSupplier("FillDay"))
              .build();
        }
      }
    }
    return getFillDayMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ScheduleStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ScheduleStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ScheduleStub>() {
        @java.lang.Override
        public ScheduleStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ScheduleStub(channel, callOptions);
        }
      };
    return ScheduleStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static ScheduleBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ScheduleBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ScheduleBlockingV2Stub>() {
        @java.lang.Override
        public ScheduleBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ScheduleBlockingV2Stub(channel, callOptions);
        }
      };
    return ScheduleBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ScheduleBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ScheduleBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ScheduleBlockingStub>() {
        @java.lang.Override
        public ScheduleBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ScheduleBlockingStub(channel, callOptions);
        }
      };
    return ScheduleBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ScheduleFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ScheduleFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ScheduleFutureStub>() {
        @java.lang.Override
        public ScheduleFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ScheduleFutureStub(channel, callOptions);
        }
      };
    return ScheduleFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Clinics, rooms, staff and the calendar.
   * </pre>
   */
  public interface AsyncService {

    /**
     */
    default void listClinics(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.Clinics> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListClinicsMethod(), responseObserver);
    }

    /**
     */
    default void getClinic(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.ClinicFile> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetClinicMethod(), responseObserver);
    }

    /**
     */
    default void saveClinic(app.suture.proto.Clinic request,
        io.grpc.stub.StreamObserver<app.suture.proto.Clinic> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveClinicMethod(), responseObserver);
    }

    /**
     */
    default void addClosedDay(app.suture.proto.ClosedDay request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddClosedDayMethod(), responseObserver);
    }

    /**
     */
    default void removeClosedDay(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRemoveClosedDayMethod(), responseObserver);
    }

    /**
     */
    default void getCalendar(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Calendar> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCalendarMethod(), responseObserver);
    }

    /**
     */
    default void getMonth(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Month> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMonthMethod(), responseObserver);
    }

    /**
     */
    default void getAppointment(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Appointment> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAppointmentMethod(), responseObserver);
    }

    /**
     */
    default void listForPatient(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Calendar> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListForPatientMethod(), responseObserver);
    }

    /**
     */
    default void findSlots(app.suture.proto.SlotRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Slots> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindSlotsMethod(), responseObserver);
    }

    /**
     */
    default void book(app.suture.proto.BookRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Appointment> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBookMethod(), responseObserver);
    }

    /**
     */
    default void move(app.suture.proto.MoveRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Appointment> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMoveMethod(), responseObserver);
    }

    /**
     */
    default void setStatus(app.suture.proto.StatusChange request,
        io.grpc.stub.StreamObserver<app.suture.proto.Appointment> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetStatusMethod(), responseObserver);
    }

    /**
     */
    default void listWaiting(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Waiting> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListWaitingMethod(), responseObserver);
    }

    /**
     */
    default void addWaiting(app.suture.proto.WaitingRow request,
        io.grpc.stub.StreamObserver<app.suture.proto.WaitingRow> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddWaitingMethod(), responseObserver);
    }

    /**
     */
    default void dropWaiting(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDropWaitingMethod(), responseObserver);
    }

    /**
     */
    default void listStaff(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.StaffList> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListStaffMethod(), responseObserver);
    }

    /**
     */
    default void getStaff(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.StaffFile> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetStaffMethod(), responseObserver);
    }

    /**
     */
    default void saveStaff(app.suture.proto.StaffMember request,
        io.grpc.stub.StreamObserver<app.suture.proto.StaffMember> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveStaffMethod(), responseObserver);
    }

    /**
     */
    default void getWeek(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Week> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetWeekMethod(), responseObserver);
    }

    /**
     */
    default void saveShift(app.suture.proto.Shift request,
        io.grpc.stub.StreamObserver<app.suture.proto.Shift> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveShiftMethod(), responseObserver);
    }

    /**
     */
    default void dropShift(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDropShiftMethod(), responseObserver);
    }

    /**
     */
    default void publishWeek(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Published> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPublishWeekMethod(), responseObserver);
    }

    /**
     */
    default void listTimeOff(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.TimeOffList> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListTimeOffMethod(), responseObserver);
    }

    /**
     */
    default void askTimeOff(app.suture.proto.TimeOff request,
        io.grpc.stub.StreamObserver<app.suture.proto.TimeOff> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAskTimeOffMethod(), responseObserver);
    }

    /**
     */
    default void decideTimeOff(app.suture.proto.Decision request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDecideTimeOffMethod(), responseObserver);
    }

    /**
     */
    default void getFlow(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Flow> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetFlowMethod(), responseObserver);
    }

    /**
     */
    default void getPulse(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Pulse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPulseMethod(), responseObserver);
    }

    /**
     */
    default void getLoad(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Load> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLoadMethod(), responseObserver);
    }

    /**
     */
    default void fillDay(app.suture.proto.FillRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.FillPlan> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFillDayMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service Schedule.
   * <pre>
   * Clinics, rooms, staff and the calendar.
   * </pre>
   */
  public static abstract class ScheduleImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ScheduleGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service Schedule.
   * <pre>
   * Clinics, rooms, staff and the calendar.
   * </pre>
   */
  public static final class ScheduleStub
      extends io.grpc.stub.AbstractAsyncStub<ScheduleStub> {
    private ScheduleStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ScheduleStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ScheduleStub(channel, callOptions);
    }

    /**
     */
    public void listClinics(app.suture.proto.Empty request,
        io.grpc.stub.StreamObserver<app.suture.proto.Clinics> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListClinicsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getClinic(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.ClinicFile> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetClinicMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void saveClinic(app.suture.proto.Clinic request,
        io.grpc.stub.StreamObserver<app.suture.proto.Clinic> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveClinicMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addClosedDay(app.suture.proto.ClosedDay request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddClosedDayMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void removeClosedDay(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRemoveClosedDayMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCalendar(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Calendar> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCalendarMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getMonth(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Month> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMonthMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAppointment(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Appointment> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAppointmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listForPatient(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Calendar> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListForPatientMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findSlots(app.suture.proto.SlotRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Slots> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindSlotsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void book(app.suture.proto.BookRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Appointment> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBookMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void move(app.suture.proto.MoveRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.Appointment> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMoveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void setStatus(app.suture.proto.StatusChange request,
        io.grpc.stub.StreamObserver<app.suture.proto.Appointment> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listWaiting(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Waiting> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListWaitingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addWaiting(app.suture.proto.WaitingRow request,
        io.grpc.stub.StreamObserver<app.suture.proto.WaitingRow> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddWaitingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void dropWaiting(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDropWaitingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listStaff(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.StaffList> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListStaffMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getStaff(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.StaffFile> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetStaffMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void saveStaff(app.suture.proto.StaffMember request,
        io.grpc.stub.StreamObserver<app.suture.proto.StaffMember> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveStaffMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getWeek(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Week> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetWeekMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void saveShift(app.suture.proto.Shift request,
        io.grpc.stub.StreamObserver<app.suture.proto.Shift> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveShiftMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void dropShift(app.suture.proto.Id request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDropShiftMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void publishWeek(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Published> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPublishWeekMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listTimeOff(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.TimeOffList> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListTimeOffMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void askTimeOff(app.suture.proto.TimeOff request,
        io.grpc.stub.StreamObserver<app.suture.proto.TimeOff> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAskTimeOffMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void decideTimeOff(app.suture.proto.Decision request,
        io.grpc.stub.StreamObserver<app.suture.proto.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDecideTimeOffMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getFlow(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Flow> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetFlowMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getPulse(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Pulse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPulseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getLoad(app.suture.proto.Find request,
        io.grpc.stub.StreamObserver<app.suture.proto.Load> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetLoadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void fillDay(app.suture.proto.FillRequest request,
        io.grpc.stub.StreamObserver<app.suture.proto.FillPlan> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFillDayMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service Schedule.
   * <pre>
   * Clinics, rooms, staff and the calendar.
   * </pre>
   */
  public static final class ScheduleBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<ScheduleBlockingV2Stub> {
    private ScheduleBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ScheduleBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ScheduleBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public app.suture.proto.Clinics listClinics(app.suture.proto.Empty request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListClinicsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.ClinicFile getClinic(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetClinicMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Clinic saveClinic(app.suture.proto.Clinic request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSaveClinicMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty addClosedDay(app.suture.proto.ClosedDay request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getAddClosedDayMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty removeClosedDay(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getRemoveClosedDayMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Calendar getCalendar(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetCalendarMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Month getMonth(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetMonthMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Appointment getAppointment(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetAppointmentMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Calendar listForPatient(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListForPatientMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Slots findSlots(app.suture.proto.SlotRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getFindSlotsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Appointment book(app.suture.proto.BookRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getBookMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Appointment move(app.suture.proto.MoveRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getMoveMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Appointment setStatus(app.suture.proto.StatusChange request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSetStatusMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Waiting listWaiting(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListWaitingMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.WaitingRow addWaiting(app.suture.proto.WaitingRow request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getAddWaitingMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty dropWaiting(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDropWaitingMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.StaffList listStaff(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListStaffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.StaffFile getStaff(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetStaffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.StaffMember saveStaff(app.suture.proto.StaffMember request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSaveStaffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Week getWeek(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetWeekMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Shift saveShift(app.suture.proto.Shift request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSaveShiftMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty dropShift(app.suture.proto.Id request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDropShiftMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Published publishWeek(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getPublishWeekMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.TimeOffList listTimeOff(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListTimeOffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.TimeOff askTimeOff(app.suture.proto.TimeOff request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getAskTimeOffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty decideTimeOff(app.suture.proto.Decision request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDecideTimeOffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Flow getFlow(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetFlowMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Pulse getPulse(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetPulseMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Load getLoad(app.suture.proto.Find request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetLoadMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.FillPlan fillDay(app.suture.proto.FillRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getFillDayMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service Schedule.
   * <pre>
   * Clinics, rooms, staff and the calendar.
   * </pre>
   */
  public static final class ScheduleBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ScheduleBlockingStub> {
    private ScheduleBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ScheduleBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ScheduleBlockingStub(channel, callOptions);
    }

    /**
     */
    public app.suture.proto.Clinics listClinics(app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListClinicsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.ClinicFile getClinic(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetClinicMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Clinic saveClinic(app.suture.proto.Clinic request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveClinicMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty addClosedDay(app.suture.proto.ClosedDay request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddClosedDayMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty removeClosedDay(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRemoveClosedDayMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Calendar getCalendar(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCalendarMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Month getMonth(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMonthMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Appointment getAppointment(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAppointmentMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Calendar listForPatient(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListForPatientMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Slots findSlots(app.suture.proto.SlotRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindSlotsMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Appointment book(app.suture.proto.BookRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBookMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Appointment move(app.suture.proto.MoveRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMoveMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Appointment setStatus(app.suture.proto.StatusChange request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetStatusMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Waiting listWaiting(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListWaitingMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.WaitingRow addWaiting(app.suture.proto.WaitingRow request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddWaitingMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty dropWaiting(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDropWaitingMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.StaffList listStaff(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListStaffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.StaffFile getStaff(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetStaffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.StaffMember saveStaff(app.suture.proto.StaffMember request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveStaffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Week getWeek(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetWeekMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Shift saveShift(app.suture.proto.Shift request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveShiftMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty dropShift(app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDropShiftMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Published publishWeek(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPublishWeekMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.TimeOffList listTimeOff(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListTimeOffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.TimeOff askTimeOff(app.suture.proto.TimeOff request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAskTimeOffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Empty decideTimeOff(app.suture.proto.Decision request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDecideTimeOffMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Flow getFlow(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetFlowMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Pulse getPulse(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPulseMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.Load getLoad(app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetLoadMethod(), getCallOptions(), request);
    }

    /**
     */
    public app.suture.proto.FillPlan fillDay(app.suture.proto.FillRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFillDayMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service Schedule.
   * <pre>
   * Clinics, rooms, staff and the calendar.
   * </pre>
   */
  public static final class ScheduleFutureStub
      extends io.grpc.stub.AbstractFutureStub<ScheduleFutureStub> {
    private ScheduleFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ScheduleFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ScheduleFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Clinics> listClinics(
        app.suture.proto.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListClinicsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.ClinicFile> getClinic(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetClinicMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Clinic> saveClinic(
        app.suture.proto.Clinic request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveClinicMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> addClosedDay(
        app.suture.proto.ClosedDay request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddClosedDayMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> removeClosedDay(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRemoveClosedDayMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Calendar> getCalendar(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCalendarMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Month> getMonth(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMonthMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Appointment> getAppointment(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAppointmentMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Calendar> listForPatient(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListForPatientMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Slots> findSlots(
        app.suture.proto.SlotRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindSlotsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Appointment> book(
        app.suture.proto.BookRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBookMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Appointment> move(
        app.suture.proto.MoveRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMoveMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Appointment> setStatus(
        app.suture.proto.StatusChange request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetStatusMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Waiting> listWaiting(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListWaitingMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.WaitingRow> addWaiting(
        app.suture.proto.WaitingRow request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddWaitingMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> dropWaiting(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDropWaitingMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.StaffList> listStaff(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListStaffMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.StaffFile> getStaff(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetStaffMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.StaffMember> saveStaff(
        app.suture.proto.StaffMember request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveStaffMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Week> getWeek(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetWeekMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Shift> saveShift(
        app.suture.proto.Shift request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveShiftMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> dropShift(
        app.suture.proto.Id request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDropShiftMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Published> publishWeek(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPublishWeekMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.TimeOffList> listTimeOff(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListTimeOffMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.TimeOff> askTimeOff(
        app.suture.proto.TimeOff request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAskTimeOffMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Empty> decideTimeOff(
        app.suture.proto.Decision request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDecideTimeOffMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Flow> getFlow(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetFlowMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Pulse> getPulse(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPulseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.Load> getLoad(
        app.suture.proto.Find request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetLoadMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<app.suture.proto.FillPlan> fillDay(
        app.suture.proto.FillRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFillDayMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_CLINICS = 0;
  private static final int METHODID_GET_CLINIC = 1;
  private static final int METHODID_SAVE_CLINIC = 2;
  private static final int METHODID_ADD_CLOSED_DAY = 3;
  private static final int METHODID_REMOVE_CLOSED_DAY = 4;
  private static final int METHODID_GET_CALENDAR = 5;
  private static final int METHODID_GET_MONTH = 6;
  private static final int METHODID_GET_APPOINTMENT = 7;
  private static final int METHODID_LIST_FOR_PATIENT = 8;
  private static final int METHODID_FIND_SLOTS = 9;
  private static final int METHODID_BOOK = 10;
  private static final int METHODID_MOVE = 11;
  private static final int METHODID_SET_STATUS = 12;
  private static final int METHODID_LIST_WAITING = 13;
  private static final int METHODID_ADD_WAITING = 14;
  private static final int METHODID_DROP_WAITING = 15;
  private static final int METHODID_LIST_STAFF = 16;
  private static final int METHODID_GET_STAFF = 17;
  private static final int METHODID_SAVE_STAFF = 18;
  private static final int METHODID_GET_WEEK = 19;
  private static final int METHODID_SAVE_SHIFT = 20;
  private static final int METHODID_DROP_SHIFT = 21;
  private static final int METHODID_PUBLISH_WEEK = 22;
  private static final int METHODID_LIST_TIME_OFF = 23;
  private static final int METHODID_ASK_TIME_OFF = 24;
  private static final int METHODID_DECIDE_TIME_OFF = 25;
  private static final int METHODID_GET_FLOW = 26;
  private static final int METHODID_GET_PULSE = 27;
  private static final int METHODID_GET_LOAD = 28;
  private static final int METHODID_FILL_DAY = 29;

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
        case METHODID_LIST_CLINICS:
          serviceImpl.listClinics((app.suture.proto.Empty) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Clinics>) responseObserver);
          break;
        case METHODID_GET_CLINIC:
          serviceImpl.getClinic((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.ClinicFile>) responseObserver);
          break;
        case METHODID_SAVE_CLINIC:
          serviceImpl.saveClinic((app.suture.proto.Clinic) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Clinic>) responseObserver);
          break;
        case METHODID_ADD_CLOSED_DAY:
          serviceImpl.addClosedDay((app.suture.proto.ClosedDay) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_REMOVE_CLOSED_DAY:
          serviceImpl.removeClosedDay((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_GET_CALENDAR:
          serviceImpl.getCalendar((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Calendar>) responseObserver);
          break;
        case METHODID_GET_MONTH:
          serviceImpl.getMonth((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Month>) responseObserver);
          break;
        case METHODID_GET_APPOINTMENT:
          serviceImpl.getAppointment((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Appointment>) responseObserver);
          break;
        case METHODID_LIST_FOR_PATIENT:
          serviceImpl.listForPatient((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Calendar>) responseObserver);
          break;
        case METHODID_FIND_SLOTS:
          serviceImpl.findSlots((app.suture.proto.SlotRequest) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Slots>) responseObserver);
          break;
        case METHODID_BOOK:
          serviceImpl.book((app.suture.proto.BookRequest) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Appointment>) responseObserver);
          break;
        case METHODID_MOVE:
          serviceImpl.move((app.suture.proto.MoveRequest) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Appointment>) responseObserver);
          break;
        case METHODID_SET_STATUS:
          serviceImpl.setStatus((app.suture.proto.StatusChange) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Appointment>) responseObserver);
          break;
        case METHODID_LIST_WAITING:
          serviceImpl.listWaiting((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Waiting>) responseObserver);
          break;
        case METHODID_ADD_WAITING:
          serviceImpl.addWaiting((app.suture.proto.WaitingRow) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.WaitingRow>) responseObserver);
          break;
        case METHODID_DROP_WAITING:
          serviceImpl.dropWaiting((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_LIST_STAFF:
          serviceImpl.listStaff((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.StaffList>) responseObserver);
          break;
        case METHODID_GET_STAFF:
          serviceImpl.getStaff((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.StaffFile>) responseObserver);
          break;
        case METHODID_SAVE_STAFF:
          serviceImpl.saveStaff((app.suture.proto.StaffMember) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.StaffMember>) responseObserver);
          break;
        case METHODID_GET_WEEK:
          serviceImpl.getWeek((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Week>) responseObserver);
          break;
        case METHODID_SAVE_SHIFT:
          serviceImpl.saveShift((app.suture.proto.Shift) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Shift>) responseObserver);
          break;
        case METHODID_DROP_SHIFT:
          serviceImpl.dropShift((app.suture.proto.Id) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_PUBLISH_WEEK:
          serviceImpl.publishWeek((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Published>) responseObserver);
          break;
        case METHODID_LIST_TIME_OFF:
          serviceImpl.listTimeOff((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.TimeOffList>) responseObserver);
          break;
        case METHODID_ASK_TIME_OFF:
          serviceImpl.askTimeOff((app.suture.proto.TimeOff) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.TimeOff>) responseObserver);
          break;
        case METHODID_DECIDE_TIME_OFF:
          serviceImpl.decideTimeOff((app.suture.proto.Decision) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Empty>) responseObserver);
          break;
        case METHODID_GET_FLOW:
          serviceImpl.getFlow((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Flow>) responseObserver);
          break;
        case METHODID_GET_PULSE:
          serviceImpl.getPulse((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Pulse>) responseObserver);
          break;
        case METHODID_GET_LOAD:
          serviceImpl.getLoad((app.suture.proto.Find) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.Load>) responseObserver);
          break;
        case METHODID_FILL_DAY:
          serviceImpl.fillDay((app.suture.proto.FillRequest) request,
              (io.grpc.stub.StreamObserver<app.suture.proto.FillPlan>) responseObserver);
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
          getListClinicsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Empty,
              app.suture.proto.Clinics>(
                service, METHODID_LIST_CLINICS)))
        .addMethod(
          getGetClinicMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.ClinicFile>(
                service, METHODID_GET_CLINIC)))
        .addMethod(
          getSaveClinicMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Clinic,
              app.suture.proto.Clinic>(
                service, METHODID_SAVE_CLINIC)))
        .addMethod(
          getAddClosedDayMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.ClosedDay,
              app.suture.proto.Empty>(
                service, METHODID_ADD_CLOSED_DAY)))
        .addMethod(
          getRemoveClosedDayMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Empty>(
                service, METHODID_REMOVE_CLOSED_DAY)))
        .addMethod(
          getGetCalendarMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Calendar>(
                service, METHODID_GET_CALENDAR)))
        .addMethod(
          getGetMonthMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Month>(
                service, METHODID_GET_MONTH)))
        .addMethod(
          getGetAppointmentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Appointment>(
                service, METHODID_GET_APPOINTMENT)))
        .addMethod(
          getListForPatientMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Calendar>(
                service, METHODID_LIST_FOR_PATIENT)))
        .addMethod(
          getFindSlotsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.SlotRequest,
              app.suture.proto.Slots>(
                service, METHODID_FIND_SLOTS)))
        .addMethod(
          getBookMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.BookRequest,
              app.suture.proto.Appointment>(
                service, METHODID_BOOK)))
        .addMethod(
          getMoveMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.MoveRequest,
              app.suture.proto.Appointment>(
                service, METHODID_MOVE)))
        .addMethod(
          getSetStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.StatusChange,
              app.suture.proto.Appointment>(
                service, METHODID_SET_STATUS)))
        .addMethod(
          getListWaitingMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Waiting>(
                service, METHODID_LIST_WAITING)))
        .addMethod(
          getAddWaitingMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.WaitingRow,
              app.suture.proto.WaitingRow>(
                service, METHODID_ADD_WAITING)))
        .addMethod(
          getDropWaitingMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Empty>(
                service, METHODID_DROP_WAITING)))
        .addMethod(
          getListStaffMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.StaffList>(
                service, METHODID_LIST_STAFF)))
        .addMethod(
          getGetStaffMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.StaffFile>(
                service, METHODID_GET_STAFF)))
        .addMethod(
          getSaveStaffMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.StaffMember,
              app.suture.proto.StaffMember>(
                service, METHODID_SAVE_STAFF)))
        .addMethod(
          getGetWeekMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Week>(
                service, METHODID_GET_WEEK)))
        .addMethod(
          getSaveShiftMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Shift,
              app.suture.proto.Shift>(
                service, METHODID_SAVE_SHIFT)))
        .addMethod(
          getDropShiftMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Id,
              app.suture.proto.Empty>(
                service, METHODID_DROP_SHIFT)))
        .addMethod(
          getPublishWeekMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Published>(
                service, METHODID_PUBLISH_WEEK)))
        .addMethod(
          getListTimeOffMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.TimeOffList>(
                service, METHODID_LIST_TIME_OFF)))
        .addMethod(
          getAskTimeOffMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.TimeOff,
              app.suture.proto.TimeOff>(
                service, METHODID_ASK_TIME_OFF)))
        .addMethod(
          getDecideTimeOffMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Decision,
              app.suture.proto.Empty>(
                service, METHODID_DECIDE_TIME_OFF)))
        .addMethod(
          getGetFlowMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Flow>(
                service, METHODID_GET_FLOW)))
        .addMethod(
          getGetPulseMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Pulse>(
                service, METHODID_GET_PULSE)))
        .addMethod(
          getGetLoadMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.Find,
              app.suture.proto.Load>(
                service, METHODID_GET_LOAD)))
        .addMethod(
          getFillDayMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              app.suture.proto.FillRequest,
              app.suture.proto.FillPlan>(
                service, METHODID_FILL_DAY)))
        .build();
  }

  private static abstract class ScheduleBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ScheduleBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return app.suture.proto.ScheduleOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("Schedule");
    }
  }

  private static final class ScheduleFileDescriptorSupplier
      extends ScheduleBaseDescriptorSupplier {
    ScheduleFileDescriptorSupplier() {}
  }

  private static final class ScheduleMethodDescriptorSupplier
      extends ScheduleBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ScheduleMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (ScheduleGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ScheduleFileDescriptorSupplier())
              .addMethod(getListClinicsMethod())
              .addMethod(getGetClinicMethod())
              .addMethod(getSaveClinicMethod())
              .addMethod(getAddClosedDayMethod())
              .addMethod(getRemoveClosedDayMethod())
              .addMethod(getGetCalendarMethod())
              .addMethod(getGetMonthMethod())
              .addMethod(getGetAppointmentMethod())
              .addMethod(getListForPatientMethod())
              .addMethod(getFindSlotsMethod())
              .addMethod(getBookMethod())
              .addMethod(getMoveMethod())
              .addMethod(getSetStatusMethod())
              .addMethod(getListWaitingMethod())
              .addMethod(getAddWaitingMethod())
              .addMethod(getDropWaitingMethod())
              .addMethod(getListStaffMethod())
              .addMethod(getGetStaffMethod())
              .addMethod(getSaveStaffMethod())
              .addMethod(getGetWeekMethod())
              .addMethod(getSaveShiftMethod())
              .addMethod(getDropShiftMethod())
              .addMethod(getPublishWeekMethod())
              .addMethod(getListTimeOffMethod())
              .addMethod(getAskTimeOffMethod())
              .addMethod(getDecideTimeOffMethod())
              .addMethod(getGetFlowMethod())
              .addMethod(getGetPulseMethod())
              .addMethod(getGetLoadMethod())
              .addMethod(getFillDayMethod())
              .build();
        }
      }
    }
    return result;
  }
}
