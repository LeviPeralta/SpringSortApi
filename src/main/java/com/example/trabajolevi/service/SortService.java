package com.example.trabajolevi.service;

import org.springframework.stereotype.Service;
//Este es el corazon de la app en donde vive la logica de nuestra app
@Service
public class SortService {

    public int[] sort(int[] arr){
        int n = arr.length;
        boolean swapped=false;
        //Condicionamos con un for para que no se desborde que recorrra el arreglo
        for (int i = 0; i < n-1; i++) {
            swapped=false;
            //Con un for recorremos el arreglo y con el otro ordenamos todos
            //Esta vez que sea menor a i ya que ahora i tendra un valor despues de haberse recorrido n veces
            for (int j = 0; j < n-1-i; j++) {
                //Evalua si el valor actual es menor al que sigue
                if(arr[j] > arr[j+1]){
                    //Se realiza el intercambio, pasamos el valor original a una variable temporal
                    int temp=arr[j];
                    //La posición actual equivale a la siguiente
                    arr[j]=arr[j+1];
                    //La posición siguiente vale la posición original guardada en la variable temporal
                    arr[j+1]=temp;
                    swapped=true;
                }

            }
            if(!swapped){
                break;
            }
        }

        return arr;

        //Imprimimos el arreglo
        //System.out.println("Arreglo ordenado de menor a mayor");
        //System.out.println(Arrays.toString(arr));
    }

    // Busca el elemento más pequeño y lo pone al principio, repitiendo proceso
    public int[] selectionSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min_idx]) {
                    min_idx = j;
                }
            }
            // Intercambio (Swap)
            int temp = arr[min_idx];
            arr[min_idx] = arr[i];
            arr[i] = temp;
        }
        return arr;
    }

    // Construye el array ordenado uno a uno, moviendo elementos mayores hacia atrás
    public int[] insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;

            // Mover los elementos del arr[0..i-1] que son mayores que la 'key'
            // a una posición adelante de su posición actual
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
        return arr;
    }

}
