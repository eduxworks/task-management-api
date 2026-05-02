package com.list.task.service;

import com.list.task.model.Task;
import com.list.task.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

	@Autowired
	private TaskRepository taskRepository;

	public List<Task> obtenerTodas() {
		return taskRepository.findAll();
	}

	public Optional<Task> obtenerPorId(Long id) {
		return taskRepository.findById(id);
	}

	public Task crear(Task task) {
		return taskRepository.save(task);
	}

	public Task actualizar(Long id, Task taskActualizada) {
		Optional<Task> taskExistente = taskRepository.findById(id);
		if (taskExistente.isPresent()) {
			Task task = taskExistente.get();
			task.setTitulo(taskActualizada.getTitulo());
			task.setDescripcion(taskActualizada.getDescripcion());
			task.setCompletada(taskActualizada.getCompletada());
			return taskRepository.save(task);
		}
		return null;
	}

	public void eliminar(Long id) {
		taskRepository.deleteById(id);
	}
}
