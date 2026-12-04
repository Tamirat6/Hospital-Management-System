Hospital Management System — Class Diagram Documentation

Document type: UML Class Diagram Technical Documentation
Project: Hospital Management System
Diagram name in Enterprise Architect: Hospital Management System Class Diagram
Model file: HospitalManagementSystem.qea
Documentation version: 1.0


1. Introduction

1.1 Purpose of this document

This document explains the UML (Unified Modeling Language) class diagram for the Hospital Management System. It describes the classes represented in the Enterprise Architect model, the main attributes and operations of those classes, the relationships between classes, and the multiplicity values recorded at the ends of relationships.

The class diagram is a static view of the system. It describes the main data concepts and the structural connections between them. It does not, by itself, describe every user-interface screen, workflow step, database table, or implementation detail. The diagram is intended to help developers, analysts, testers, and project members understand the system structure before implementation.

1.2 Scope and source of truth

This documentation was prepared by inspecting the project’s HospitalManagementSystem.qea model and its existing class-diagram image. Where a relationship or multiplicity is explicitly recorded in the model, it is documented below. Where the model does not specify an end multiplicity, this document marks it as Not specified rather than assuming a value.

The current model contains 22 class elements: 21 named classes and one empty element named Class1. The named classes are User, Patient, Appointment, Doctor, Prescription, Medicine, MedicalRecord, Payment, Admin, Nurse, Department, LabTest, LabResult, Cashier, Hospital, Ward, Bed, Pharmacist, Receptionist, LaboratoryTechnician, and Ambulance.

Model consistency note: The earlier short Markdown file listed Insurance and Admission, but these two classes are not present in the inspected .qea model. The model contains an empty Class1 element instead. Before implementation or final submission, the team should either add and model Insurance and Admission in Enterprise Architect or remove them from any documentation that claims to describe the current model. The empty Class1 should also be renamed or removed.

1.3 How to read a UML class

A UML class is normally drawn as a rectangle with three compartments:

Class name — the name of the concept, for example Patient.

Attributes — the data held by the class, for example patientId: Integer.

Operations (methods) — the actions provided by the class, for example registerPatient().

A visibility symbol may appear before a member:

+ means public: accessible to other classes according to the design.

- means private: intended for internal use by the class.

# means protected: accessible to the class and its subclasses.

A type after a colon describes the expected kind of value. For example, amount: double represents a decimal numeric value, while appointmentDate: Date represents a date value.


2. Classes and Their Responsibilities

The following descriptions explain the responsibility suggested by each class name and by the attributes and operations recorded in the model. They are design interpretations, not proof that the functionality has already been implemented.

2.1 User

User is the common account class. It stores username, password, userId, and name. Its operations are login(): Boolean and logout(): void. The class provides a shared account concept for the subclasses connected to it by generalization. Password storage should use a secure password hash in an implementation; a plain-text password should never be stored.

2.2 Patient

Patient represents a person receiving hospital services. Its attributes are patientId, dateOfBirth, gende, phone, and address. Its operations are registerPatient(), updatePatient(), and viewMedicalHistory(). The model spells the gender attribute as gende; the team may correct it to gender in the model for consistency.

2.3 Doctor

Doctor represents a medical practitioner. Its attributes are doctorId, specialization, and licenseNumber. Its operations are diagnose(), prescribeMedicine(), and viewPatientHistory(). The model connects a doctor to appointments, prescriptions, medical records, and a department.

2.4 Admin

Admin represents an administrative user. It contains adminId and role. Its operations are addUser(), removeUser(), and viewReports(). It is modeled as a specialization of User.

2.5 Nurse

Nurse represents nursing staff. It contains nurseId, licenseNumber, and shift. Its operations are recordVitals(), updateNursingNote(), and viewAssignedPatients(). It is modeled as a specialization of User and is associated with patients and a department.

2.6 Appointment

Appointment represents a scheduled consultation or visit. It contains appointmentId, appointmentDate, appointmentTime, and status. Its operations are bookAppointment(), cancelAppointment(), and updateAppointment(). It is associated with one patient and one doctor according to the recorded multiplicities.

2.7 MedicalRecord

MedicalRecord represents clinical information recorded about a patient. It contains recordId, diagnosis, symptoms, treatment, and recordDate. Its operations are addRecord(), updateRecord(), and viewRecord(). The model connects it to a doctor and to a patient through an aggregation relationship.

2.8 Prescription

Prescription represents medicine instructions issued by a doctor. It contains prescriptionId, prescriptionDate, dosage, and instructions. Its operations are createPrescription(), updatePrescription(), and viewPrescription(). It is associated with a doctor and with medicine through a many-to-many association.

2.9 Medicine

Medicine represents a medicine item managed by the hospital. It contains medicineId, medicineName, quantity, and price. Its operations are checkAvailability(), updateQuantity(), and getPrice(). It is associated with prescriptions and pharmacists.

2.10 Payment

Payment represents a payment transaction. It contains paymentId, amount, paymentDate, and paymentStatus. Its operations are makePayment(), generateReceipt(), and checkPaymentStatus(). The current model associates a payment with a patient. A direct association between Cashier and Payment is not present in the inspected model.

2.11 Department

Department represents an organizational unit within the hospital. It contains departmentId, departmentName, and location. Its operations are addStaff(), removeStaff(), and viewStaff(). It is connected to doctors, nurses, and the hospital.

2.12 LabTest

LabTest represents a laboratory test requested for a patient. It contains testId, testName, and testStatus. Its operations are requestTest(), updateStatus(), and viewTest(). It is associated with a patient and a laboratory technician, and it has an aggregation relationship with LabResult.

2.13 LabResult

LabResult represents the result of a laboratory test. It contains resultId, resultValue, and resultDate. Its operations are recordResult(), updateResult(), and viewResult(). It is connected to LabTest by aggregation and to LaboratoryTechnician by association.

2.14 Cashier

Cashier represents a staff member responsible for payment processing. It contains cashierId, counterNumber, and shift. Its operations are processPayment(), generateReciept(), and viewPayment(). It is listed as a class in the model, but the inspected connector list does not show a relationship connecting it to Payment. The team should add that association if it is intended by the system requirements.

2.15 Hospital

Hospital represents the overall healthcare organization. It contains hospitalId, name, address, and phone. Its operations are registorDepartment(), updateHospitalInfo(), and viewDepartments(). It is connected to departments and ambulances. The model currently records an aggregation from Hospital to Ambulance; the Hospital–Department connector is an association without explicit multiplicity in the model.

2.16 Ward

Ward represents a hospital ward or patient-care unit. It contains wardId, wardName, and capacity. Its operations are admitPatient(), dischargePatient(), and checkAvailability(). It is connected to Bed by aggregation in the current model.

2.17 Bed

Bed represents a bed that may be assigned to a patient. It contains bedId, bedNumber, and status. Its operations are assignBed(), releaseBed(), and checkStatus(). The current model records a Ward–Bed aggregation, with one ward associated with one or more beds.

2.18 Pharmacist

Pharmacist represents a pharmacy professional. It contains pharmacistId, licenseNumbe, and shift. Its operations are dispenseMedicine(), checkStock(), and updateStock(). It is associated with Medicine. The model spells the license attribute as licenseNumbe; the team may correct it to licenseNumber.

2.19 Receptionist

Receptionist represents front-desk staff. It contains receptionistId, deskNumber, and shift. Its operations are registerPatient(), scheduleAppointment(), and updatePatientInfo(). It is associated with patients. The class is not connected to User by generalization in the current .qea model.

2.20 LaboratoryTechnician

LaboratoryTechnician represents a laboratory staff member. It contains technicianId, specialization, and licenseNumber. Its operations are performTest(), recordResult(), and updateTestStatus(). It is associated with both LabTest and LabResult.

2.21 Ambulance

Ambulance represents an emergency transport vehicle. It contains AmbulanceId, plateNumbe, and status. Its operations are checkAvailability(), assignAmbulance(), and updateStatus(). It is connected to Hospital through aggregation. The model spells the attributes AmbulanceId and plateNumbe; consistent naming such as ambulanceId and plateNumber is recommended.


3. UML Relationship Types Used in the Model

A relationship explains how two classes are structurally connected. The current model uses generalization, association, and aggregation.

3.1 Generalization (Inheritance)

Generalization represents an “is-a” relationship. A child class inherits common attributes and operations from a parent class. In a UML class diagram, it is drawn as a solid line with a hollow triangle pointing to the parent class.

In this model, the generalization connectors are:

Patient → User

Doctor → User

Admin → User

Nurse → User

The arrow direction is important: the hollow triangle points toward User, because User is the parent class. Generalization does not normally use multiplicity labels. The current model does not record Cashier, Pharmacist, Receptionist, or LaboratoryTechnician as subclasses of User; do not describe them as inherited classes unless those generalization connectors are added to the model.

3.2 Association

Association represents a general connection between two classes. It is usually drawn as a solid line. For example, a patient has appointments, and a doctor attends appointments. Multiplicity at each end explains how many instances at one end may be related to one instance at the opposite end.

Examples in this model include Patient–Appointment, Doctor–Appointment, and Patient–Payment.

3.3 Aggregation

Aggregation is a whole–part relationship in which the part can exist independently of the whole. It is drawn as a solid line with a hollow diamond at the whole (aggregate) end.

Examples recorded in this model include Hospital–Department, Hospital–Ambulance, Ward–Bed, Patient–MedicalRecord, and LabTest–LabResult. The model’s aggregation marker identifies the aggregate end; the relationship does not automatically mean that deleting the whole must delete the part.

3.4 Composition

Composition is a stronger whole–part relationship. It is drawn with a filled diamond at the whole end and normally means that the part’s lifecycle depends on the whole. No connector in the inspected model is typed as Composition. Although the earlier short documentation described Ward–Bed and Patient–MedicalRecord as composition, the current .qea file records these as Aggregation. This document therefore reports them as aggregation.


4. Multiplicity: Meaning and Interpretation

Multiplicity defines the number of instances allowed at one end of a relationship. It is written near the class end to which it applies.

Multiplicity

Meaning

1

Exactly one

0..1

Zero or one; optional

0..*

Zero or many

1..*

One or many

*

Many; commonly used as shorthand for 0..*

How to read it: if a Patient–Appointment relationship has 1 at the Patient end and 0..* at the Appointment end, each appointment is associated with exactly one patient, while one patient may have zero or many appointments.

A multiplicity shown at one end describes how many objects at that end can be connected to one object at the opposite end. It should not be read as a count of the class itself.

4.1 Relationship and multiplicity inventory

The following table reports the connectors stored in the current .qea model. “Not specified” means that the corresponding multiplicity is blank in the model.

#

Relationship

Type

Multiplicity at first class

Multiplicity at second class

1

Patient — User

Generalization

Not applicable

Not applicable

2

Doctor — User

Generalization

Not applicable

Not applicable

3

Admin — User

Generalization

Not applicable

Not applicable

4

Nurse — User

Generalization

Not applicable

Not applicable

5

Doctor — Department

Aggregation

Not specified

1

6

Nurse — Department

Aggregation

Not specified

1

7

Appointment — Patient

Association

0..*

1

8

Appointment — Doctor

Association

0..*

1

9

Payment — Patient

Association

0..*

1

10

Prescription — Doctor

Association

0..*

1

11

LabTest — Patient

Association

0..*

1

12

Nurse — Patient

Association

0..*

0..*

13

Doctor — MedicalRecord

Association

1

0..*

14

Medicine — Prescription

Association

0..*

0..*

15

LabResult — LabTest

Aggregation

Not specified

Not specified

16

MedicalRecord — Patient

Aggregation

Not specified

Not specified

17

Bed — Ward

Aggregation

1..*

1

18

Ambulance — Hospital

Aggregation

0..*

1

19

Pharmacist — Medicine

Association

0..*

1.. (stored value)

20

LaboratoryTechnician — LabResult

Association

1.. (stored value)

0..*

21

LaboratoryTechnician — LabTest

Association

1

0..*

22

Department — Hospital

Association

Not specified

Not specified

23

Receptionist — Patient

Association

1

0..*

Important note about 1..: the current model stores 1.. for the Pharmacist–Medicine and LaboratoryTechnician–LabResult connector ends. This is not a complete standard UML multiplicity range because the upper bound is missing. Confirm the intended upper bound with the project team and replace it with a complete value such as 1, 0..*, or 1..* as appropriate. This document preserves the stored value instead of silently changing the model.

4.2 Examples

Patient and Appointment: the model records 0..* at the Appointment end and 1 at the Patient end. This means each appointment belongs to one patient, and a patient can have many appointments or none.

Doctor and Appointment: each appointment is associated with one doctor, and one doctor may be associated with many appointments.

Patient and Payment: each payment is associated with one patient, while a patient can have zero or many payments.

Nurse and Patient: the multiplicity is 0..* at both ends. This represents a many-to-many association: a nurse may care for multiple patients, and a patient may be cared for by multiple nurses.

Prescription and Medicine: 0..* appears at both ends. A prescription can include multiple medicines, and a medicine can appear in multiple prescriptions. In a database implementation, this many-to-many relationship usually requires an intermediate entity/table, often called PrescriptionItem, to store dosage, quantity, and other prescription-specific details for each medicine.

Ward and Bed: the model records one or more beds for a ward and one ward at the opposite end. This represents a ward containing multiple beds. The model uses aggregation, not composition.


5. Design Observations and Recommended Improvements

The following points are recommendations for improving consistency. They are not claims that the current model already contains these features.

Complete missing multiplicities. Add explicit multiplicities to Hospital–Department, Patient–MedicalRecord, and LabTest–LabResult after confirming the business rules. The current model leaves these values unspecified.

Correct incomplete multiplicities. Replace the stored 1.. values in Pharmacist–Medicine and LaboratoryTechnician–LabResult with complete ranges.

Review Hospital–Department. The connector is currently Association, while the earlier short document called it Aggregation. Decide which relationship best represents the intended ownership and update the model and documentation consistently.

Review whole–part semantics. Ward–Bed, Patient–MedicalRecord, and LabTest–LabResult are Aggregation in the current model. Use Composition only if the part’s lifecycle truly depends on the whole.

Add missing staff relationships if required. Cashier has payment-related operations but no connector to Payment. If cashiers process payments in the system, add an association and define multiplicity.

Review user inheritance. Only Patient, Doctor, Admin, and Nurse inherit from User in the current model. If Cashier, Pharmacist, Receptionist, and LaboratoryTechnician also authenticate through the same account structure, consider connecting them to User.

Review missing domain classes. Insurance and Admission are named in the old Markdown file but are absent from the current .qea model. Add them only if they are in the agreed project scope.

Remove the empty Class1. Rename it to its intended domain concept or delete it from the diagram and model.

Use consistent names and spelling. Review gende, licenseNumbe, plateNumbe, registorDepartment, and generateReciept for consistent spelling and naming conventions.

Consider a prescription detail class. A separate PrescriptionItem class can hold per-medicine dosage, quantity, duration, and instructions instead of placing all details only on the prescription or medicine.

Consider an admission model. If the hospital tracks patient admission, ward assignment, bed assignment, admission date, and discharge date, an Admission class may make those events explicit. It is not currently part of the inspected model.


6. Conclusion

The Hospital Management System class diagram provides a structural model for user accounts, patients, doctors, appointments, prescriptions, medicines, payments, departments, laboratory activities, wards, beds, pharmacy staff, reception staff, and ambulances. It uses generalization to represent shared user behavior, association to represent connections between domain concepts, and aggregation to represent selected whole–part relationships.

Multiplicity is essential because it defines the permitted number of objects at each relationship end. The current model already specifies multiplicities for several important relationships, including Patient–Appointment, Doctor–Appointment, Patient–Payment, Nurse–Patient, Prescription–Medicine, and Ward–Bed. Some connectors still have missing or incomplete multiplicity values and should be reviewed before implementation.

The .qea Enterprise Architect file remains the authoritative model. If the class diagram changes, update this documentation and the exported diagram image so that all project artifacts describe the same design.


7. Model File and Diagram Image

Keep the documentation and exported diagram in the same folder:

ClassDiagram/
├── HospitalManagementSystem.qea
├── classDiagram.png
└── class-diagram.md

The diagram image can be displayed in this Markdown document with:

![Hospital Management System Class Diagram](classDiagram.png)

When the model is updated in Enterprise Architect, export a fresh diagram image and replace classDiagram.png. Then review the class list, relationships, and multiplicity table in this document.
