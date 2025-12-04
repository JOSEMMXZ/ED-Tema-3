package com.josephsystems.elpcl;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

import java.util.Stack;
import java.util.LinkedList;
import java.util.Queue;

public class HelloController {

    @FXML private TextArea output;

    // ----- PILAS -----
    @FXML
    private void pilaEj1(){
        Stack<Integer> p = new Stack<>();
        p.push(10); p.push(20); p.push(30);
        Object Contenido;
        output.setText("Pila Ej1: Contenido: " + p);
    }

    @FXML
    private void pilaEj2(){
        Stack<String> p = new Stack<>();
        p.push("A"); p.push("B"); p.push("C");
        String top = p.pop();
        output.setText("Pila Ej2: Elemento retirado: " + top + " Pila final: " + p);
    }

    @FXML
    private void pilaEj3(){
        Stack<Integer> p = new Stack<>();
        p.push(5); p.push(8); p.push(2);
        int sum = p.stream().mapToInt(i->i).sum();
        output.setText("Pila Ej3: Suma: " + sum);
    }

    // ----- COLAS -----
    @FXML
    private void colaEj1(){
        Queue<Integer> q = new LinkedList<>();
        q.add(1); q.add(2); q.add(3);
        output.setText("Cola Ej1: Contenido: " + q);
    }

    @FXML
    private void colaEj2(){
        Queue<String> q = new LinkedList<>();
        q.add("Luis"); q.add("Ana"); q.add("Maria");
        String first = q.poll();
        output.setText("Cola Ej2: Atendido: " + first + " Cola final: " + q);
    }

    @FXML
    private void colaEj3(){
        Queue<Integer> q = new LinkedList<>();
        q.add(4); q.add(7); q.add(1);
        int size = q.size();
        output.setText("Cola Ej3: Tamaño: " + size);
    }

    // ----- LISTAS -----
    @FXML
    private void listaEj1(){
        LinkedList<String> l = new LinkedList<>();
        l.add("Rojo"); l.add("Verde"); l.add("Azul");
        output.setText("Lista Ej1: Contenido: " + l);
    }

    @FXML
    private void listaEj2(){
        LinkedList<Integer> l = new LinkedList<>();
        l.add(3); l.add(6); l.add(9);
        l.remove(1);
        output.setText("Lista Ej2: Después de eliminar posición 1: " + l);
    }

    @FXML
    private void listaEj3(){
        LinkedList<Integer> l = new LinkedList<>();
        l.add(10); l.add(20); l.add(30);
        int found = l.contains(20)?1:0;
        output.setText("Lista Ej3:¿Contiene 20? " + (found==1?"Sí":"No"));
    }
}