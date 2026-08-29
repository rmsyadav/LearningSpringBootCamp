package com.example.learningSpringBoot.mapper;

import com.example.learningSpringBoot.dto.StudentRequestDTO;
import com.example.learningSpringBoot.dto.StudentResponseDTO;
import com.example.learningSpringBoot.dto.StudentUpdateDTO;
import com.example.learningSpringBoot.entity.StudentEntity;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentRequestDTO toStudentDTO(StudentEntity student);

    @Mapping(target = "id", expression = "java(java.util.concurrent.ThreadLocalRandom.current().nextInt(1000000) + 1)")
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDate.now())")
    @Mapping(target = "updatedAt", expression = "java(java.time.LocalDate.now())")
    @Mapping(target = "deletedAt", expression = "java(null)")
    @Mapping(target = "isDeleted", expression = "java(Boolean.FALSE)")
    @Mapping(target = "status", expression = "java(com.example.learningSpringBoot.enums.studentEnums.Status.ACTIVE)")
    StudentEntity toStudentEntity(StudentRequestDTO studentRequestDTO);

    @Mapping(target = "createdAt", source = "createdAt", defaultValue = "java(java.time.LocalDate.now())")
    @Mapping(target = "updatedAt", source = "updatedAt", defaultValue = "java(java.time.LocalDate.now())")
    @Mapping(target = "status", source = "status", defaultValue = "ACTIVE")
    StudentResponseDTO toStudentResponseDTO(StudentEntity studentEntity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "updatedAt", expression = "java(java.time.LocalDate.now())")
    void updateStudentFromDTO(StudentUpdateDTO studentUpdateDTO, @MappingTarget StudentEntity studentEntity);
}
