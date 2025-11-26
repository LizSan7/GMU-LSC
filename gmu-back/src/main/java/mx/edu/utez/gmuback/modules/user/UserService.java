package mx.edu.utez.gmuback.modules.user;

import lombok.AllArgsConstructor;
import mx.edu.utez.gmuback.modules.rol.Role;
import mx.edu.utez.gmuback.modules.student.Student;
import mx.edu.utez.gmuback.modules.student.StudentRepository;
import mx.edu.utez.gmuback.modules.student.dto.StudentDTO;
import mx.edu.utez.gmuback.modules.user.dto.UpdateUserDto;
import mx.edu.utez.gmuback.modules.user.dto.UserDTO;
import mx.edu.utez.gmuback.modules.user.dto.UserStudentDTO;
import mx.edu.utez.gmuback.utils.APIResponse;
import mx.edu.utez.gmuback.utils.PasswordUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;

    private UserDTO convertEntityToDTO(User u){
        StudentDTO s = new StudentDTO(
                u.getStudent().getFullName(),
                u.getStudent().getMatricula()
        );

        return new UserDTO(
                u.getUsername(),
                u.getEmail(),
                s
        );
    }

    private List<UserDTO> convertEntitiesToDTOs(List<User> us){
        List<UserDTO> list = new ArrayList<>();
        for(User u : us){
            list.add(convertEntityToDTO(u));
        }
        return list;
    }

    @Transactional(readOnly = true)
    public ResponseEntity<APIResponse> findAll(){
        APIResponse body = new APIResponse(
                "Operación exitosa",
                convertEntitiesToDTOs(userRepository.findAll()),
                HttpStatus.OK
        );
        return new ResponseEntity<>(body, body.getStatus());
    }
    
    @Transactional(readOnly = true)
    public ResponseEntity<APIResponse> findById(Long id){
        APIResponse body = null;
        User found = userRepository.findById(id).orElse(null);
        
        if(found != null){
            body = new APIResponse("Operación exitosa", convertEntityToDTO(found), HttpStatus.OK);
        }else{
            body = new APIResponse("El usuario no existe", true, HttpStatus.NOT_FOUND);
        }
        
        return new ResponseEntity<>(body, body.getStatus());
    }
    
    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<APIResponse> saveUser(UserStudentDTO dto){
        APIResponse body = null;
        try{
            // Guardar usuario
            User u = new User();
            u.setRol(Role.STUDENT.getName());
            u.setUsername(dto.getUsername());
            u.setEmail(dto.getEmail());
            u.setPassword(PasswordUtils.generateEncodedPassword(dto.getUsername(), dto.getFullName()));

            u = userRepository.saveAndFlush(u);
            // Guardar con el estudiante
            // 2025gmu19-024700
            Student s = new Student();
            s.setFullName(dto.getFullName());
            s.setMatricula(generateMatricula());
            s.setUser(u);

            studentRepository.saveAndFlush(s);

            body = new APIResponse("Operación exitosa", u, HttpStatus.CREATED);

        }catch (Exception ex){
            ex.printStackTrace();
            body = new APIResponse("No se pudo registrar al usuario", true, HttpStatus.INTERNAL_SERVER_ERROR);

        }
        return new ResponseEntity<>(body, body.getStatus());
    }

    private String generateMatricula(){
        LocalDateTime now = LocalDateTime.now();
        return now.getYear() + "gmu" + now.getMonthValue() + "" + now.getDayOfMonth() + "-" + now.getHour() +"" + now.getMinute() + "" + now.getSecond();
    }


    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<APIResponse> updateUser(UpdateUserDto dto){
        APIResponse body = null;
        User found = userRepository.findById(dto.getId()).orElse(null);

        if(found != null){
            try{
                found.setEmail(dto.getEmail() != null ? dto.getEmail() : found.getEmail());
                found.setUsername(dto.getUsername() != null ? dto.getUsername() : found.getUsername());

                userRepository.saveAndFlush(found);

                body = new APIResponse("Operación exitosa", HttpStatus.OK);

            }catch (Exception ex){
                ex.printStackTrace();
                body = new APIResponse("No se pudo actualizar al usuario", true, HttpStatus.INTERNAL_SERVER_ERROR);

            }
        }else{
            body = new APIResponse("El usuario no existe", true, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(body, body.getStatus());
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<APIResponse> deleteUser(UpdateUserDto dto){
        APIResponse body = null;
        User found = userRepository.findById(dto.getId()).orElse(null);

        if(found != null){
            try{
                studentRepository.deleteById(found.getStudent().getId());
                userRepository.deleteById(found.getId());

                body = new APIResponse("Operación exitosa", HttpStatus.OK);

            }catch (Exception ex){
                ex.printStackTrace();
                body = new APIResponse("No se pudo eliminar al usuario", true, HttpStatus.INTERNAL_SERVER_ERROR);

            }
        }else{
            body = new APIResponse("El usuario no existe", true, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(body, body.getStatus());
    }

}
