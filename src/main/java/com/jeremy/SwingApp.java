package com.jeremy;

import javax.swing.*;
import java.awt.*;

public class SwingApp extends JFrame {

    public SwingApp(War war){
        setTitle("Battle of the Middle Earth");
        setSize(1000, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //Create main panel
        JPanel mainPanel = new JPanel(new GridLayout(3, 1, 0, 0));

        //Create char panels
        JPanel addChars = new JPanel(new GridLayout(1, 2, 20, 0));

        addChars.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        //Create heroes panel
        JPanel heroesPanel = new JPanel(new BorderLayout(10, 10));

        JLabel addHeroText = new JLabel("Add Hero");
        addHeroText.setFont(new Font("Arial", Font.BOLD, 16));
        addHeroText.setHorizontalAlignment(SwingConstants.CENTER);
        heroesPanel.add(addHeroText, BorderLayout.NORTH);

        JPanel heroInputs = new JPanel();
        heroInputs.setLayout(new GridLayout(4, 2));

        heroInputs.add(new JLabel("Name:"));
        JTextField heroNameField = new JTextField();
        heroInputs.add(heroNameField);

        heroInputs.add(new JLabel("Race:"));
        JComboBox<String> heroRace = new JComboBox<>(new String[]{"Human", "Elf","Hobbit"});
        heroInputs.add(heroRace);

        heroInputs.add(new JLabel("HP:"));
        JTextField heroHpField = new JTextField();
        heroInputs.add(heroHpField);

        heroInputs.add(new JLabel("Armor:"));
        JTextField heroArmorField = new JTextField();
        heroInputs.add(heroArmorField);

        heroesPanel.add(heroInputs, BorderLayout.CENTER);

        JButton heroAddBtn = new JButton("Add");
        JPanel heroButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        heroButtonPanel.add(heroAddBtn);
        heroesPanel.add(heroButtonPanel, BorderLayout.SOUTH);

        //Create beasts panel
        JPanel beastsPanel = new JPanel(new BorderLayout(10, 10));

        JLabel addBeastText = new JLabel("Add Beast");
        addBeastText.setFont(new Font("Arial", Font.BOLD, 16));
        addBeastText.setHorizontalAlignment(SwingConstants.CENTER);
        beastsPanel.add(addBeastText, BorderLayout.NORTH);

        JPanel beastsInputs = new JPanel();
        beastsInputs.setLayout(new GridLayout(4, 2));

        beastsInputs.add(new JLabel("Name:"));
        JTextField beastNameField = new JTextField();
        beastsInputs.add(beastNameField);

        beastsInputs.add(new JLabel("Race:"));
        JComboBox<String> beastRace = new JComboBox<>(new String[]{"Ork", "Troll"});
        beastsInputs.add(beastRace);

        beastsInputs.add(new JLabel("HP:"));
        JTextField beastHpField = new JTextField();
        beastsInputs.add(beastHpField);

        beastsInputs.add(new JLabel("Armor:"));
        JTextField beastArmorField = new JTextField();
        beastsInputs.add(beastArmorField);

        beastsPanel.add(beastsInputs, BorderLayout.CENTER);

        JButton beastAddBtn = new JButton("Add");
        JPanel beastButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        beastButtonPanel.add(beastAddBtn);
        beastsPanel.add(beastButtonPanel, BorderLayout.SOUTH);

        //Create list section
        JPanel listChars = new JPanel(new GridLayout(1, 2, 20, 0));

        listChars.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        //Create hero section
        JPanel listHeroPanel = new JPanel(new BorderLayout(10, 10));

        DefaultListModel<String> heroModel = new DefaultListModel<>();
        refreshHeroesList(war, heroModel);

        JList<String> listHero = new JList<>(heroModel);
        listHeroPanel.add(listHero, BorderLayout.CENTER);

        JPanel listHeroBtns = new JPanel(new GridLayout(1, 3, 20, 0));
        JButton upHeroList = new JButton("Up");
        listHeroBtns.add(upHeroList);
        JButton downHeroList = new JButton("Down");
        listHeroBtns.add(downHeroList);
        JButton removeHeroList = new JButton("Remove");
        listHeroBtns.add(removeHeroList);
        listHeroPanel.add(listHeroBtns, BorderLayout.SOUTH);

        listChars.add(listHeroPanel);

        //Create beast section
        JPanel listBeastPanel = new JPanel(new BorderLayout(10, 10));

        DefaultListModel<String> beastModel = new DefaultListModel<>();

        beastModel.clear();
        refreshBeastsList(war, beastModel);

        JList<String> listBeast = new JList<>(beastModel);
        listBeastPanel.add(listBeast, BorderLayout.CENTER);

        JPanel listBeastBtns = new JPanel(new GridLayout(1, 3, 20, 0));
        JButton upBeastList = new JButton("Up");
        listBeastBtns.add(upBeastList);
        JButton downBeastList = new JButton("Down");
        listBeastBtns.add(downBeastList);
        JButton removeBeastList = new JButton("Remove");
        listBeastBtns.add(removeBeastList);

        listBeastPanel.add(listBeastBtns, BorderLayout.SOUTH);

        listChars.add(listBeastPanel);

        //Create begin and history game

        JPanel historyPanel = new JPanel(new BorderLayout(10, 10));
        historyPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextArea historyTextArea = new JTextArea();
        historyPanel.add(new JScrollPane(historyTextArea), BorderLayout.CENTER);

        JButton beginBtn = new JButton("Begin war!");
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(beginBtn);

        historyPanel.add(buttonPanel, BorderLayout.SOUTH);

        //Events handlers

        heroAddBtn.addActionListener(e -> {
            try {
                addHeroChar(
                    heroNameField,
                    heroHpField,
                    heroArmorField,
                    heroRace,
                    war,
                    heroModel
                );
        }catch (RuntimeException event){
            throw new RuntimeException(event);
        }
        });
        beastAddBtn.addActionListener(e -> {
            try {
                addBeastChar(
                        beastNameField,
                        beastHpField,
                        beastArmorField,
                        beastRace,
                        war,
                        beastModel
                );
            } catch (RuntimeException event){
                throw new RuntimeException(event);
            }
        });

        removeHeroList.addActionListener(e -> {
            try {
                removeHero(war, listHero, heroModel);
            } catch (RuntimeException event){
                throw new RuntimeException(event);
            }
        });
        removeBeastList.addActionListener(e -> {
            try {
                removeBeast(war, listBeast, beastModel);
            } catch (RuntimeException event) {
                throw new RuntimeException(event);
            }
        });

        upHeroList.addActionListener(e -> {
            try {
                changeUpHero(war, listHero, heroModel);
            } catch (RuntimeException event){
                throw new RuntimeException(event);
            }
        });
        downHeroList.addActionListener(e -> {
            try {
                changeDownHero(war, listHero, heroModel);
            } catch (RuntimeException event){
                throw new RuntimeException(event);
            }
        });

        upBeastList.addActionListener(e -> {
            try {
                changeUpBeast(war, listBeast, beastModel);
            } catch (RuntimeException event){
                throw new RuntimeException(event);
            }
        });
        downBeastList.addActionListener(e -> {
            try {
                changeDownBeast(war, listBeast, beastModel);
            } catch (RuntimeException event){
                throw new RuntimeException(event);
            }
        });
        beginBtn.addActionListener(e -> beginWar(war, historyTextArea));

        //Add everything

        addChars.add(heroesPanel);
        addChars.add(beastsPanel);

        mainPanel.add(addChars);
        mainPanel.add(listChars);
        mainPanel.add(historyPanel);

        add(mainPanel);

        setVisible(true);
    }

    //Fuctions

    private void refreshHeroesList(War war, DefaultListModel<String> heroModel){
        heroModel.clear();
        for (String hero : war.getHeroesList()) {
            heroModel.addElement(hero);
        }
    }
    private void refreshBeastsList(War war, DefaultListModel<String> beastModel){
        beastModel.clear();
        for (String beast : war.getBeastsList()) {
            beastModel.addElement(beast);
        }
    }

    private void addHeroChar(JTextField heroNameField, JTextField heroHpField, JTextField heroArmorField, JComboBox<String> heroRace, War war, DefaultListModel<String> heroModel){
            war.addChar(
                    heroNameField.getText(),
                    Integer.parseInt(heroHpField.getText()),
                    Integer.parseInt(heroArmorField.getText()),
                    (String) heroRace.getSelectedItem()
            );

            refreshHeroesList(war, heroModel);
    }

    private void addBeastChar(JTextField beastNameField, JTextField beastHpField, JTextField beastArmorField, JComboBox<String> beastRace, War war, DefaultListModel<String> beastModel){
            war.addChar(
                    beastNameField.getText(),
                    Integer.parseInt(beastHpField.getText()),
                    Integer.parseInt(beastArmorField.getText()),
                    (String) beastRace.getSelectedItem()
            );

            refreshBeastsList(war, beastModel);
    }

    private void removeHero(War war, JList<String> listHero, DefaultListModel<String> heroModel){
        war.removeHero(listHero.getSelectedIndex());
        refreshHeroesList(war, heroModel);
    }

    private void removeBeast(War war, JList<String> listBeast, DefaultListModel<String> beastModel){
        war.removeBeast(listBeast.getSelectedIndex());
        refreshBeastsList(war, beastModel);
    }

    private void changeUpHero(War war, JList<String> listHero, DefaultListModel<String> heroModel){
        war.changeUpHero(listHero.getSelectedIndex());
        refreshHeroesList(war, heroModel);
    }
    private void changeUpBeast(War war, JList<String> listBeast, DefaultListModel<String> beastModel){
        war.changeUpBeast(listBeast.getSelectedIndex());
        refreshBeastsList(war, beastModel);
    }

    private void changeDownHero(War war, JList<String> listHero, DefaultListModel<String> heroModel){
        war.changeDownHero(listHero.getSelectedIndex());
        refreshHeroesList(war, heroModel);
    }
    private void changeDownBeast(War war, JList<String> listBeast, DefaultListModel<String> beastModel){
        war.changeDownBeast(listBeast.getSelectedIndex());
        refreshBeastsList(war, beastModel);
    }

    private void beginWar(War war, JTextArea historyTextArea){
        war.beginWar();
        for (String msg : war.getEventMsgs()) {
            historyTextArea.append(msg + "\n");
        }
    }
}