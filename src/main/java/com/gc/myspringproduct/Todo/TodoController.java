package com.gc.myspringproduct.Todo;

import java.lang.reflect.Method;
import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

//@Controller
@SessionAttributes("name")
public class TodoController {
    public TodoController(ToDoService todoservice) {
        super();
        this.toDoService = todoservice;

    }


    private ToDoService toDoService;

    @RequestMapping("list-todos")
    public String listAlltodos(ModelMap model) {
        String userName = getUserName(model);

        List<Todo> todos = toDoService.findByUsername(userName);

        model.addAttribute("todos", todos);
        return "todos";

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
        toDoService.addTodoData(userName, todo.getDescription(), todo.getTargetDate(), false);
        return "redirect:list-todos";

    }


    @RequestMapping(value = "delete-todo")
    public String deleteTodopage(@RequestParam int id) {
        toDoService.deleteById(id);
        return "redirect:list-todos";

    }

    @RequestMapping(value = "update-todo", method =  RequestMethod.GET)
    public String showUpdateTodopage(@RequestParam int id , ModelMap modelMap) {
     Todo todo =   toDoService.findById(id);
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
        toDoService.updateTodo(todo);
        return "redirect:list-todos";

    }
}
