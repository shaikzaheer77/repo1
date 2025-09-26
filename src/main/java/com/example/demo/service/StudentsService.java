package com.example.demo.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.StudentsDTO;
import com.example.demo.DTO.StudentsResponseDTO;
import com.example.demo.DTO.SubjectResponseDTO;
import com.example.demo.model.Receipt;
import com.example.demo.model.Students;
import com.example.demo.model.Subject;
import com.example.demo.repository.StudentsRepository;
import com.example.demo.repository.SubjectRepository;

@Service
public class StudentsService {

    @Autowired
    public StudentsRepository studentsrepository;

    @Autowired
    public SubjectRepository subjectrepository;

    public Students createStdentmarksmemo(StudentsDTO studentsDTO) {
        Students student = new Students();
        student.setStudentname(studentsDTO.getStudentname());
        student.setAge(studentsDTO.getAge());
        student.setHallticketno(studentsDTO.getHallticketno());

        List<Subject> subjects = new ArrayList();
        double totalMarks = 0;
        double totalPercentage = 0.0;
        double maxMarksPerSubject = 60;

        for (Subject subjectDTO : studentsDTO.getSubjectmemo()) {
            Subject subject = new Subject();
            subject.setSubjectname(subjectDTO.getSubjectname());
            subject.setMarks(subjectDTO.getMarks());
            
            double percentage = (subjectDTO.getMarks() / maxMarksPerSubject) * 100;
            subject.setSubjectpercentage(percentage); 
           
            subject.setStudents(student); 
            subjects.add(subject);
            totalMarks +=  subjectDTO.getMarks();
            totalPercentage += subjectDTO.getSubjectpercentage();
        }

        student.setSubjectmemo(subjects); 
        student.setTotalmarks(totalMarks);
        
        int maxTotalMarks = subjects.size() * 60;
        double totalpercentage = (totalMarks / maxTotalMarks) * 100;

        student.setTotalpercentage(totalpercentage);
        return studentsrepository.save(student); 
    }
    
   
    public List<StudentsResponseDTO> getAllStudents() {
        List<Students> studentsList = studentsrepository.findAll();
        List<StudentsResponseDTO> responseList = new ArrayList<>();

        for (Students student : studentsList) {
            StudentsResponseDTO dto = new StudentsResponseDTO();
            dto.setId(student.getId());
            dto.setStudentname(student.getStudentname());
            dto.setAge(student.getAge());
            dto.setHallticketno(student.getHallticketno());

            List<SubjectResponseDTO> subjectDTOs = new ArrayList<>();
            double totalMarks = 0;
            double maxMarksPerSubject = 60;

            for (Subject subject : student.getSubjectmemo()) {
                SubjectResponseDTO subjectDTO = new SubjectResponseDTO();
                subjectDTO.setSubjectname(subject.getSubjectname());
                subjectDTO.setMarks(subject.getMarks());

                double subjectPercentage = ((double)subject.getMarks() / maxMarksPerSubject) * 100;
                subjectDTO.setSubjectpercentage(subjectPercentage);
                subjectDTOs.add(subjectDTO);

                totalMarks += subject.getMarks();
            }

            double maxTotalMarks = subjectDTOs.size() * maxMarksPerSubject;
            double totalPercentage = (totalMarks / maxTotalMarks) * 100;

            dto.setTotalmarks(totalMarks);
            dto.setTotalpercentage(totalPercentage);
            dto.setSubjects(subjectDTOs);

            responseList.add(dto);
        }

        return responseList;
    }

    
    public List<StudentsResponseDTO> getStudentsByHallticketNo(long hallticketNo) {
        List<Students> students = studentsrepository.findByHallticketno(hallticketNo);

        List<StudentsResponseDTO> dtos = new ArrayList<>();
        for (Students student : students) {
            StudentsResponseDTO dto = new StudentsResponseDTO();
            dto.setId(student.getId());
            dto.setStudentname(student.getStudentname());
            dto.setAge(student.getAge());
            dto.setHallticketno(student.getHallticketno());

            List<SubjectResponseDTO> subjectDTOs = new ArrayList<>();
            double totalMarks = 0;
            double maxMarksPerSubject = 60;

            for (Subject subject : student.getSubjectmemo()) {
                SubjectResponseDTO subjectDTO = new SubjectResponseDTO();
                subjectDTO.setSubjectname(subject.getSubjectname());
                subjectDTO.setMarks(subject.getMarks());

                double subjectPercentage = ((double)subject.getMarks() / maxMarksPerSubject) * 100;
                subjectDTO.setSubjectpercentage(subjectPercentage);

                totalMarks += subject.getMarks();
                subjectDTOs.add(subjectDTO);
            }

            dto.setSubjects(subjectDTOs);
            dto.setTotalmarks(totalMarks);

            double maxTotalMarks = subjectDTOs.size() * maxMarksPerSubject;
            double totalPercentage = (totalMarks / maxTotalMarks) * 100;

            dto.setTotalpercentage(totalPercentage);

            dtos.add(dto);
        }

        return dtos;
    }

    public Optional<Students> getStudentsById(Long id) {
        return studentsrepository.findById(id);
    }

    public void deleteStudents(Long id) {
    	studentsrepository.deleteById(id);
    }
}

