# Hospital Management System --- Class Diagram

## Overview

UML class diagram for the Hospital Management System project.

## Diagram

![Hospital Management System Class Diagram](images/class-diagram.png)

## Classes

User, Patient, Doctor, Admin, Nurse, Appointment, MedicalRecord,
Prescription, Medicine, Payment, Department, LabTest, LabResult,
Cashier, Hospital, Ward, Bed, Pharmacist, Receptionist,
LaboratoryTechnician, Ambulance, Insurance, Admission.

## Relationships

-   Generalization: staff and patient classes inherit from User.
-   Association: Patient--Appointment, Doctor--Appointment,
    Patient--Payment.
-   Aggregation: Hospital--Department.
-   Composition: Ward--Bed, Patient--MedicalRecord.


