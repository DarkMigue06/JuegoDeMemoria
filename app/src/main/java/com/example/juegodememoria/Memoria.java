package com.example.juegodememoria;

import android.content.Context;
import android.os.CountDownTimer;
import android.widget.ImageButton;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Memoria
{
    private ImageButton[] ibArray;
    private int[] imgArray;
    private int backImg;
    private int[] posArray;
    private int carta1 = -1;
    private int carta2 = -1;
    private boolean comprobarCartas = false;
    private int[] todasImagenes;
    private Context context;

    public Memoria(Context context, ImageButton[] ibArray, int[] todasImagenes, int backImg)
    {
        this.context = context;
        this.ibArray = ibArray;
        this.todasImagenes = todasImagenes;
        this.backImg = backImg;
        this.posArray = new int[ibArray.length];
    }

    // Inicia el juego mezclando las cartas y asignándoles imágenes
    public void InitGame()
    {
        int cartas = ibArray.length;
        int parejas = cartas / 2;

        List<Integer> lista = new ArrayList<>();

        // Copia todas las imágenes disponibles a una lista
        for (int imagen : todasImagenes)
        {
            lista.add(imagen);
        }
        // Mezcla la lista para que el juego sea aleatorio
        Collections.shuffle(lista);

        // Contiene únicamente las imágenes necesarias para formar las parejas
        imgArray = new int[parejas];

        // Selecciona las primeras parejas de imágenes de la lista mezclada
        for (int i = 0; i < parejas; i++)
        {
            imgArray[i] = lista.get(i);
        }

        // Asigna dos cartas por imagen
        Integer[] array = new Integer[cartas];
        int indice = 0;

        // Crea las parejas: dos cartas con el mismo número
        for (int i = 0; i < parejas; i++)
        {
            array[indice++] = i;
            array[indice++] = i;
        }

        // Mezcla las posiciones para que queden aleatorias
        Collections.shuffle(Arrays.asList(array));

        // Guarda las posiciones finales
        for (int i = 0; i < cartas; i++)
        {
            posArray[i] = array[i];
        }

        // Pone todas las cartas boca abajo
        CleanImages();
    }

    // Coloca la imagen trasera en todas las cartas que no han sido acertadas
    public void CleanImages()
    {
        for (int i = 0; i < ibArray.length; i++)
        {
            if (posArray[i] == -1) // -1 significa que esa carta ya fue encontrada
            {
                ibArray[i].setImageResource(0); // Quita la imagen completamente
            }
            else
            {
                ibArray[i].setImageResource(backImg); // Imagen boca abajo
            }
        }
    }

    // Método que se ejecuta cuando el jugador descubre una carta
    public void DiscoverCard(int pos)
    {
        // Si estamos comparando cartas o si la carta ya está eliminada, no dejar tocar
        if (comprobarCartas || posArray[pos] == -1)
        {
            return;
        }

        // Evita que se toque la misma carta dos veces seguidas
        if (pos == carta1)
        {
            return;
        }

        // Muestra la imagen de la carta descubierta
        ibArray[pos].setImageResource(imgArray[posArray[pos]]);

        // Si es la primera carta que se destapa
        if (carta1 == -1)
        {
            carta1 = pos;
            return;
        }

        // Si llegamos aquí es porque ya había una carta descubierta
        carta2 = pos;
        comprobarCartas = true; // Bloquea nuevas pulsaciones

        // Si son iguales
        if (posArray[carta1] == posArray[carta2])
        {
            new CountDownTimer(500, 500)
            {
                @Override
                public void onTick(long l)
                {

                }

                @Override
                public void onFinish()
                {
                    // Marca ambas cartas como encontradas con -1
                    posArray[carta1] = -1;
                    posArray[carta2] = -1;

                    // Resetea valores para siguientes jugadas
                    carta1 = -1;
                    carta2 = -1;
                    comprobarCartas = false;

                    // Actualiza las imágenes
                    CleanImages();

                    // Si todas las cartas están encontradas, el juego termina
                    if (IsFinished())
                    {
                        Toast.makeText(context, "Has ganado", Toast.LENGTH_SHORT).show();
                    }
                }
            }.start();

        }
        else // Si no son iguales
        {
            new CountDownTimer(800, 800)
            {
                @Override
                public void onTick(long l)
                {

                }

                @Override
                public void onFinish()
                {
                    // Vuelve a poner las cartas boca abajo
                    CleanImages();

                    // Resetea las cartas descubiertas
                    carta1 = -1;
                    carta2 = -1;
                    comprobarCartas = false;
                }
            }.start();
        }
    }

    // Revisa si ya todas las cartas fueron encontradas (tienen -1)
    public boolean IsFinished()
    {
        for (int c : posArray)
        {
            if (c != -1) // Si alguna carta sigue en juego, todavía no termina
            {
                return false;
            }
        }
        return true;
    }
}
