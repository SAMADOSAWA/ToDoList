package maFenetre;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class TOdoListe extends JFrame {
    private JTextField taskField;
//    private JPanel tasFrield;
    private ArrayList<String>tasks;
    private JPanel container=new JPanel();
    private JPanel PanelTache;
    private List<GestionTache> TableauTache=new ArrayList<GestionTache>();

    public TOdoListe() {
        this.setSize(600, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocation(0, 0);
        this.setTitle("fenetre");
        this.setResizable(false);
        this.setLayout(new BorderLayout());
        setContentPane(container);
        initComportement();

        setVisible(true);

    }

    private void initComportement() {
        container.setBackground(Color.white);
        container.setPreferredSize(new Dimension(550,550));
       container.setBorder(BorderFactory.createLineBorder(Color.black,2));
        JPanel header=new JPanel();
       header.setPreferredSize(new Dimension(550,120));
       JLabel lTitle=new JLabel("To DO List");
       lTitle.setFont(new Font("Arial",Font.BOLD,25));
       lTitle.setPreferredSize(new Dimension(500,50));

       taskField=new JTextField();
       taskField.setPreferredSize(new Dimension(350,50));

       JButton bAdd=new JButton("Add Task");
       bAdd.addActionListener(e->ajouter());
       bAdd.setPreferredSize(new Dimension(90,30));
       bAdd.setBackground(Color.green);
       header.add(lTitle);
       header.add(taskField);
       header.add(bAdd);

       container.setLayout(new BorderLayout());
       container.add(header,BorderLayout.NORTH);


       PanelTache  =new JPanel();
       PanelTache.setLayout(new BoxLayout(PanelTache,BoxLayout.Y_AXIS));
       //PanelTache.setPreferredSize(new Dimension(550,450));
       JScrollPane scrole=new JScrollPane(PanelTache);
       scrole.setPreferredSize(new Dimension(550,450));
       container.add(scrole,BorderLayout.CENTER);


    }

    private void ajouter() {
        String LINE = taskField.getText();
        if (LINE.isEmpty())
            JOptionPane.showMessageDialog(null,"AUCUN MESSAGE TROUVE");
        if(!LINE.isEmpty()){
            GestionTache gestionTache=new GestionTache(LINE);
            TableauTache.add(gestionTache);
            PanelTache.add(gestionTache.getPanel());
            taskField.setText("");
            PanelTache.revalidate();
        }

    }

}