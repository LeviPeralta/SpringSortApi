package com.example.trabajolevi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.trabajolevi.dto.ErrorResponse;
import com.example.trabajolevi.dto.RequestCadena;
import com.example.trabajolevi.service.SortService;

@RestController//Configuracion de controlador (por tag)
@RequestMapping("/api/sort")
public class SortController {
      
       @Autowired
       SortService service;

    @PostMapping("/burbuja")
    public ResponseEntity<?> bubbleSort(@RequestBody RequestCadena request){
        try{
            if(request== null || request.getCadena().isBlank()){
            ErrorResponse error = new ErrorResponse();
            error.setError("La peticion es incorrecta");
            error.setDetail("Necesitamos que llenes los datos de la cadena");

            return ResponseEntity.badRequest().build();
        }

        String[] partes= request.getCadena().split(",");//Recibimos el String y lo convertimos en un arreglo de String
        int [] numeros = new int[partes.length]; // Declaracion de el arreglo de numeros
        for (int i = 0; i < partes.length; i++) { // Cada numero recibido se convierte en un numero entero
            try{ 
            numeros[i] = Integer.parseInt(partes[i]); //Los guarda en la posicion que estaban los numeros
            } catch(Exception e){
                ErrorResponse error = new ErrorResponse();
                error.setError("Error de datos, tiene que ser numeros: "+numeros[i]);
                error.setDetail(e.getMessage());
                return ResponseEntity.badRequest().body(error);
            }
        }
        return ResponseEntity.ok(service.sort(numeros));

        } catch(Exception e){
            ErrorResponse error = new ErrorResponse();
            error.setError("Error general");
            error.setDetail(e.getMessage());
            return  ResponseEntity.internalServerError().body(error);
        }

    }

    @PostMapping("/selection")
    public int[] SelectionSort(@RequestBody RequestCadena request){

        String[] partes= request.getCadena().split(",");//Recibimos el String y lo convertimos en un arreglo de String
        int [] numeros = new int[partes.length]; // Declaracion de el arreglo de numeros
        for (int i = 0; i < partes.length; i++) { // Cada numero recibido se convierte en un numero entero

            numeros[i] = Integer.parseInt(partes[i]); //Los guarda en la posicion que estaban los numeros
        }
        return service.selectionSort(numeros);
    }

    @PostMapping("/insertion")
    public int[] insertionSort(@RequestBody RequestCadena request){

        String[] partes= request.getCadena().split(",");//Recibimos el String y lo convertimos en un arreglo de String
        int [] numeros = new int[partes.length]; // Declaracion de el arreglo de numeros
        for (int i = 0; i < partes.length; i++) { // Cada numero recibido se convierte en un numero entero

            numeros[i] = Integer.parseInt(partes[i]); //Los guarda en la posicion que estaban los numeros
        }
        return service.insertionSort(numeros);
    }

}
