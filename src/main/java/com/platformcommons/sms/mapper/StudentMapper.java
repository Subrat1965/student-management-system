package com.platformcommons.sms.mapper;

import com.platformcommons.sms.dto.AddressRequest;
import com.platformcommons.sms.dto.AddressResponse;
import com.platformcommons.sms.dto.StudentAdmissionRequest;
import com.platformcommons.sms.dto.StudentResponse;
import com.platformcommons.sms.entity.Address;
import com.platformcommons.sms.entity.Student;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Student toEntity(StudentAdmissionRequest request) {
        Student student = new Student();
        student.setName(request.getName());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setGender(request.getGender());
        student.setStudentCode(request.getStudentCode());
        if (request.getAddresses() != null) {
            request.getAddresses().stream()
                    .map(this::toAddress)
                    .forEach(student::addAddress);
        }
        return student;
    }

    public Address toAddress(AddressRequest request) {
        Address address = new Address();
        address.setType(request.getType());
        address.setLine1(request.getLine1());
        address.setLine2(request.getLine2());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPostalCode(request.getPostalCode());
        return address;
    }

    public StudentResponse toResponse(Student student) {
        StudentResponse response = new StudentResponse();
        response.setId(student.getId());
        response.setName(student.getName());
        response.setDateOfBirth(student.getDateOfBirth());
        response.setGender(student.getGender());
        response.setStudentCode(student.getStudentCode());
        response.setEmail(student.getEmail());
        response.setMobileNumber(student.getMobileNumber());
        response.setFatherName(student.getFatherName());
        response.setMotherName(student.getMotherName());
        response.setAddresses(toAddressResponses(student.getAddresses()));
        return response;
    }

    private List<AddressResponse> toAddressResponses(List<Address> addresses) {
        return addresses.stream().map(address -> {
            AddressResponse response = new AddressResponse();
            response.setId(address.getId());
            response.setType(address.getType());
            response.setLine1(address.getLine1());
            response.setLine2(address.getLine2());
            response.setCity(address.getCity());
            response.setState(address.getState());
            response.setPostalCode(address.getPostalCode());
            return response;
        }).toList();
    }
}
