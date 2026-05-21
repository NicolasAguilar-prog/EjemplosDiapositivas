/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.ups.frame;

import ec.edu.ups.clases.EsquemaRaton;
import ec.edu.ups.clases.InterrupcionesDeAccion;
import ec.edu.ups.clases.InterrupcionesDeElemento;
import ec.edu.ups.clases.InterrupcionesDeEnfoque;
import ec.edu.ups.clases.InterrupcionesDeRaton;
import ec.edu.ups.clases.InterrupcionesDeTeclado;
import ec.edu.ups.clases.InterrupcionesDeVentana;
import ec.edu.ups.clases.MiVentana;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Checkbox;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.List;
import java.awt.Panel;
import java.awt.Point;
import java.awt.TextField;

/**
 *
 * @author USER
 */
public class EjemploFrame {

    public static void main(String[] args) {

        /*
        MiVentana v1 = new MiVentana();
        MiVentana v2 = new MiVentana("Ventana 2");
        MiVentana v3 = new MiVentana("Ventana 3", 400, 200);

        /*
       MiVentana v2 = new MiVentana("Ventana 2", 400, 200, 400, 100);
        Frame miMarco = new Frame();
        miMarco.setSize(600, 400);
        miMarco.setTitle("Mi ventana de ejemplo");
        miMarco.setLocation(new Point(100,220));
        miMarco.setVisible(true);

       
       Frame miVentana = new Frame();
       //Creamos boton
       Button botonHola = new Button ("Hola");
       //Agregamos propiedades al boton
       miVentana.setSize(400, 200);
       miVentana.setTitle("Ventana con botón");
       miVentana.setVisible(true);
       //agregamos el boton a la ventana
       miVentana.add(botonHola);
       
       //VENTANA DE FLOW LAYOUT
        Frame miVentana = new Frame();
        FlowLayout posicionamientoSecuencial = new  FlowLayout(FlowLayout.LEFT);
        Panel miPanel = new Panel(posicionamientoSecuencial);
        Button botonSalir = new Button("X");
        Button botonCrecer = new Button("Crece");
        Button botonArea = new Button("Calcular área");
        Button botonPerimetro = new Button("Calcular Perimetro");
        miVentana.setSize(400, 200);
        miVentana.setTitle("Ventana con botones");
        miVentana.setVisible(true);
        miVentana.add(miPanel);
        miPanel.add(botonArea);
        miPanel.add(botonPerimetro);
        miPanel.add(botonSalir);
        miPanel.add(botonCrecer);

       
         Frame miMarco = new Frame();
         //PANELES
         Panel panelMenuNorte = new Panel();
         Panel panelGeneral = new Panel();
         //BORDERLAYOUT Y FLOW
         BorderLayout puntosCardinales = new BorderLayout();
         FlowLayout opcionesMenu = new FlowLayout();
         //BOTONES
         Button botonOpcion1 = new Button("Opción 1");
         Button botonOpcion2 = new Button("Opción 2");
         Button botonOpcion3 = new Button("Opción 3");
         Button botonSur = new Button("Sur");
         Button botonEste = new Button("Este");
         Button botonOeste = new Button("Oeste");
         Button botonCentro = new Button("Centro");
         
         //ASIGNACION DE LAYOUT
         panelGeneral.setLayout(puntosCardinales);
         panelMenuNorte.setLayout(opcionesMenu);
         //AGREGAMOS EL PANEL GENERAL
         miMarco.add(panelGeneral);
         //AL PANEL GENERAL AGREGAMOS EL MENU NORTE Y LO ASIGNAMOS  AL NORTE
         panelGeneral.add(panelMenuNorte, BorderLayout.NORTH);
         //AGREGAMOS 3 BOTONES AL MENU NORTE
         panelMenuNorte.add(botonOpcion1);
         panelMenuNorte.add(botonOpcion2);
         panelMenuNorte.add(botonOpcion3);
         //AL GENERAL LE AGREGAMOS LOS BOTONES Y LOS ASIGNAMOS A ALGUN LADO
         panelGeneral.add(botonSur, BorderLayout.SOUTH);
         panelGeneral.add(botonEste, BorderLayout.EAST);
         panelGeneral.add(botonOeste, BorderLayout.WEST);
         panelGeneral.add(botonCentro, BorderLayout.CENTER);
         //DAMOS TAMAÑO, VISIBILIDAD Y TITULO
         miMarco.setSize(400, 150);
         miMarco.setTitle("Ventana con BorderLayout");
         miMarco.setVisible(true);
       
         //AHORA CON GRID
         //CREAMOS LA VENTANA
            Frame miVentana = new Frame();
            //CREAMOS EL PANEL
            Panel miPanel = new Panel();
            //CREAMOS EL GRID
            GridLayout matriz = new GridLayout(2, 3);
            //ARREGLO DE 6 BOTONES
            Button[] botones = new Button[6];
            //CREAMOS LOS 6 BOTONES
            for (int i = 0; i < 6; i++)
            botones[i] = new Button("Botón " + i);
            //AL PANEL LE SETEAMOS EL GRID
            miPanel.setLayout(matriz);
            //CON EL FOR AGREGAMOS LOS 6 BOTONES AL PANEL
            for (int i = 0; i < 6; i++)
            miPanel.add(botones[i]);
            //AGREGAMOS EL PANEL A LA VENTANA
            miVentana.add(miPanel);
            //DAMOS TAMAÑO, VISIBILIDAD Y TITULO
            miVentana.setSize(300, 100);
            miVentana.setTitle("Ventana con GridLayout");
            miVentana.setVisible(true);
         */
        //EJEMPLO MOUSE LISTENER
        Frame miV = new Frame();

        Panel panelPrincipalMouse = new Panel(new GridLayout(3, 1));

        Panel panelTitulosMouse = new Panel(new FlowLayout());
        panelTitulosMouse.setBackground(Color.GRAY);

        Panel panelTextFieldsMouse = new Panel(new FlowLayout());

        Panel panelBotonesMouse = new Panel(new FlowLayout());

        Label titulo1 = new Label("Matemáticas", Label.CENTER);
        Label titulo2 = new Label("Ciencias", Label.CENTER);
        Label titulo3 = new Label("Lengua", Label.CENTER);

        TextField nombre = new TextField(10);
        TextField apellido = new TextField(10);
        TextField nacionalidad = new TextField(10);

        Button btn1 = new Button("Opción 1");
        Button btn2 = new Button("Opción 2");
        Button btn3 = new Button("Opción 3");
        Button btn4 = new Button("Cerrar");

        btn1.addMouseListener(new EsquemaRaton());
        btn2.addMouseListener(new EsquemaRaton());
        btn3.addMouseListener(new EsquemaRaton());
        btn4.addMouseListener(new EsquemaRaton());

        panelTitulosMouse.add(titulo1);
        panelTitulosMouse.add(titulo2);
        panelTitulosMouse.add(titulo3);

        panelTextFieldsMouse.add(nombre);
        panelTextFieldsMouse.add(apellido);
        panelTextFieldsMouse.add(nacionalidad);

        panelBotonesMouse.add(btn1);
        panelBotonesMouse.add(btn2);
        panelBotonesMouse.add(btn3);
        panelBotonesMouse.add(btn4);

        panelPrincipalMouse.add(panelTitulosMouse);
        panelPrincipalMouse.add(panelTextFieldsMouse);
        panelPrincipalMouse.add(panelBotonesMouse);

        miV.add(panelPrincipalMouse);

        miV.setSize(700, 300);
        miV.setTitle("Ventana");
        miV.setVisible(true);

        //EJEMPLO MOUSE ADAPTER
        final int NUM_OPCIONES = 12;

        Label mensaje = new Label("Mensaje asociado al botón pulsado");

        Button[] botones = new Button[NUM_OPCIONES];

        for (int i = 0; i < NUM_OPCIONES; i++) {

            botones[i] = new Button("Opcion " + i);

            if (i < 10) {
                botones[i].setName("0" + i);
            } else {
                botones[i].setName(String.valueOf(i));
            }
        }

        Frame miVentanaa = new Frame("Prueba eventos de raton");

        Panel panelPrincipall = new Panel(new GridLayout(NUM_OPCIONES + 1, 1));

        panelPrincipall.add(mensaje);

        for (int i = 0; i < NUM_OPCIONES; i++) {
            panelPrincipall.add(botones[i]);
        }

        miVentanaa.add(panelPrincipall);

        miVentanaa.setSize(400, 600);
        miVentanaa.setVisible(true);

        for (int i = 0; i < NUM_OPCIONES; i++) {
            botones[i].addMouseListener(new InterrupcionesDeRaton(mensaje));
        }

        //EJEMPLO KEY ADAPTER
        Frame miVentanita = new Frame("Prueba eventos de raton");
        Panel miPanelito = new Panel();
        Button boton1 = new Button("Silencio");
        Button boton2 = new Button("Máquina de escribir");
        miPanelito.add(boton1);
        miPanelito.add(boton2);
        miVentanita.add(miPanelito);
        miVentanita.setSize(400, 400);
        miVentanita.setVisible(true);
        boton2.addKeyListener(new InterrupcionesDeTeclado());

        //EJEMPLO WINDOW LISTENER
        Frame miWindow = new Frame("Prueba eventos de ventana");
        miWindow.setSize(200, 100);
        miWindow.setVisible(true);
        Frame otraVentana = new Frame("Prueba eventos de ventana");
        otraVentana.setSize(100, 50);
        otraVentana.setLocation(200, 0);
        otraVentana.setVisible(true);
        miWindow.addWindowListener(new InterrupcionesDeVentana());
        otraVentana.addWindowListener(new InterrupcionesDeVentana());

        //EJEMPLO DE ACTION LISTENER
        Frame Windowsita = new Frame("Prueba eventos de acción");
        Panel Panelsitoo = new Panel(new GridLayout(3, 1));
        Button boton = new Button("Etiqueta del boton");
        TextField campoDeTexto = new TextField("Texto del campo 8");
        List listita = new List(3);
        listita.add("Opcion 1 de la lista");
        listita.add("Opcion 2 de la lista");
        listita.add("Opcion 3 de la lista");
        listita.add("Opcion 4 de la lista");
        Panelsitoo.add(boton);
        Panelsitoo.add(campoDeTexto);
        Panelsitoo.add(listita);
        boton.addActionListener(new InterrupcionesDeAccion());
        campoDeTexto.addActionListener(new InterrupcionesDeAccion());
        listita.addActionListener(new InterrupcionesDeAccion());

        Windowsita.add(Windowsita);
        Windowsita.setSize(400, 200);
        Windowsita.setVisible(true);

        //EJEMPLO DE FOCUS LISTENER
        Frame miVentane = new Frame("Prueba eventos de enfoque");
        Panel miPanell = new Panel();
        Button botonUno = new Button("Componente 1");
        Button botonDos = new Button("Componente 2");
        miPanell.add(botonUno);
        miPanell.add(botonDos);
        miVentane.add(miPanell);
        miVentane.setSize(300, 200);
        miVentane.setVisible(true);
        boton2.addFocusListener(new InterrupcionesDeEnfoque());

        //EJEMPLO DE ITEM LISTENER
        Frame miVentanota = new Frame("Prueba eventos de elemento");
        Panel miPanelsote = new Panel(new GridLayout(4, 1));
        Checkbox diesel = new Checkbox("Diesel", true);
        Checkbox farosXenon = new Checkbox("Faros de Xenon", false);
        Checkbox llantasAleacion = new Checkbox("Llantas de aleacion", false);
        Checkbox pinturaMetalizada = new Checkbox("Pintura Metalizada", true);
        miPanelsote.add(diesel);
        miPanelsote.add(farosXenon);
        miPanelsote.add(llantasAleacion);
        miPanelsote.add(pinturaMetalizada);
        diesel.addItemListener(new InterrupcionesDeElemento());
        farosXenon.addItemListener(new InterrupcionesDeElemento());
        llantasAleacion.addItemListener(new InterrupcionesDeElemento());
        pinturaMetalizada.addItemListener(new InterrupcionesDeElemento());
        miVentanota.add(miPanelsote);
        miVentanota.setSize(400, 200);
        miVentanota.setVisible(true);

    }
}
