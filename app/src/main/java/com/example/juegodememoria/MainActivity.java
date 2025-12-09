package com.example.juegodememoria;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity
{

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageButton[] ibArray = {
                findViewById(R.id.imageButton4),
                findViewById(R.id.imageButton5),
                findViewById(R.id.imageButton6),
                findViewById(R.id.imageButton7),
                findViewById(R.id.imageButton8),
                findViewById(R.id.imageButton9),
                findViewById(R.id.imageButton10),
                findViewById(R.id.imageButton11)
        };

        int[] todasImagenes ={
                R.drawable.carne,
                R.drawable.hamburguesa,
                R.drawable.huevo,
                R.drawable.jamon,
                R.drawable.pizza,
                R.drawable.queso,
                R.drawable.risotto,
                R.drawable.tocino,
                R.drawable.vaso
        };

        Memoria m = new Memoria(MainActivity.this,ibArray, todasImagenes, R.drawable.trasera);
        m.InitGame();

        // Recorre todos los botones para asignarles un clic
        for (int i = 0; i < ibArray.length; i++)
        {
            // Guarda en cada botón su propia posición (número)
            ibArray[i].setTag(i);

            // Esto se ejecutará cada vez que se toque un botón/carta
            ibArray[i].setOnClickListener(new View.OnClickListener()
            {
                @Override
                public void onClick(View v)
                {
                    // Obtiene la posición del botón que se tocó
                    int pos = (int) v.getTag();

                    // Le dice a la clase Memoria que se descubrió esa carta
                    m.DiscoverCard(pos);
                }
            });
        }
    }
}