package model.Movie;

import java.util.List;

public interface InterfaceDAOMovie {
    void insert(ModelMovie movie);
    void update(ModelMovie movie);
    void delete(int id);
    List<ModelMovie> getAll();
}
