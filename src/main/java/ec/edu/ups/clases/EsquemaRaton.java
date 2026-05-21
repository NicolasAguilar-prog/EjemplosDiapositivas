/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.clases;

import java.awt.Button;
import java.awt.Color;
import java.awt.Frame;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/**
 *
 * @author DELL
 */
public class EsquemaRaton implements MouseListener {

    @Override

    public void mouseClicked(MouseEvent evento) {

        Button boton = (Button) evento.getComponent();

        if (boton.getLabel().equals("Cerrar")) {

            Frame ventana;

            
            if (boton.getParent() instanceof Frame) {

                ventana = (Frame) boton.getParent();

            } else {

                ventana = (Frame) boton.getParent()
                        .getParent()
                        .getParent();
            }

            ventana.dispose();

        } else {

            int r = evento.getClickCount();

            System.out.println("Cantidad de veces presionado: " + r);

            Frame nueva = new Frame();

            nueva.setSize(500, 200);
            nueva.setTitle("Nueva ventana");

            Button cerrar = new Button("Cerrar");

            cerrar.addMouseListener(new EsquemaRaton());

            nueva.add(cerrar);

            nueva.setVisible(true);
        }
    }

    @Override
    public void mousePressed(MouseEvent evento
    ) {

    }

    @Override
    public void mouseReleased(MouseEvent evento
    ) {
    }

    @Override
    public void mouseEntered(MouseEvent evento
    ) {
        evento.getComponent().setBackground(Color.red);
    }

    @Override
    public void mouseExited(MouseEvent evento
    ) {
        evento.getComponent().
                setBackground(Color.gray);
    }
}
