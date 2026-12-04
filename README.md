                               Description
<<<<<<< HEAD

The Hospital Management System (HMS) is -a software application designed to improve the
management of hospital activities by organizing patient registration, doctor information,
appointment scheduling, medical records, and billing. The system will allow authorized hospital
staff to manage patient information, doctors to access relevant patient records, and
administrators to oversee hospital operations. The main objective of the project is to reduce
paperwork, improve the accuracy and accessibility of information, save time, and make hospital
services more efficient. The system will be designed using UML diagrams, developed using Java,
managed collaboratively through Git and GitHub, and tested using JUnit.x

                               Actors
                                          Admin
                                           Receptionist
                                           Doctor
                                           Patient
                                           Cashier
                                           Nurse
                                           Pharmacist
                                           laboratory Technicial
                                           Payment System


                                  UML diagram
                                 A. Use Case Diagram

Example:  
.Admin → Manage Users ,Manage Doctors, Manage Hospital Information, View Reports, Manage System

.Receptionist → Register Patient ,Book Appointment ,Cancel Appointment, Search Patient ,Update patient information

.Doctor → View Patient Records, Diagnose Patient, Update Medical Records, Prescribe Medicine, View Appointments

.Nurse → View Patient Information, Update Medical Records, Monitor Patient, Manage Patient Care

.Cashier → Generate Bill, Process Payment, View Payment History, Print Receiptt

.Patient →Request Appointment, View Appointment, View Personal Information, View Medical History

. Pharmacist ->Manage Medicine, View Prescriptions, Dispense Medicine, Update Medicine Stock, Manage Medicine Inventory

. Laboratory Technician -> View Test Requests, Perform Laboratory Tests, Record Test Results, Update Test Results, Generate Laboratory Reports

.Payment System -> Verify Payment, Process Electronic Payment, Confirm Payment, Send Payment Status

                                   B. Activity Diagram

=======

The Hospital Management System (HMS) is -a software application designed to improve the
management of hospital activities by organizing patient registration, doctor information,
appointment scheduling, medical records, and billing. The system will allow authorized hospital
staff to manage patient information, doctors to access relevant patient records, and
administrators to oversee hospital operations. The main objective of the project is to reduce
paperwork, improve the accuracy and accessibility of information, save time, and make hospital
services more efficient. The system will be designed using UML diagrams, developed using Java,
managed collaboratively through Git and GitHub, and tested using JUnit.x

                               Actors
                                            Admin
                                           Receptionist
                                           Doctor
                                           Patient
                                           Cashier
                          UML diagram

A. Use Case Diagram
Example:  
.Admin → Manage Users  
.Receptionist → Register Patient  
.Receptionist → Book Appointment  
.Doctor → View Patient Records  
.Doctor → Update Medical Record  
.Cashier → Process Payment  
.Patient → Request Appointment
B. Activity Diagram
>>>>>>> origin/solomon
Example: patient Registration
.Start  
. Enter patient information  
. Validate information  
. Is the information valid?  
. If yes, save patient information.  
. If no, display an error.  
. End

                                         C.Sequence Diagram
           Example: patient Registration
<<<<<<< HEAD

@startuml

title Patient Registration Sequence Diagram

actor Receptionist

boundary PatientForm

control PatientController

entity Patient

database Database

Receptionist -> PatientForm: Enter patient information

PatientForm -> PatientController: Submit patient information

PatientController -> PatientController: Validate information

alt Information is valid

    PatientController -> Patient: Create patient object
    PatientController -> Database: Save patient data
    Database --> PatientController: Return success
    PatientController --> PatientForm: Display success message

else Information is invalid

    PatientController --> PatientForm: Display error message

end

PatientForm --> Receptionist: Show registration result

@enduml

                                          D:Class Diagram
                                            .User
                                            .  Admin
                                            .  Doctor
                                            .  Patient
                                            .  Receptionist
                                            .  Appointment
                                            .  MedicalRecord
                                            .  Bill
                                            .  Payment
                                            .  Prescription
                                            .  LaboratoryTest
                                            .  TestResult
                                            .  LaboratoryTechnician
                                            .  Pharmacist
=======
                      Receptionist → PatientForm → PatientController → Patient → Database
                                                         D:Class Diagram
                                                             .User
                                                             .  Admin
                                                             .  Doctor
                                                             .  Patient
                                                             .  Receptionist
                                                             .  Appointment
                                                             .  MedicalRecord
                                                             .  Bill
                                                             .  Payment
>>>>>>> origin/solomon

## Group Members

| No. | Name | ID  | Email | GitHub Link |
| --- | ---- | --- | ----- | ----------- |

| 1 | Tamirat Semagn | 0621/17 | arsenal.t2026@gmail.com | https://github.com/Tamirat6 |
| 2 | Selamawit Kindye | 0581/17 | selamkindye7@gmai.com | https://github.com/selamkindye |
| 3 | Mulat Berihun | 0482/17 |mulatberihun8@gmail.com | https://github.com/mulugeta212927|
| 4 | Alehegn Biset | 0865/17 | alehegnbiset1@gmail.com |https://github.com/alwa1921 |
| 5 | Solomon Tilahun | 0610/17 | solomontilahun411@gmail.com | https://github.com/solomontilahun411 |
| 6 | Nardos Getahun | 1741/17 | nardosgetahun12@gmail.com | https://github.com/nardi1227 |
<<<<<<< HEAD
=======

## Development Team

### Solomon Tilahun

- Role: Software Development Team Member
- Branch: solomon
- GitHub: https://github.com/solomontilahun411
>>>>>>> origin/solomon
