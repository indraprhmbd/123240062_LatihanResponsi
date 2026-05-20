package view.movie;

import controller.ControllerMovie;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewDataMovie extends JFrame {
    ControllerMovie controller;

    JTable table;
    DefaultTableModel tableModel;
    JScrollPane scrollPane;

    JTextField inputJudul = new JTextField();
    JTextField inputAlur = new JTextField();
    JTextField inputPenokohan = new JTextField();
    JTextField inputAkting = new JTextField();

    JButton btnTambah = new JButton("Tambah");
    JButton btnUpdate = new JButton("Update");
    JButton btnDelete = new JButton("Delete");
    JButton btnClear = new JButton("Clear");

    public ViewDataMovie() {
        tableModel = new DefaultTableModel(new String[]{"Judul", "Alur", "Penokohan", "Akting", "Nilai"}, 0);
        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);

        JLabel lblJudul = new JLabel("Judul");
        JLabel lblAlur = new JLabel("Alur");
        JLabel lblPenokohan = new JLabel("Penokohan");
        JLabel lblAkting = new JLabel("Akting");

        setTitle("Data Movie");
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setSize(750, 400);

        add(scrollPane);
        add(lblJudul);
        add(inputJudul);
        add(lblAlur);
        add(inputAlur);
        add(lblPenokohan);
        add(inputPenokohan);
        add(lblAkting);
        add(inputAkting);
        add(btnTambah);
        add(btnUpdate);
        add(btnDelete);
        add(btnClear);

        scrollPane.setBounds(20, 20, 450, 320);

        int labelX = 490, fieldX = 560, labelW = 80, fieldW = 160;
        int startY = 20, gapY = 45;

        lblJudul.setBounds(labelX, startY, labelW, 24);
        inputJudul.setBounds(fieldX, startY, fieldW, 24);

        lblAlur.setBounds(labelX, startY + gapY, labelW, 24);
        inputAlur.setBounds(fieldX, startY + gapY, fieldW, 24);

        lblPenokohan.setBounds(labelX, startY + gapY * 2, labelW, 24);
        inputPenokohan.setBounds(fieldX, startY + gapY * 2, fieldW, 24);

        lblAkting.setBounds(labelX, startY + gapY * 3, labelW, 24);
        inputAkting.setBounds(fieldX, startY + gapY * 3, fieldW, 24);

        int btnY = startY + gapY * 4 + 10;
        btnTambah.setBounds(fieldX, btnY, 100, 30);
        btnUpdate.setBounds(fieldX, btnY + 35, 100, 30);
        btnDelete.setBounds(fieldX, btnY + 70, 100, 30);
        btnClear.setBounds(fieldX, btnY + 105, 100, 30);

        controller = new ControllerMovie(this);
        controller.showAllMovie();

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    inputJudul.setText(table.getValueAt(row, 0).toString());
                    inputAlur.setText(table.getValueAt(row, 1).toString());
                    inputPenokohan.setText(table.getValueAt(row, 2).toString());
                    inputAkting.setText(table.getValueAt(row, 3).toString());
                }
            }
        });

        btnTambah.addActionListener(e -> controller.insertMovie());
        btnUpdate.addActionListener(e -> controller.updateMovie());
        btnDelete.addActionListener(e -> controller.deleteMovie());
        btnClear.addActionListener(e -> clearForm());
    }

    public void clearForm() {
        inputJudul.setText("");
        inputAlur.setText("");
        inputPenokohan.setText("");
        inputAkting.setText("");
    }

    public JTable getTableMovie() { return table; }
    public String getInputJudul() { return inputJudul.getText(); }
    public String getInputAlur() { return inputAlur.getText(); }
    public String getInputPenokohan() { return inputPenokohan.getText(); }
    public String getInputAkting() { return inputAkting.getText(); }

    public Integer getSelectedRow() {
        int row = table.getSelectedRow();
        return row >= 0 ? row : null;
    }
}
