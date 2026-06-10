package Biblioteca_Modelo;

import java.time.LocalDate;
import java.util.Locale;

public class Prestamo {
    private int id;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private Usuario usuario;
    private Libro libro;

    public Prestamo(int id, Usuario usuario, Libro libro){
        this.id = id;
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now();
    }

    public int getId(){
        return id;
    }

    public LocalDate getFechaPrestamo(){
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion(){
        return fechaDevolucion;
    }

    public void realizarPrestamo(){
        if(libro.isDisponible()){
            libro.setDisponible(false);
            System.out.println("Titulo del libro: " + libro.getTitulo());
            System.out.println("Autor del libro: " + libro.getAutor());
            System.out.println("Nombre del usuario: " + usuario.getNombre());
            System.out.println("Fecha de prestamo: " + getFechaPrestamo());
            System.out.println("Prestamo realizado con exito");
        }
        else{
            System.out.println("El libro no esta disponible");
        }
    }

    public void devolverLibro(){
        libro.setDisponible(true);
        this.fechaDevolucion = LocalDate.now();
        System.out.println("Titulo del libro: " + libro.getTitulo());
        System.out.println("Autor del libro: " + libro.getAutor());
        System.out.println("Nombre del usuario: " + usuario.getNombre());
        System.out.println("Fecha de devolución: " + getFechaDevolucion());
        System.out.println("Libro devuelto con exito");
    }

}
