package com.list.task.controller;

import com.list.task.model.Task;
import com.list.task.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tareas")
public class TaskController {

	@Autowired
	private TaskService taskService;

	@GetMapping
	public ResponseEntity<List<Task>> obtenerTodas() {
		List<Task> tareas = taskService.obtenerTodas();
		return ResponseEntity.ok(tareas);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Task> obtenerPorId(@PathVariable Long id) {
		Optional<Task> tarea = taskService.obtenerPorId(id);
		return tarea.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Task> crear(@RequestBody Task task) {
		Task nuevaTarea = taskService.crear(task);
		return ResponseEntity.status(HttpStatus.CREATED).body(nuevaTarea);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Task> actualizar(@PathVariable Long id, @RequestBody Task task) {
		Task tareaActualizada = taskService.actualizar(id, task);
		if (tareaActualizada != null) {
			return ResponseEntity.ok(tareaActualizada);
		}
		return ResponseEntity.notFound().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Long id) {
		Optional<Task> tarea = taskService.obtenerPorId(id);
		if (tarea.isPresent()) {
			taskService.eliminar(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
}
