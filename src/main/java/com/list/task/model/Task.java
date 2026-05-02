package com.list.task.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
public class Task {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String titulo;

	@Column(nullable = false)
	private String descripcion;

	@Column(nullable = false)
	private Boolean completada = false;

	@Column(nullable = false)
	private LocalDateTime fechaCreacion;

	@Column
	private LocalDateTime fechaCompletada;

	@PrePersist
	protected void onCreate() {
		fechaCreacion = LocalDateTime.now();
	}

	public Task() {}

	public Task(String titulo, String descripcion) {
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.completada = false;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Boolean getCompletada() {
		return completada;
	}

	public void setCompletada(Boolean completada) {
		this.completada = completada;
		if (completada) {
			this.fechaCompletada = LocalDateTime.now();
		} else {
			this.fechaCompletada = null;
		}
	}

	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public LocalDateTime getFechaCompletada() {
		return fechaCompletada;
	}

	public void setFechaCompletada(LocalDateTime fechaCompletada) {
		this.fechaCompletada = fechaCompletada;
	}
}
