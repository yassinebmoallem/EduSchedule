package ui;
import dao.SeanceDAO;
import entity.Seance;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;



import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;


public class SeanceUI extends JPanel implements ActionListener {

    private MainMenuUI parent;
    private DefaultTableModel tableModel;
    private JTable table;

    private JComboBox<String> jourCombo;
    private JTextField heureField;
    private JTextField enseignantField;
    private JTextField salleField;
    private JTextField groupeField;
    private JTextField matiereField;

    private JButton btnAjouter;
    private JButton btnModifier;
    private JButton btnSupprimer;
    private JButton btnEffacer;

    private int idSelectionne = -1;
    private int ligneEdition  = -1;

    private final Color PRIMARY    = new Color(41, 128, 185);
    private final Color BACKGROUND = new Color(236, 240, 241);
    private final Color WHITE      = Color.WHITE;
    private final Color TEXT       = new Color(44, 62, 80);

    public SeanceUI(MainMenuUI parent) {
        this.parent = parent;
        setLayout(new BorderLayout());
        setBackground(BACKGROUND);

        JPanel panelForm = new JPanel();
        panelForm.setLayout(null);
        panelForm.setBackground(WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(PRIMARY), "Nouvelle Séance"));
        panelForm.setPreferredSize(new Dimension(400, 380));

        JLabel lblJour = new JLabel("Jour");
        lblJour.setForeground(TEXT);
        lblJour.setBounds(20, 30, 150, 20);
        panelForm.add(lblJour);

        String[] jours = {"Lundi", "Mardi", "Mercredi", "Jeudi", "Vendredi", "Samedi"};
        jourCombo = new JComboBox<>(jours);
        jourCombo.setBounds(20, 55, 350, 30);
        panelForm.add(jourCombo);

        JLabel lblHeure = new JLabel("Heure");
        lblHeure.setForeground(TEXT);
        lblHeure.setBounds(20, 95, 150, 20);
        panelForm.add(lblHeure);

        heureField = new JTextField();
        heureField.setBounds(20, 120, 350, 30);
        heureField.setBorder(BorderFactory.createLineBorder(PRIMARY));
        panelForm.add(heureField);

        JLabel lblEnseignant = new JLabel("Enseignant");
        lblEnseignant.setForeground(TEXT);
        lblEnseignant.setBounds(20, 160, 150, 20);
        panelForm.add(lblEnseignant);

        enseignantField = new JTextField();
        enseignantField.setBounds(20, 185, 350, 30);
        enseignantField.setBorder(BorderFactory.createLineBorder(PRIMARY));
        panelForm.add(enseignantField);

        JLabel lblSalle = new JLabel("Salle");
        lblSalle.setForeground(TEXT);
        lblSalle.setBounds(20, 225, 150, 20);
        panelForm.add(lblSalle);

        salleField = new JTextField();
        salleField.setBounds(20, 250, 350, 30);
        salleField.setBorder(BorderFactory.createLineBorder(PRIMARY));
        panelForm.add(salleField);

        JLabel lblGroupe = new JLabel("Groupe");
        lblGroupe.setForeground(TEXT);
        lblGroupe.setBounds(20, 290, 150, 20);
        panelForm.add(lblGroupe);

        groupeField = new JTextField();
        groupeField.setBounds(20, 315, 350, 30);
        groupeField.setBorder(BorderFactory.createLineBorder(PRIMARY));
        panelForm.add(groupeField);

        JLabel lblMatiere = new JLabel("Matière");
        lblMatiere.setForeground(TEXT);
        lblMatiere.setBounds(20, 355, 150, 20);
        panelForm.add(lblMatiere);

        matiereField = new JTextField();
        matiereField.setBounds(20, 380, 350, 30);
        matiereField.setBorder(BorderFactory.createLineBorder(PRIMARY));
        panelForm.add(matiereField);

        btnAjouter = new JButton("Ajouter");
        btnAjouter.setBackground(PRIMARY);
        btnAjouter.setForeground(WHITE);
        btnAjouter.setFocusPainted(false);
        btnAjouter.setBounds(20, 430, 110, 30);
        btnAjouter.addActionListener(this);
        panelForm.add(btnAjouter);

        btnEffacer = new JButton("Effacer");
        btnEffacer.setBackground(new Color(149, 165, 166));
        btnEffacer.setForeground(WHITE);
        btnEffacer.setFocusPainted(false);
        btnEffacer.setBounds(140, 430, 110, 30);
        btnEffacer.addActionListener(this);
        panelForm.add(btnEffacer);

        btnModifier = new JButton("Modifier");
        btnModifier.setBackground(PRIMARY);
        btnModifier.setForeground(WHITE);
        btnModifier.setFocusPainted(false);
        btnModifier.setBounds(260, 430, 110, 30);
        btnModifier.addActionListener(this);
        btnModifier.setEnabled(false);
        panelForm.add(btnModifier);

        btnSupprimer = new JButton("Supprimer");
        btnSupprimer.setBackground(new Color(231, 76, 60));
        btnSupprimer.setForeground(WHITE);
        btnSupprimer.setFocusPainted(false);
        btnSupprimer.setBounds(20, 475, 110, 30);
        btnSupprimer.addActionListener(this);
        btnSupprimer.setEnabled(false);
        panelForm.add(btnSupprimer);

        JPanel panelTable = new JPanel(new BorderLayout());
        panelTable.setBackground(WHITE);
        panelTable.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(PRIMARY), "Liste des Séances"));

        String[] colonnes = {"ID", "Jour", "Heure", "Enseignant", "Salle", "Groupe", "Matière"};
        tableModel = new DefaultTableModel(colonnes, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };

        table = new JTable(tableModel);
        table.setBackground(WHITE);
        table.setForeground(TEXT);
        table.getTableHeader().setBackground(PRIMARY);
        table.getTableHeader().setForeground(WHITE);

        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setWidth(0);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    ligneEdition  = row;
                    idSelectionne = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                    jourCombo.setSelectedItem(tableModel.getValueAt(row, 1).toString());
                    heureField.setText(tableModel.getValueAt(row, 2).toString());
                    enseignantField.setText(tableModel.getValueAt(row, 3).toString());
                    salleField.setText(tableModel.getValueAt(row, 4).toString());
                    groupeField.setText(tableModel.getValueAt(row, 5).toString());
                    matiereField.setText(tableModel.getValueAt(row, 6).toString());
                    btnModifier.setEnabled(true);
                    btnSupprimer.setEnabled(true);
                    btnAjouter.setEnabled(false);
                }
            }
        });

        panelTable.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel panelCorps = new JPanel(new GridLayout(1, 2, 10, 10));
        panelCorps.setBackground(BACKGROUND);
        panelCorps.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelCorps.add(panelForm);
        panelCorps.add(panelTable);

        add(panelCorps, BorderLayout.CENTER);

        chargerDonnees();
    }

    private void chargerDonnees() {
        tableModel.setRowCount(0);
        try {
            SeanceDAO dao = new SeanceDAO();
            List<Seance> liste = dao.getTous();
            for (Seance s : liste) {
                tableModel.addRow(new Object[]{
                    s.getId(), s.getJour(), s.getHeure(),
                    s.getEnseignant(), s.getSalle(), s.getGroupe(), s.getMatiere()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                "Erreur chargement :\n" + ex.getMessage(), "Erreur BD", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void effacerFormulaire() {
        jourCombo.setSelectedIndex(0);
        heureField.setText("");
        enseignantField.setText("");
        salleField.setText("");
        groupeField.setText("");
        matiereField.setText("");
        ligneEdition  = -1;
        idSelectionne = -1;
        table.clearSelection();
        btnAjouter.setEnabled(true);
        btnModifier.setEnabled(false);
        btnSupprimer.setEnabled(false);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnAjouter) {
            String heure = heureField.getText().trim();
            if (heure.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "L'heure est obligatoire.", "Erreur", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                SeanceDAO dao = new SeanceDAO();
                Seance s = new Seance(0,
                    jourCombo.getSelectedItem().toString(), heure,
                    enseignantField.getText().trim(), salleField.getText().trim(),
                    groupeField.getText().trim(), matiereField.getText().trim());
                if (dao.ajouter(s)) {
                    chargerDonnees();
                    effacerFormulaire();
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this,
                    "Erreur ajout :\n" + ex.getMessage(), "Erreur BD", JOptionPane.ERROR_MESSAGE);
            }

        } else if (e.getSource() == btnModifier && ligneEdition >= 0) {
            String heure = heureField.getText().trim();
            if (heure.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "L'heure est obligatoire.", "Erreur", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                SeanceDAO dao = new SeanceDAO();
                Seance s = new Seance(idSelectionne,
                    jourCombo.getSelectedItem().toString(), heure,
                    enseignantField.getText().trim(), salleField.getText().trim(),
                    groupeField.getText().trim(), matiereField.getText().trim());
                if (dao.modifier(s)) {
                    chargerDonnees();
                    effacerFormulaire();
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this,
                    "Erreur modification :\n" + ex.getMessage(), "Erreur BD", JOptionPane.ERROR_MESSAGE);
            }

        } else if (e.getSource() == btnSupprimer && ligneEdition >= 0) {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Supprimer cette séance ?", "Confirmation", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    SeanceDAO dao = new SeanceDAO();
                    if (dao.supprimer(idSelectionne)) {
                        chargerDonnees();
                        effacerFormulaire();
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this,
                        "Erreur suppression :\n" + ex.getMessage(), "Erreur BD", JOptionPane.ERROR_MESSAGE);
                }
            }

        } else if (e.getSource() == btnEffacer) {
            effacerFormulaire();
        }
    }
}
