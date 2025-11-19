import dao.KsiazkaDAO;
import model.Ksiazka;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class KsiazkiApp extends JFrame {

    private JTable tabela;
    private DefaultTableModel model;

    private JTextField tfTytul, tfAutor, tfRok;

    private final KsiazkaDAO dao = new KsiazkaDAO();

    public KsiazkiApp() {
        setTitle("Księgozbiór – JDBC + Swing");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- tabela ---
        model = new DefaultTableModel(new Object[]{"ID", "Tytuł", "Autor", "Rok"}, 0);
        tabela = new JTable(model);

        add(new JScrollPane(tabela), BorderLayout.CENTER);

        // --- formularz ---
        JPanel form = new JPanel(new GridLayout(4, 2));

        form.add(new JLabel("Tytuł:"));
        tfTytul = new JTextField();
        form.add(tfTytul);

        form.add(new JLabel("Autor:"));
        tfAutor = new JTextField();
        form.add(tfAutor);

        form.add(new JLabel("Rok wydania:"));
        tfRok = new JTextField();
        form.add(tfRok);

        // --- przyciski ---
        JButton btnDodaj = new JButton("Dodaj");
        JButton btnUsun = new JButton("Usuń");
        JButton btnAktualizuj = new JButton("Aktualizuj");

        JPanel buttons = new JPanel();
        buttons.add(btnDodaj);
        buttons.add(btnUsun);
        buttons.add(btnAktualizuj);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(form, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.SOUTH);

        add(bottom, BorderLayout.SOUTH);

        // --- zdarzenia ---
        btnDodaj.addActionListener(e -> dodajKsiazke());
        btnUsun.addActionListener(e -> usunKsiazke());
        btnAktualizuj.addActionListener(e -> aktualizujKsiazke());

        // --- start ---
        odswiezTabele();
    }

    private void dodajKsiazke() {
        try {
            String t = tfTytul.getText();
            String a = tfAutor.getText();
            int r = Integer.parseInt(tfRok.getText());

            dao.add(new Ksiazka(t, a, r));
            odswiezTabele();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Błąd: " + e.getMessage());
        }
    }

    private void usunKsiazke() {
        int row = tabela.getSelectedRow();
        if (row == -1) return;

        int id = (int) model.getValueAt(row, 0);

        try {
            dao.delete(id);
            odswiezTabele();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Błąd: " + e.getMessage());
        }
    }

    private void aktualizujKsiazke() {
        int row = tabela.getSelectedRow();
        if (row == -1) return;

        try {
            int id = (int) model.getValueAt(row, 0);
            String t = tfTytul.getText();
            String a = tfAutor.getText();
            int r = Integer.parseInt(tfRok.getText());

            dao.update(new Ksiazka(id, t, a, r));
            odswiezTabele();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Błąd: " + e.getMessage());
        }
    }

    private void odswiezTabele() {
        try {
            List<Ksiazka> lista = dao.getAll();

            model.setRowCount(0);
            for (Ksiazka k : lista) {
                model.addRow(new Object[]{
                        k.getId(),
                        k.getTytul(),
                        k.getAutor(),
                        k.getRokWydania()
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Błąd ładowania: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KsiazkiApp().setVisible(true));
    }
}
