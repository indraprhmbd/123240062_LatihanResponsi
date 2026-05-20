package model.Movie;

public class ModelMovie {
    private Integer idFilm;
    private String judul;
    private Float alur, penokohan, akting, nilai;

    public Integer getIdFilm() { return idFilm; }
    public void setIdFilm(Integer idFilm) { this.idFilm = idFilm; }

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public Float getAlur() { return alur; }
    public void setAlur(Float alur) { this.alur = alur; }

    public Float getPenokohan() { return penokohan; }
    public void setPenokohan(Float penokohan) { this.penokohan = penokohan; }

    public Float getAkting() { return akting; }
    public void setAkting(Float akting) { this.akting = akting; }

    public Float getNilai() { return nilai; }
    public void setNilai(Float nilai) { this.nilai = nilai; }
}
