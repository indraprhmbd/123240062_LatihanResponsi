package controller;

import model.Movie.*;
import view.movie.ViewDataMovie;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerMovie {
    ViewDataMovie view;
    InterfaceDAOMovie daoMovie;
    List<ModelMovie> daftarMovie;

    public ControllerMovie(ViewDataMovie view) {
        this.view = view;
        this.daoMovie = new DAOMovie();
    }

    public void showAllMovie() {
        daftarMovie = daoMovie.getAll();
        ModelTableMovie table = new ModelTableMovie(daftarMovie);
        view.getTableMovie().setModel(table);
    }

    private boolean validateInput(String alurStr, String penokohanStr, String aktingStr) {
        try {
            Float alur = Float.parseFloat(alurStr);
            Float penokohan = Float.parseFloat(penokohanStr);
            Float akting = Float.parseFloat(aktingStr);

            if (alur < 0 || alur > 5 || penokohan < 0 || penokohan > 5 || akting < 0 || akting > 5) {
                JOptionPane.showMessageDialog(null, "Nilai harus antara 0 - 5!");
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Input angka harus berupa angka valid");
            return false;
        }
    }

    public void insertMovie() {
        String judul = view.getInputJudul();
        String alurStr = view.getInputAlur();
        String penokohanStr = view.getInputPenokohan();
        String aktingStr = view.getInputAkting();

        if (judul.isEmpty() || alurStr.isEmpty() || penokohanStr.isEmpty() || aktingStr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Semua field tidak boleh kosong!");
            return;
        }

        if (!validateInput(alurStr, penokohanStr, aktingStr)) {
            return;
        }

        Float alur = Float.parseFloat(alurStr);
        Float penokohan = Float.parseFloat(penokohanStr);
        Float akting = Float.parseFloat(aktingStr);
        Float nilai = (alur + penokohan + akting) / 3;

        ModelMovie movieBaru = new ModelMovie();
        movieBaru.setJudul(judul);
        movieBaru.setAlur(alur);
        movieBaru.setPenokohan(penokohan);
        movieBaru.setAkting(akting);
        movieBaru.setNilai(nilai);

        daoMovie.insert(movieBaru);
        JOptionPane.showMessageDialog(null, "Data Movie Berhasil Ditambahkan");
        view.clearForm();
        showAllMovie();
    }

    public void updateMovie() {
        Integer selectedRow = view.getSelectedRow();
        if (selectedRow == null) {
            JOptionPane.showMessageDialog(null, "Pilih data terlebih dahulu!");
            return;
        }

        String judul = view.getInputJudul();
        String alurStr = view.getInputAlur();
        String penokohanStr = view.getInputPenokohan();
        String aktingStr = view.getInputAkting();

        if (judul.isEmpty() || alurStr.isEmpty() || penokohanStr.isEmpty() || aktingStr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Semua field tidak boleh kosong!");
            return;
        }

        if (!validateInput(alurStr, penokohanStr, aktingStr)) {
            return;
        }

        Float alur = Float.parseFloat(alurStr);
        Float penokohan = Float.parseFloat(penokohanStr);
        Float akting = Float.parseFloat(aktingStr);
        Float nilai = (alur + penokohan + akting) / 3;

        Integer id = daftarMovie.get(selectedRow).getIdFilm();

        ModelMovie movieEdit = new ModelMovie();
        movieEdit.setIdFilm(id);
        movieEdit.setJudul(judul);
        movieEdit.setAlur(alur);
        movieEdit.setPenokohan(penokohan);
        movieEdit.setAkting(akting);
        movieEdit.setNilai(nilai);

        daoMovie.update(movieEdit);
        JOptionPane.showMessageDialog(null, "Data Movie Berhasil Diupdate");
        view.clearForm();
        showAllMovie();
    }

    public void deleteMovie() {
        Integer selectedRow = view.getSelectedRow();
        if (selectedRow == null) {
            JOptionPane.showMessageDialog(null, "Pilih data terlebih dahulu!");
            return;
        }

        Integer id = daftarMovie.get(selectedRow).getIdFilm();
        String judul = daftarMovie.get(selectedRow).getJudul();

        int input = JOptionPane.showConfirmDialog(
            null,
            "Hapus film \"" + judul + "\"?",
            "Hapus Film",
            JOptionPane.YES_NO_OPTION
        );

        if (input == 0) {
            daoMovie.delete(id);
            JOptionPane.showMessageDialog(null, "Data Movie Berhasil Dihapus");
            view.clearForm();
            showAllMovie();
        }
    }
}
