package model.Movie;

import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModelTableMovie extends AbstractTableModel {
    List<ModelMovie> daftarMovie;
    String kolom[] = {"Judul", "Alur", "Penokohan", "Akting", "Nilai"};

    public ModelTableMovie(List<ModelMovie> daftarMovie) {
        this.daftarMovie = daftarMovie;
    }

    @Override
    public int getRowCount() {
        return daftarMovie.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ModelMovie movie = daftarMovie.get(rowIndex);
        switch (columnIndex) {
            case 0: return movie.getJudul();
            case 1: return movie.getAlur();
            case 2: return movie.getPenokohan();
            case 3: return movie.getAkting();
            case 4: return movie.getNilai();
            default: return null;
        }
    }

    @Override
    public String getColumnName(int columnIndex) {
        return kolom[columnIndex];
    }
}
