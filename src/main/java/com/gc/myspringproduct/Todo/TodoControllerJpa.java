package com.gc.myspringproduct.Todo;

import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@SessionAttributes("name")
public class TodoControllerJpa {
    public TodoControllerJpa(TodoRepository  todoRepository) {
        super();
        this.todoRepository = todoRepository;

    }


    private TodoRepository todoRepository;

    @RequestMapping("list-todos")
    public String listAlltodos(ModelMap model) {
        try {
            String userName = getUserName(model);

            List<Todo> todos = todoRepository.findByUsername(userName);

            model.addAttribute("todos", todos);
            return "todos";
        }catch (Exception e) {
         return "redirect:add-todo"    ;

        }


    }


    @RequestMapping(value = "add-todo", method = RequestMethod.GET)
    public String showNewTodopage(ModelMap modelMap) {
        String userName = getUserName(modelMap);
        Todo todo = new Todo(0, userName, "", LocalDate.now().plusYears(1), false);
        modelMap.put("todo", todo);
        return "todo";

    }

    private static String getUserName(ModelMap modelMap) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }


    @RequestMapping(value = "add-todo", method = RequestMethod.POST)
    public String addNewTodopage(ModelMap modelMap, @Valid Todo todo, BindingResult result) {

        if (result.hasErrors()) {
            return "todo";
        }
        String userName = getUserName(modelMap);
        todo.setUsername(userName);
        todoRepository.save(todo);

//        toDoService.addTodoData(userName, todo.getDescription(), todo.getTargetDate(), todo.isDone());
        return "redirect:list-todos";

    }


    @RequestMapping(value = "delete-todo")
    public String deleteTodopage(@RequestParam int id) {
        todoRepository.deleteById(id);
        return "redirect:list-todos";

    }

    @RequestMapping(value = "update-todo", method =  RequestMethod.GET)
    public String showUpdateTodopage(@RequestParam int id , ModelMap modelMap) {


     Todo todo =   todoRepository.findById(id).get();
        modelMap.addAttribute("todo", todo);
        return "todo";

    }



    @RequestMapping(value = "update-todo", method = RequestMethod.POST)
    public String updateTodopage(ModelMap modelMap, @Valid Todo todo, BindingResult result) {

        if (result.hasErrors()) {
            return "todo";
        }
        String userName = getUserName(modelMap);
        todo.setUsername(userName);
        todo.setTargetDate(todo.getTargetDate());
        todoRepository.save(todo);
        return "redirect:list-todos";

    }
}
