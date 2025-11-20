package mx.edu.utez.gmuback.modules.user;

import lombok.AllArgsConstructor;
import mx.edu.utez.gmuback.modules.user.dto.UpdateUserDto;
import mx.edu.utez.gmuback.modules.user.dto.UserStudentDTO;
import mx.edu.utez.gmuback.utils.APIResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/gmu-api/user")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("")
    public ResponseEntity<APIResponse> findAll(){
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse> findById(@PathVariable("id") Long id){
        return userService.findById(id);
    }

    @PostMapping("")
    public ResponseEntity<APIResponse> saveUser(@RequestBody UserStudentDTO dto){
        return userService.saveUser(dto);
    }

    @PutMapping("")
    public ResponseEntity<APIResponse> updateUser(@RequestBody UpdateUserDto dto){
        return userService.updateUser(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse> deleteUser(@RequestBody UpdateUserDto dto){
        return userService.deleteUser(dto);
    }
}
