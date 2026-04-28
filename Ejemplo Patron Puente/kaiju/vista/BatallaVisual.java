package kaiju.vista;
import javax.swing.*;

import kaiju.comportamiento.AlientoAtomico;
import kaiju.modelo.Kaiju;
import kaiju.modelo.KaijuTerrestre;

import java.awt.*;

public class BatallaVisual extends JFrame {

    private Kaiju miKaiju;

    private JLabel lblImagen;
    private JLabel lblMensaje;
    private JTextArea txtLog;
    private JPanel panelBotones;
    

    public BatallaVisual() {
        setTitle("Simulador de Batalla Kaiju - Patrón Bridge");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(45, 45, 45));

        miKaiju = new KaijuTerrestre(new AlientoAtomico());

        inicializarComponentes();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void inicializarComponentes() {
        JPanel panelNorte = new JPanel(new GridLayout(2, 1));
        panelNorte.setOpaque(false);

        JLabel lblTitulo = new JLabel("SIMULADOR KAIJU", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Impact", Font.PLAIN, 32));
        lblTitulo.setForeground(Color.RED);

        lblMensaje = new JLabel("", SwingConstants.CENTER);
        lblMensaje.setFont(new Font("Arial", Font.BOLD, 16));
        lblMensaje.setForeground(Color.WHITE);

        panelNorte.add(lblTitulo);
        panelNorte.add(lblMensaje);
        add(panelNorte, BorderLayout.NORTH);

        lblImagen = new JLabel();
        actualizarImagen("kaiju\\recursos\\godzilla.png"); 
        lblImagen.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblImagen, BorderLayout.CENTER);

        JPanel panelSur = new JPanel(new BorderLayout());
        panelSur.setOpaque(false);

        txtLog = new JTextArea(5, 30);
        txtLog.setEditable(false);
        txtLog.setBackground(Color.BLACK);
        txtLog.setForeground(Color.GREEN);
        txtLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(txtLog);
        panelSur.add(scroll, BorderLayout.NORTH);

        panelBotones = new JPanel(new FlowLayout());
        panelBotones.setBackground(new Color(60, 60, 60));

        JButton btnRugir = new JButton("Rugir");
        JButton btnAtacar = new JButton("Atacar");
        JButton btnMutar = new JButton("Asimilar ADN (Puente)");

        estilizarBoton(btnRugir, Color.DARK_GRAY);
        estilizarBoton(btnAtacar, new Color(150, 0, 0));
        estilizarBoton(btnMutar, new Color(0, 100, 0));


        btnRugir.addActionListener(e -> {
    String sonido = miKaiju.rugir();
    escribirEnLog(miKaiju.getNombre() + ": " + sonido);
    reproducirSonido(miKaiju.getSonido());
    lblMensaje.setText("Rugido");
});

        btnAtacar.addActionListener(e -> {
    escribirEnLog(miKaiju.atacar());
    escribirEnLog(miKaiju.getNombre() + " ha iniciado un ataque.");
    lblMensaje.setText("Ataque");
});

        btnMutar.addActionListener(e -> {
    miKaiju = miKaiju.evolucionar();
    actualizarImagen(miKaiju.getImagen());
    reproducirSonido(miKaiju.getSonido());
    escribirEnLog(miKaiju.getMensaje());
    lblMensaje.setText(miKaiju.getMensaje());
});

        panelBotones.add(btnRugir);
        panelBotones.add(btnAtacar);
        panelBotones.add(btnMutar);
        panelSur.add(panelBotones, BorderLayout.CENTER);

        add(panelSur, BorderLayout.SOUTH);
    }

    private void estilizarBoton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
    }

    private void escribirEnLog(String texto) {
        txtLog.append("> " + texto + "\n");
    }

    private void actualizarImagen(String nombreArchivo) {
        try {
            ImageIcon icono = new ImageIcon(nombreArchivo);
            Image img = icono.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH);
            lblImagen.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            lblImagen.setText("Imagen no encontrada: " + nombreArchivo);
        }
    }

    private void reproducirSonido(String nombreArchivo) {
    try {
        java.io.File file = new java.io.File(nombreArchivo);
        if (file.exists()) {
            javax.sound.sampled.AudioInputStream audioStream = 
                javax.sound.sampled.AudioSystem.getAudioInputStream(file);
            javax.sound.sampled.Clip clip = javax.sound.sampled.AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } else {
            escribirEnLog("Error: No se encontró el audio " + nombreArchivo);
        }
    } catch (Exception e) {
        escribirEnLog("Error al reproducir sonido: " + e.getMessage());
    }
}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BatallaVisual());
    }
}