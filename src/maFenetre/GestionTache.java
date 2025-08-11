package maFenetre;

import javax.swing.*;
import java.awt.*;

public class GestionTache {
    private String texte;
    private JLabel ltexte;
    private JPanel panel;
    public GestionTache(String texte){
        this.texte=texte;
        initComportement();

    }

    public String getTexte() {
        return texte;
    }

    public JLabel getLtexte() {
        return ltexte;
    }

    public JPanel getPanel() {
        return panel;
    }

    private void initComportement() {
         panel=new JPanel();
        panel.setPreferredSize(new Dimension(520,50));
        panel.setBorder(BorderFactory.createLineBorder(Color.black,3));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE,40));

        ltexte=new JLabel(texte);
        ltexte.setFont(new Font("Arial",Font.BOLD,15));
        JPanel panelbutton=new JPanel();

        JButton buttonEdit=new JButton("Edit");
        buttonEdit.setPreferredSize(new Dimension(90,30));
        buttonEdit.setBackground(Color.BLUE);

        JButton buttonDelete=new JButton("Delete");
        buttonDelete.setPreferredSize(new Dimension(90,30));
        buttonDelete.setBackground(Color.RED);
        panelbutton.add(buttonEdit);
        panelbutton.add(buttonDelete);

//       DEFINIR LE LAYOUT DU PANEL

        panel.setLayout(new BorderLayout());
        panel.add(ltexte,BorderLayout.WEST);
        panel.add(panelbutton,BorderLayout.EAST);

    }

}
