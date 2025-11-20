package proyecto;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

public class InterfazProy extends javax.swing.JFrame {

    private ArrayList<String> datos  = new ArrayList();
    private ArrayList<String> memoria  = new ArrayList();
    private String[][] condicion;
    private int contt1;
    Encadenamiento me; // Remueve la instancia de Encadenamiento aquí

    public InterfazProy() {
        initComponents();
        textReglas.setLineWrap(true);
        setIconImage(new ImageIcon(getClass().getResource("/iconos/logo.png")).getImage());
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        // Inicializa la instancia de Encadenamiento con la matriz condicion
        me = new Encadenamiento(condicion);
    }
    
    private String[][] agregarHipotesis() {
        // Si la matriz condicion es null, la inicializa con una fila y 15 columnas
        if (condicion == null) {
            condicion = new String[1][15];
        }
    
        // Si se ha alcanzado el tamaño máximo de la matriz, agrega una fila
        if (contt1 == condicion.length) {
            // Crea una nueva matriz con una fila más
            String[][] nuevaMatriz = new String[condicion.length + 1][15];
            // Copia los datos de la matriz anterior a la nueva matriz
            for (int i = 0; i < condicion.length; i++) {
                System.arraycopy(condicion[i], 0, nuevaMatriz[i], 0, 15);
            }
            condicion = nuevaMatriz;
        }
        for (int j = 0; j < 14; j++) {
            condicion[contt1][j] = "";
        }
    
        // Pide al usuario la hipótesis para la regla actual
        String hipotesis = JOptionPane.showInputDialog("Ingrese la hipotesis: ");
        datos.add(hipotesis);
        // Añade la hipótesis en la posición 15
        condicion[contt1][14] = hipotesis;
        contt1++; // Incrementa el contador de filas
    
        // Muestra las hipótesis en la lista
        MostrarHipotesis();
        return condicion;
    
    }

    private void nuevaCondicion() {  
        String hipotesisSeleccionada = (String) listaHipotesis.getSelectedItem();
        int puntoIndex = hipotesisSeleccionada.indexOf(".");
        String numeroStr = hipotesisSeleccionada.substring(0, puntoIndex);
        int numero = Integer.parseInt(numeroStr) - 1;

        /*System.out.println("aaaa"+ hipotesisSeleccionada);
        System.out.println("bbbb"+ numero);
    
        for(int i=0;i<15;i++){
            System.out.println("AAAAA "+condicion[numero][i]);
        };
    
        System.out.println("");*/
        
        // Verifica que se haya seleccionado una hipótesis
        if(hipotesisSeleccionada!= null) {
            // Pide al usuario el dato para la nueva columna
            String dato = JOptionPane.showInputDialog("Ingrese el dato para la nueva columna: ");
        
            datos.add(dato);
            // Llena todas las casillas de la fila actual con ""
            // Suponiendo que "numero" es el número de columna donde quieres insertar el dato
            for (int i = 0; i < condicion[numero].length; i++) {
                // Busca la primera celda vacía en la columna "numero" y llena con el dato proporcionado
                if (condicion[numero][i] == null || condicion[numero][i].isEmpty()) {
                    condicion[numero][i] = dato;
                    break; // Sal del bucle después de llenar la primera celda vacía
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Seleccione una hipótesis de la lista.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void MostrarHipotesis(){
        String aux;
        listaHipotesis.clear();
        for (int i = 0; i < condicion.length; i++) {
            aux = (i+1 + ". " + condicion[i][14]);
            listaHipotesis.add(aux);
        }
        System.out.println("");
    }
    
    public void mostraM(){
        for (int i = 0; i < condicion.length; i++) {
            for (int j = 0; j < condicion[0].length; j++) {
                System.out.print(" \"" + condicion[i][j] + "\" ");
            }
            System.out.println("");
        }
        System.out.println("");
    }
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new InterfazProy().setVisible(true);
            }
        });
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane3 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnCrearHip = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        listaHipotesis = new java.awt.List();
        listaCondiciones = new java.awt.List();
        btnNuevaCon = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        textReglas = new javax.swing.JTextArea();
        jPanel3 = new javax.swing.JPanel();
        btnInferirAdelante = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        listaHechosSec = new java.awt.List();
        btnProcesar = new javax.swing.JButton();
        listaProcesoHechos = new java.awt.List();
        btnBorrarHec = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle(" nanoswarm IA");

        jLabel1.setText("Reglas");

        btnCrearHip.setText("Crear Hipotesis");
        btnCrearHip.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearHipActionPerformed(evt);
            }
        });

        jLabel2.setText("Hipotesis");

        jLabel3.setText("Condiciones");

        listaHipotesis.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                listaHipotesisMouseClicked(evt);
            }
        });

        btnNuevaCon.setText("Nueva condición");
        btnNuevaCon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevaConActionPerformed(evt);
            }
        });

        textReglas.setColumns(20);
        textReglas.setRows(5);
        jScrollPane1.setViewportView(textReglas);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnCrearHip)
                        .addGap(18, 18, 18)
                        .addComponent(btnNuevaCon))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 441, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(listaCondiciones, javax.swing.GroupLayout.PREFERRED_SIZE, 439, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(listaHipotesis, javax.swing.GroupLayout.PREFERRED_SIZE, 439, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2))))
                .addContainerGap(93, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(listaHipotesis, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addGap(7, 7, 7)
                        .addComponent(listaCondiciones, javax.swing.GroupLayout.DEFAULT_SIZE, 254, Short.MAX_VALUE))
                    .addComponent(jScrollPane1))
                .addGap(13, 13, 13)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCrearHip)
                    .addComponent(btnNuevaCon))
                .addContainerGap())
        );

        jTabbedPane3.addTab("Actualizar", jPanel1);

        btnInferirAdelante.setText("Inferencia hacia adelante");
        btnInferirAdelante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInferirAdelanteActionPerformed(evt);
            }
        });

        jLabel4.setText("Hechos seleccionados");

        btnProcesar.setText("Procesar");
        btnProcesar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProcesarActionPerformed(evt);
            }
        });

        btnBorrarHec.setText("Borrar hechos");
        btnBorrarHec.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBorrarHecActionPerformed(evt);
            }
        });

        jLabel5.setText("Proceso:");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnInferirAdelante)
                        .addGap(18, 18, 18)
                        .addComponent(btnProcesar)
                        .addGap(18, 18, 18)
                        .addComponent(btnBorrarHec))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(listaHechosSec, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 745, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(listaProcesoHechos, javax.swing.GroupLayout.PREFERRED_SIZE, 705, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(listaHechosSec, javax.swing.GroupLayout.DEFAULT_SIZE, 489, Short.MAX_VALUE)
                    .addComponent(listaProcesoHechos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBorrarHec)
                    .addComponent(btnProcesar)
                    .addComponent(btnInferirAdelante))
                .addGap(21, 21, 21))
        );

        jTabbedPane3.addTab("Inferencia Hacia Adelante", jPanel3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane3)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane3)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
   
    private void btnInferirAdelanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInferirAdelanteActionPerformed
        /*System.out.println("antes");
        mostraM();*/
        ArrayList<String> valoresPreguntados = new ArrayList<>();
        DefaultListModel<String> modeloLista = new DefaultListModel<>();
        for (String item : datos) {
            String valor = item.substring(0, item.indexOf("="));

            // Verificar si el valor ya ha sido preguntado
            if (!valoresPreguntados.contains(valor)) {
                Set<String> opciones = new HashSet<>(); // Usamos un Set para evitar duplicados

                // Buscar todas las opciones que corresponden al mismo valor antes del igual
                for (String dato : datos) {
                    if (dato.startsWith(valor + "=")) {
                        opciones.add(dato);
                    }
                }
                // Si hay opciones, preguntar al usuario
                if (!opciones.isEmpty()) {
                    String[] opcionesArray = opciones.toArray(new String[opciones.size()]);
                    // Crear lista desplegable con las opciones
                    JList<String> listaDesplegable = new JList<>(opcionesArray);
                    listaDesplegable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
                    // Mostrar lista desplegable en un JOptionPane
                    int opcionElegida = JOptionPane.showConfirmDialog(null, new JScrollPane(listaDesplegable), "¿Qué opción prefieres para " + valor + "?", JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

                    // Si el usuario elige una opción, agregarla a lista2 y memoria
                    if (opcionElegida == JOptionPane.OK_OPTION) {
                        String opcionUsuario = listaDesplegable.getSelectedValue();
                        listaHechosSec.add(opcionUsuario);
                        memoria.add(opcionUsuario);
                    }
                }

            // Agregar el valor a la lista de valores preguntados
            valoresPreguntados.add(valor);
            }
        }
    }//GEN-LAST:event_btnInferirAdelanteActionPerformed



    private void btnProcesarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProcesarActionPerformed
        if (datos.size() == 0) {
            JOptionPane.showMessageDialog(null, "Por favor, cargue las reglas", "Error", JOptionPane.ERROR_MESSAGE);
        }else{
            if(memoria.size() == 0){
                JOptionPane.showMessageDialog(null, "Por favor, seleccione los hechos", "Error", JOptionPane.ERROR_MESSAGE);
            }else{
                me.inferencias(contt1, condicion);
                me.condicionesPorLinea(condicion, contt1);
                me.encadenamientoHD(memoria, listaProcesoHechos, listaHechosSec, contt1);
            }
        }
    }//GEN-LAST:event_btnProcesarActionPerformed

    private void btnBorrarHecActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrarHecActionPerformed
        listaHechosSec.clear();
        listaProcesoHechos.clear();
        memoria = new ArrayList();
    }//GEN-LAST:event_btnBorrarHecActionPerformed

    private void btnCrearHipActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearHipActionPerformed
        agregarHipotesis();
    }//GEN-LAST:event_btnCrearHipActionPerformed

    private void listaHipotesisMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listaHipotesisMouseClicked
        listaCondiciones.clear();
        textReglas.setText("");
        String aux, aux2, cond, regla;
        aux= listaHipotesis.getSelectedItem();
        String[] partes = aux.split("\\."); // Divide la cadena en función del punto
        String numero = partes[0].trim(); // Obtiene la primera parte y elimina espacios en blanco
        int a = Integer.parseInt(numero)-1;
        for (int i = 0; i < 14; i++) {    
            aux2=condicion[a][i];
            if(aux2!=""){
                cond = (i+1 + ". " + condicion[a][i]);
                listaCondiciones.add(cond);
            }
        }
        
        regla = "SI ";
        int cont=0;
        for (int i = 0; i < 14; i++) {
            aux2 = condicion[a][i];
            if(aux2!=""){
                if(cont > 0){
                regla += " Y ";
            }
                cont++;
                regla += (condicion[a][i] +" ");
            }
        }
        regla += "ENTONCES " + condicion[a][14];
        textReglas.setText(regla);
    }//GEN-LAST:event_listaHipotesisMouseClicked

    private void btnNuevaConActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevaConActionPerformed
        nuevaCondicion();
    }//GEN-LAST:event_btnNuevaConActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBorrarHec;
    private javax.swing.JButton btnCrearHip;
    private javax.swing.JButton btnInferirAdelante;
    private javax.swing.JButton btnNuevaCon;
    private javax.swing.JButton btnProcesar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane3;
    private java.awt.List listaCondiciones;
    private java.awt.List listaHechosSec;
    private java.awt.List listaHipotesis;
    private java.awt.List listaProcesoHechos;
    private javax.swing.JTextArea textReglas;
    // End of variables declaration//GEN-END:variables

}