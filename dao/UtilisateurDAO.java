package dao;

import entity.Utilisateur; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



public class UtilisateurDAO extends DAO<Utilisateur> {

    public UtilisateurDAO() throws SQLException {
        super();
    }

    
    public Utilisateur connecter(String identifiant, String motDePasse) throws SQLException {
        String sql = "SELECT * FROM utilisateur WHERE identifiant = ? AND mot_de_passe = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, identifiant);
        ps.setString(2, motDePasse);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new Utilisateur(
                rs.getInt("id"),
                rs.getString("identifiant"),
                rs.getString("mot_de_passe"),
                rs.getString("role")
            );
        }
        return null;
    }

    public List<Utilisateur> getTous() throws SQLException {
        List<Utilisateur> liste = new ArrayList<>();
        String sql = "SELECT * FROM utilisateur";
        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            liste.add(new Utilisateur(
                rs.getInt("id"),
                rs.getString("identifiant"),
                rs.getString("mot_de_passe"),
                rs.getString("role")
            ));
        }
        return liste;
    }

    @Override
    public boolean ajouter(Utilisateur u) throws SQLException {
        String sql = "INSERT INTO utilisateur (identifiant, mot_de_passe, role) VALUES (?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, u.getIdentifiant());
        ps.setString(2, u.getMotDePasse());
        ps.setString(3, u.getRole());
        return ps.executeUpdate() > 0;
    }

    @Override
    public boolean modifier(Utilisateur u) throws SQLException {
        String sql = "UPDATE utilisateur SET identifiant=?, mot_de_passe=?, role=? WHERE id=?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, u.getIdentifiant());
        ps.setString(2, u.getMotDePasse());
        ps.setString(3, u.getRole());
        ps.setInt(4, u.getId());
        return ps.executeUpdate() > 0;
    }

    @Override
    public boolean supprimer(int id) throws SQLException {
        String sql = "DELETE FROM utilisateur WHERE id=?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, id);
        return ps.executeUpdate() > 0;
    }
}
