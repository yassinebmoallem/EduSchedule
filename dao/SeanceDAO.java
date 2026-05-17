package dao;
import entity.Seance;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



public class SeanceDAO extends DAO<Seance> {

    public SeanceDAO() throws SQLException {
        super();
    }

    public List<Seance> getTous() throws SQLException {
        List<Seance> liste = new ArrayList<>();
        String sql = "SELECT * FROM seance";
        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            liste.add(lireSeance(rs));
        }
        return liste;
    }

    
    public List<Seance> getParEnseignant(String nomEnseignant) throws SQLException {
        List<Seance> liste = new ArrayList<>();
        String sql = "SELECT * FROM seance WHERE enseignant = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, nomEnseignant);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            liste.add(lireSeance(rs));
        }
        return liste;
    }

    private Seance lireSeance(ResultSet rs) throws SQLException {
        return new Seance(
            rs.getInt("id"),
            rs.getString("jour"),
            rs.getString("heure"),
            rs.getString("enseignant"),
            rs.getString("salle"),
            rs.getString("groupe"),
            rs.getString("matiere")
        );
    }

    @Override
    public boolean ajouter(Seance s) throws SQLException {
        String sql = "INSERT INTO seance (jour, heure, enseignant, salle, groupe, matiere) VALUES (?,?,?,?,?,?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, s.getJour());
        ps.setString(2, s.getHeure());
        ps.setString(3, s.getEnseignant());
        ps.setString(4, s.getSalle());
        ps.setString(5, s.getGroupe());
        ps.setString(6, s.getMatiere());
        return ps.executeUpdate() > 0;
    }

    @Override
    public boolean modifier(Seance s) throws SQLException {
        String sql = "UPDATE seance SET jour=?, heure=?, enseignant=?, salle=?, groupe=?, matiere=? WHERE id=?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, s.getJour());
        ps.setString(2, s.getHeure());
        ps.setString(3, s.getEnseignant());
        ps.setString(4, s.getSalle());
        ps.setString(5, s.getGroupe());
        ps.setString(6, s.getMatiere());
        ps.setInt(7, s.getId());
        return ps.executeUpdate() > 0;
    }

    @Override
    public boolean supprimer(int id) throws SQLException {
        String sql = "DELETE FROM seance WHERE id=?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);
        return ps.executeUpdate() > 0;
    }
}
