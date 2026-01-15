package com.gc.myspringproduct.Todo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import javax.validation.Valid;
import org.springframework.stereotype.Service;

@Service
public class ToDoService {
	private static List<Todo> todos = new ArrayList<>();

	private  static Integer id =0 ;
	static {
		todos.add(new Todo(++id, "Deep", "learn AWS 1", LocalDate.now().plusYears(1), false));

		todos.add(new Todo(++id, "Deep", "learn AWS", LocalDate.now().plusYears(1), false));
		todos.add(new Todo(++id, "Deep", "learn AWS", LocalDate.now().plusYears(1), false));
		todos.add(new Todo(++id, "Deep", "learn AWS", LocalDate.now().plusYears(1), false));

	}

	public List<Todo> findByUsername(String userName){
		Predicate<?super  Todo> predicate  = todo -> todo.getUsername().equals(userName);


		return todos.stream().filter(predicate).collect(Collectors.toList()) ;
	}

	public void addTodoData(String userName , String description , LocalDate localDate  ,boolean isActive){

		Todo todo  = new Todo(++id , userName,description, localDate,isActive);

		todos.add(todo);
	}

	public void deleteById(int id ) {
		Predicate<?super  Todo> predicate  = todo -> todo.getId() == id;
		todos.removeIf(predicate);
 	}

	public Todo findById(int id) {
		Predicate<?super  Todo> predicate  = todo -> todo.getId() == id;

		Todo todo  = todos.stream().filter(predicate).findFirst().get();

		return todo;

	}

	public void updateTodo(@Valid Todo todo) {
		deleteById(todo.getId());
		todos.add(todo);
	}
}
