package ru.iFellow;

import org.springframework.web.bind.annotation.*;
import ru.iFellow.dto.User;

import java.util.ArrayList;
import java.util.List;


@RestController
public class UserController {
    private static List<User> users = new ArrayList<>();

    static  {
        users = new ArrayList<>();
        int currentId = 0;
        users.add(new User(currentId++, "Иван Иванов", "ivan@example.com"));
        users.add(new User(currentId++, "Петр Петров", "petr@example.com"));
    }


    // GET - получить пользователя по ID
    @GetMapping("/api/users/{id}")
    public Object getUserById(@PathVariable("id") Integer id) {
        User user = null;
        try {
            if (users.size() > id){
                user = users.get(id);
            }
        }
        catch (Exception ex){
            return ex.getMessage();
        }

        if (user == null)
            return "Пользователь не найден";
        else {
            return user;
        }
    }

    // POST - создать нового пользователя
    @PostMapping("/api/createUsers")
    public User createUser(@RequestBody User user) {
        users.add(user);
        return user;
    }


    @PatchMapping("/api/putUser/{id}")
    public User updateUser(@PathVariable("id") Integer id, @RequestBody User user){

        return new User();
    }
}

