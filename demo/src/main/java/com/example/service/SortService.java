package com.example.service;

import org.springframework.stereotype.Service;

//este es el corazon de la app en donde vive la logica de nuestra api
@Service
public class SortService {

    public int[] sort(int[] arr){
        int n = arr.length;
        boolean swapped=false;
        for (int i = 0; i < n-1; i++) {
            swapped=false;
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
}
