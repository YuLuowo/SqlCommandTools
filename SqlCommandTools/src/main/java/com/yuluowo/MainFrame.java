package com.yuluowo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ItemEvent;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.sql.*;

public class MainFrame extends JFrame {

    private JPanel totalContentPane = null;
    private JPanel commandPopupPanel = null;
    private JPanel secondCommandPopupPanel = null;
    private JPanel checkBoxPanel = null;
    private JPanel columnsTablePanel = null;

    private JRadioButton radioButtonMySql = null;
    private JRadioButton radioButtonSqlServer = null;
    private static ButtonGroup sqlGroup = null;

    private JLabel serverTitle = null;
    private JLabel usernameTitle = null;
    private JLabel passwordTitle = null;
    private JLabel databaseTitle = null;
    private JLabel connectStatus = null;

    private JTextField serverText = null;
    private JTextField usernameText = null;
    private JTextField passwordText = null;
    private JTextField databaseText = null;

    private JButton buttonConnect = null;
    private JButton buttonSelect = null;
    private JButton buttonInsert = null;
    private JButton buttonUpdate = null;
    private JButton buttonDelete = null;
    private JButton buttonCopy = null;
    private JButton buttonReset = null;

    private JTextArea sqlCommandText = null;
    private JTextArea buildCommandText = null;
    private JTextArea secondBuildCommandText = null;

    private JScrollPane commandScrollPane = null;
    private JScrollPane checkBoxScrollPane = null;
    private JScrollPane commandBuildScrollPane = null;
    private JScrollPane secondCommandBuildScrollPane = null;
    private JScrollPane columnsTableScrollPane = null;

    private JComboBox<String> datatableList = null;

    private JTable columnsTable = null;

    private static final int TOTAL_WIDTH = 500;
    private static final int TOTAL_HEIGHT = 500;

    private static String[][] tableData;
    private static final String[] TABLE_HEADERS = {"Column", "Value"};
    private static DefaultTableModel model;
    private static String checkMode = "";

    public MainFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("SQL Command Tools");
        setResizable(false);
        setSize(TOTAL_WIDTH, TOTAL_HEIGHT);
        setContentPane(getTotalContentPane());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                MainFrame frame = new MainFrame();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            } catch (Throwable ex) {
                showErrorPopup(ex);
            }
        });
    }

    private JPanel getTotalContentPane() {
        try {
            if (totalContentPane == null) {
                totalContentPane = new JPanel();
                totalContentPane.setName("TotalContentPane");
                totalContentPane.setLayout(null);
                sqlGroup = new ButtonGroup();
                totalContentPane.add(getRadioButtonMySql(), getRadioButtonMySql().getName());
                totalContentPane.add(getRadioButtonSqlServer(), getRadioButtonSqlServer().getName());
                totalContentPane.add(getServerTitle(), getServerTitle().getName());
                totalContentPane.add(getServerText(), getServerText().getName());
                totalContentPane.add(getUsernameTitle(), getUsernameTitle().getName());
                totalContentPane.add(getUsernameText(), getUsernameText().getName());
                totalContentPane.add(getPasswordTitle(), getPasswordTitle().getName());
                totalContentPane.add(getPasswordText(), getPasswordText().getName());
                totalContentPane.add(getDatabaseTitle(), getDatabaseTitle().getName());
                totalContentPane.add(getDatabaseText(), getDatabaseText().getName());
                totalContentPane.add(getButtonConnect(), getButtonConnect().getName());
                totalContentPane.add(getConnectStatus(), getConnectStatus().getName());
                totalContentPane.add(getDatatableList(), getDatatableList().getName());
                totalContentPane.add(getButtonSelect(), getButtonSelect().getName());
                totalContentPane.add(getButtonInsert(), getButtonInsert().getName());
                totalContentPane.add(getButtonUpdate(), getButtonUpdate().getName());
                totalContentPane.add(getButtonDelete(), getButtonDelete().getName());
                totalContentPane.add(getCommandScrollPane(), getCommandScrollPane().getName());
                totalContentPane.add(getButtonCopy(), getButtonCopy().getName());
                totalContentPane.add(getButtonReset(), getButtonReset().getName());
                setObjectsEnable(false);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return totalContentPane;
    }

    private JRadioButton getRadioButtonMySql() {
        try {
            if (radioButtonMySql == null) {
                radioButtonMySql = new JRadioButton();
                radioButtonMySql.setName("MySqlRadioButton");
                radioButtonMySql.setText("MySQL");
                radioButtonMySql.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                radioButtonMySql.setBounds(10, 10, 80, 30);
                radioButtonMySql.setFocusable(false);
                radioButtonMySql.setSelected(true);
                sqlGroup.add(radioButtonMySql);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return radioButtonMySql;
    }

    private JRadioButton getRadioButtonSqlServer() {
        try {
            if (radioButtonSqlServer == null) {
                radioButtonSqlServer = new JRadioButton();
                radioButtonSqlServer.setName("SqlServerRadioButton");
                radioButtonSqlServer.setText("SQL Server");
                radioButtonSqlServer.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                radioButtonSqlServer.setBounds(100, 10, 110, 30);
                radioButtonSqlServer.setFocusable(false);
                sqlGroup.add(radioButtonSqlServer);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return radioButtonSqlServer;
    }

    private JLabel getServerTitle() {
        try {
            if (serverTitle == null) {
                serverTitle = new JLabel();
                serverTitle.setName("ServerTitle");
                serverTitle.setText("Server: ");
                serverTitle.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                serverTitle.setBounds(10, 50, 80, 30);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return serverTitle;
    }

    private JTextField getServerText() {
        try {
            if (serverText == null) {
                serverText = new JTextField();
                serverText.setName("ServerText");
                serverText.setFont(new Font("Consolas", Font.PLAIN, 14));
                serverText.setBounds(90, 50, 160, 30);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return serverText;
    }

    private JLabel getUsernameTitle() {
        try {
            if (usernameTitle == null) {
                usernameTitle = new JLabel();
                usernameTitle.setName("UsernameTitle");
                usernameTitle.setText("Username: ");
                usernameTitle.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                usernameTitle.setBounds(10, 90, 80, 30);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return usernameTitle;
    }

    private JTextField getUsernameText() {
        try {
            if (usernameText == null) {
                usernameText = new JTextField();
                usernameText.setName("UsernameText");
                usernameText.setFont(new Font("Consolas", Font.PLAIN, 14));
                usernameText.setBounds(90, 90, 160, 30);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return usernameText;
    }

    private JLabel getPasswordTitle() {
        try {
            if (passwordTitle == null) {
                passwordTitle = new JLabel();
                passwordTitle.setName("PasswordTitle");
                passwordTitle.setText("Password: ");
                passwordTitle.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                passwordTitle.setBounds(10, 130, 80, 30);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return passwordTitle;
    }

    private JTextField getPasswordText() {
        try {
            if (passwordText == null) {
                passwordText = new JTextField();
                passwordText.setName("PasswordText");
                passwordText.setFont(new Font("Consolas", Font.PLAIN, 14));
                passwordText.setBounds(90, 130, 160, 30);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return passwordText;
    }

    private JLabel getDatabaseTitle() {
        try {
            if (databaseTitle == null) {
                databaseTitle = new JLabel();
                databaseTitle.setName("DatabaseTitle");
                databaseTitle.setText("Database: ");
                databaseTitle.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                databaseTitle.setBounds(10, 170, 80, 30);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return databaseTitle;
    }

    private JTextField getDatabaseText() {
        try {
            if (databaseText == null) {
                databaseText = new JTextField();
                databaseText.setName("DatabaseText");
                databaseText.setFont(new Font("Consolas", Font.PLAIN, 14));
                databaseText.setBounds(90, 170, 160, 30);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return databaseText;
    }

    private JButton getButtonConnect() {
        try {
            if (buttonConnect == null) {
                buttonConnect = new JButton();
                buttonConnect.setName("ConnectButton");
                buttonConnect.setText("Connect");
                buttonConnect.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                buttonConnect.setFocusable(false);
                buttonConnect.setBounds(10, 210, 90, 30);
                buttonConnect.addActionListener(e -> loadTablesIntoComboBox(false, "", null));
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return buttonConnect;
    }

    private JLabel getConnectStatus() {
        try {
            if (connectStatus == null) {
                connectStatus = new JLabel();
                connectStatus.setName("ConnectStatus");
                connectStatus.setText("");
                connectStatus.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                connectStatus.setForeground(Color.ORANGE);
                connectStatus.setBounds(110, 210, 120, 30);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return connectStatus;
    }

    private JComboBox<String> getDatatableList() {
        try {
            if (datatableList == null) {
                datatableList = new JComboBox<>();
                datatableList.setName("DatatableList");
                datatableList.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                datatableList.setFocusable(false);
                datatableList.setBounds(10, 250, 115, 30);
                datatableList.addActionListener(e -> sqlCommandText.setText("SELECT * FROM " + datatableList.getSelectedItem()));
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return datatableList;
    }

    private JButton getButtonSelect() {
        try {
            if (buttonSelect == null) {
                buttonSelect = new JButton();
                buttonSelect.setName("SelectButton");
                buttonSelect.setText("Select");
                buttonSelect.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                buttonSelect.setFocusable(false);
                buttonSelect.setBounds(135, 250, 80, 30);
                buttonSelect.addActionListener(e -> {
                    new Thread(() -> loadTablesIntoComboBox(true, (String) datatableList.getSelectedItem(), "SELECT")).start();
                    try {
                        Thread.sleep(800);
                    } catch (Throwable ex) {
                        showErrorPopup(ex);
                    }
                    int option = JOptionPane.showConfirmDialog(null, getCommandPopupPanel(), "Select Control Panel", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                    if (option == JOptionPane.OK_OPTION) {
                        sqlCommandText.setText(buildCommandText.getText());
                    }
                });
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return buttonSelect;
    }

    private JButton getButtonInsert() {
        try {
            if (buttonInsert == null) {
                buttonInsert = new JButton();
                buttonInsert.setName("InsertButton");
                buttonInsert.setText("Insert");
                buttonInsert.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                buttonInsert.setFocusable(false);
                buttonInsert.setBounds(225, 250, 80, 30);
                buttonInsert.addActionListener(e -> {
                    new Thread(() -> loadTablesIntoComboBox(true, (String) datatableList.getSelectedItem(), "INSERT")).start();
                    int option = JOptionPane.showConfirmDialog(null, getSecondCommandPopupPanel(), "Insert Control Panel", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                    if (option == JOptionPane.OK_OPTION) {
                        sqlCommandText.setText(secondBuildCommandText.getText());
                    }
                });
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return buttonInsert;
    }

    private JButton getButtonUpdate() {
        try {
            if (buttonUpdate == null) {
                buttonUpdate = new JButton();
                buttonUpdate.setName("UpdateButton");
                buttonUpdate.setText("Update");
                buttonUpdate.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                buttonUpdate.setFocusable(false);
                buttonUpdate.setBounds(315, 250, 80, 30);
                buttonUpdate.addActionListener(e -> {
                    new Thread(() -> loadTablesIntoComboBox(true, (String) datatableList.getSelectedItem(), "UPDATE")).start();
                    int option = JOptionPane.showConfirmDialog(null, getSecondCommandPopupPanel(), "Update Control Panel", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                    if (option == JOptionPane.OK_OPTION) {
                        sqlCommandText.setText(secondBuildCommandText.getText());
                    }
                });
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return buttonUpdate;
    }

    private JButton getButtonDelete() {
        try {
            if (buttonDelete == null) {
                buttonDelete = new JButton();
                buttonDelete.setName("DeleteButton");
                buttonDelete.setText("Delete");
                buttonDelete.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                buttonDelete.setFocusable(false);
                buttonDelete.setBounds(405, 250, 80, 30);
                buttonDelete.addActionListener(e -> sqlCommandText.setText("DELETE * FROM " + datatableList.getSelectedItem()));
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return buttonDelete;
    }

    private JTextArea getSqlCommandText() {
        try {
            if (sqlCommandText == null) {
                sqlCommandText = new JTextArea();
                sqlCommandText.setName("SqlCommandText");
                sqlCommandText.setText("");
                sqlCommandText.setFont(new Font("Consolas", Font.PLAIN, 12));
                sqlCommandText.setLineWrap(true);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return sqlCommandText;
    }

    private JScrollPane getCommandScrollPane() {
        if (commandScrollPane == null) {
            try {
                commandScrollPane = new JScrollPane(getSqlCommandText());
                commandScrollPane.setName("CommandScrollPane");
                commandScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
                commandScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
                commandScrollPane.setBounds(10, 290, 475, 130);
            } catch (Throwable ex) {
                showErrorPopup(ex);
            }
        }
        return commandScrollPane;
    }

    private JButton getButtonCopy() {
        try {
            if (buttonCopy == null) {
                buttonCopy = new JButton();
                buttonCopy.setName("CopyButton");
                buttonCopy.setText("Copy");
                buttonCopy.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                buttonCopy.setFocusable(false);
                buttonCopy.setBounds(10, 430, 100, 30);
                buttonCopy.addActionListener(e -> {
                    StringSelection selection = new StringSelection(sqlCommandText.getText());
                    Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                    clipboard.setContents(selection, null);
                });
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return buttonCopy;
    }

    private JButton getButtonReset() {
        try {
            if (buttonReset == null) {
                buttonReset = new JButton();
                buttonReset.setName("ResetButton");
                buttonReset.setText("Reset");
                buttonReset.setFont(new Font("Comic Sans Ms", Font.PLAIN, 14));
                buttonReset.setFocusable(false);
                buttonReset.setBounds(120, 430, 100, 30);
                buttonReset.addActionListener(e -> sqlCommandText.setText("SELECT * FROM " + datatableList.getSelectedItem()));
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return buttonReset;
    }

    // Command Popup
    private JPanel getCommandPopupPanel() {
        try {
            if (commandPopupPanel == null) {
                commandPopupPanel = new JPanel();
                commandPopupPanel.setName("CommandPopupPanel");
                commandPopupPanel.setLayout(null);
                commandPopupPanel.setPreferredSize(new Dimension(400, 250));
                commandPopupPanel.add(getCheckBoxScrollPane(), getCheckBoxScrollPane().getName());
                commandPopupPanel.add(getCommandBuildScrollPane(), getCommandBuildScrollPane().getName());
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return commandPopupPanel;
    }

    private JPanel getSecondCommandPopupPanel() {
        try {
            if (secondCommandPopupPanel == null) {
                secondCommandPopupPanel = new JPanel();
                secondCommandPopupPanel.setName("SecondCommandPopupPanel");
                secondCommandPopupPanel.setLayout(null);
                secondCommandPopupPanel.setPreferredSize(new Dimension(400, 300));
                secondCommandPopupPanel.add(getColumnsTablePanel(), getColumnsTablePanel().getName());
                secondCommandPopupPanel.add(getSecondCommandBuildScrollPane(), getSecondCommandBuildScrollPane().getName());
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return secondCommandPopupPanel;
    }

    private JPanel getCheckBoxPanel() {
        try {
            if (checkBoxPanel == null) {
                checkBoxPanel = new JPanel();
                checkBoxPanel.setName("CheckBoxPanel");
                checkBoxPanel.setLayout(new BoxLayout(checkBoxPanel, BoxLayout.Y_AXIS));
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return checkBoxPanel;
    }

    private JScrollPane getCheckBoxScrollPane() {
        try {
            if (checkBoxScrollPane == null) {
                checkBoxScrollPane = new JScrollPane(getCheckBoxPanel());
                checkBoxScrollPane.setName("CheckBoxScrollPane");
                checkBoxScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
                checkBoxScrollPane.setBounds(10, 10, 250, 100);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return checkBoxScrollPane;
    }

    private JTextArea getBuildCommandText() {
        try {
            if (buildCommandText == null) {
                buildCommandText = new JTextArea();
                buildCommandText.setName("BuildCommandText");
                buildCommandText.setText("");
                buildCommandText.setFont(new Font("Consolas", Font.PLAIN, 12));
                buildCommandText.setLineWrap(true);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return buildCommandText;
    }

    private JScrollPane getCommandBuildScrollPane() {
        try {
            if (commandBuildScrollPane == null) {
                commandBuildScrollPane = new JScrollPane(getBuildCommandText());
                commandBuildScrollPane.setName("CommandBuildScrollPane");
                commandBuildScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
                commandBuildScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
                commandBuildScrollPane.setBounds(10, 120, 380, 120);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return commandBuildScrollPane;
    }

    private JTable getColumnsTable(DefaultTableModel model) {
        try {
            if (columnsTable == null) {
                columnsTable = new JTable(model);
                columnsTable.setName("ColumnsTable");
                columnsTable.setRowHeight(24);
                columnsTable.setFont(new Font("Comic Sans Ms", Font.PLAIN, 12));
                columnsTable.setFocusable(false);
                columnsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
                columnsTable.putClientProperty("terminateEditOnFocusLost", Boolean.TRUE);

                JTableHeader jTableHeader = columnsTable.getTableHeader();
                jTableHeader.setFont(new Font("Comic Sans Ms", Font.BOLD, 14));
                jTableHeader.setBackground(Color.gray);
                jTableHeader.setResizingAllowed(false);
                jTableHeader.setReorderingAllowed(false);
                jTableHeader.setFocusable(false);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return columnsTable;
    }

    private JScrollPane getColumnsTableScrollPane() {
        try {
            if (columnsTableScrollPane == null) {
                model = new DefaultTableModel(tableData, TABLE_HEADERS) {
                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return column == 1;
                    }
                };
                model.addTableModelListener(e -> updatingSqlCommand(model.getRowCount()));
                columnsTableScrollPane = new JScrollPane(getColumnsTable(model));
                columnsTableScrollPane.setName("ColumnsTableScrollPane");
                columnsTableScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
                columnsTableScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return columnsTableScrollPane;
    }

    private void updatingSqlCommand(int rowCount) {
        String command = "";
        switch (checkMode) {
            case "INSERT":
                StringBuilder columnName = new StringBuilder();
                StringBuilder columnData = new StringBuilder();
                for (int i = 0; i < rowCount; i++) {
                    if (i == 0) {
                        columnName.append(model.getValueAt(i, 0).toString());
                        columnData.append(model.getValueAt(i, 1).toString());
                    } else {
                        columnName.append(", ").append(model.getValueAt(i, 0).toString());
                        columnData.append(", ").append(model.getValueAt(i, 1).toString());
                    }
                }
                command = "INSERT INTO " + datatableList.getSelectedItem() + " (" + columnName + ") VALUES (" + columnData + ") WHERE 1";
                break;
            case "UPDATE":
                StringBuilder columnAndValue = new StringBuilder();
                for (int i = 0; i < rowCount; i++) {
                    if (i == 0) {
                        columnAndValue.append(model.getValueAt(i, 0).toString());
                        columnAndValue.append(" = ");
                        columnAndValue.append(model.getValueAt(i, 1).toString());
                    } else {
                        columnAndValue.append(", ");
                        columnAndValue.append(model.getValueAt(i, 0).toString());
                        columnAndValue.append(" = ");
                        columnAndValue.append(model.getValueAt(i, 1).toString());
                    }
                }
                command = "UPDATE " + datatableList.getSelectedItem() + " SET " + columnAndValue + " WHERE 1";
                break;
        }

        secondBuildCommandText.setText(command);
    }

    private JPanel getColumnsTablePanel() {
        try {
            if (columnsTablePanel == null) {
                columnsTablePanel = new JPanel();
                columnsTablePanel.setName("ColumnsTablePanel");
                columnsTablePanel.setLayout(new BoxLayout(columnsTablePanel, BoxLayout.Y_AXIS));
                columnsTablePanel.setBounds(10, 10, 380, 170);
                columnsTablePanel.add(getColumnsTableScrollPane(), getColumnsTableScrollPane().getName());
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return columnsTablePanel;
    }

    private JTextArea getSecondBuildCommandText() {
        try {
            if (secondBuildCommandText == null) {
                secondBuildCommandText = new JTextArea();
                secondBuildCommandText.setName("SecondBuildCommandText");
                secondBuildCommandText.setText("");
                secondBuildCommandText.setFont(new Font("Consolas", Font.PLAIN, 12));
                secondBuildCommandText.setLineWrap(true);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return secondBuildCommandText;
    }

    private JScrollPane getSecondCommandBuildScrollPane() {
        try {
            if (secondCommandBuildScrollPane == null) {
                secondCommandBuildScrollPane = new JScrollPane(getSecondBuildCommandText());
                secondCommandBuildScrollPane.setName("SecondCommandBuildScrollPane");
                secondCommandBuildScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
                secondCommandBuildScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
                secondCommandBuildScrollPane.setBounds(10, 190, 380, 100);
            }
        } catch (Throwable ex) {
            showErrorPopup(ex);
        }
        return secondCommandBuildScrollPane;
    }

    private void setObjectsEnable(boolean enable) {
        radioButtonMySql.setEnabled(!enable);
        radioButtonSqlServer.setEnabled(!enable);
        serverText.setEnabled(!enable);
        usernameText.setEnabled(!enable);
        passwordText.setEnabled(!enable);
        databaseText.setEnabled(!enable);
        buttonConnect.setEnabled(!enable);

        datatableList.setEnabled(enable);
        buttonSelect.setEnabled(enable);
        buttonInsert.setEnabled(enable);
        buttonUpdate.setEnabled(enable);
        buttonDelete.setEnabled(enable);
        sqlCommandText.setEnabled(enable);
        buttonCopy.setEnabled(enable);
        buttonReset.setEnabled(enable);
    }

    private void loadTablesIntoComboBox(boolean searchForColumns, String datatable, String module) {
        String jdbcUrl;

        if (radioButtonMySql.isSelected()) {
            jdbcUrl = "jdbc:mysql://" + serverText.getText() + ":3306/" + databaseText.getText();
        } else {
            jdbcUrl = "jdbc:sqlserver://" + serverText.getText() + ":1433;databaseName=" + databaseText.getText();
        }
        String username = usernameText.getText();
        String password = passwordText.getText();

        Connection connection = null;
        ResultSet resultSet;

        try {
            if (radioButtonMySql.isSelected()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } else {
                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            }
            connection = DriverManager.getConnection(jdbcUrl, username, password);
            connectStatus.setText("Connect!");
            connectStatus.setForeground(Color.GREEN);
            setObjectsEnable(true);

            DatabaseMetaData metaData = connection.getMetaData();

            if (searchForColumns) {
                resultSet = metaData.getColumns(null, null, datatable, "%");

                JPanel checkBoxPanel = getCheckBoxPanel();
                JTextArea buildCommandText = getBuildCommandText();

                checkBoxPanel.removeAll();
                checkBoxPanel.revalidate();
                checkBoxPanel.repaint();

                switch (module) {
                    case "SELECT":
                        handlingSelectCommand(buildCommandText, datatable, resultSet, checkBoxPanel);
                        break;
                    case "INSERT":
                        checkMode = "INSERT";
                        handlingInsertCommand(secondBuildCommandText, datatable, resultSet);
                        break;
                    case "UPDATE":
                        checkMode = "UPDATE";
                        handlingUpdateCommand(secondBuildCommandText, datatable, resultSet);
                        break;
                }

            } else {
                resultSet = metaData.getTables(null, null, "%", new String[]{"TABLE"});
                datatableList.removeAllItems();
                while (resultSet.next()) {
                    String tableName = resultSet.getString("TABLE_NAME");
                    datatableList.addItem(tableName);
                }
                sqlCommandText.setText("SELECT * FROM " + datatableList.getItemAt(0) + " WHERE 1");
            }
        } catch (Throwable ex) {
            connectStatus.setText("Connect Failed!");
            connectStatus.setForeground(Color.RED);
        } finally {
            try {
                assert connection != null;
                connection.close();
            } catch (Throwable ex) {
                showErrorPopup(ex);
            }
        }
    }

    private static void handlingSelectCommand(JTextArea buildCommandText, String datatable, ResultSet resultSet, JPanel checkBoxPanel) throws SQLException {
        StringBuilder selectedColumns = new StringBuilder("*");
        buildCommandText.setText("SELECT * FROM " + datatable);

        while (resultSet.next()) {
            String columnName = resultSet.getString("COLUMN_NAME");
            JCheckBox checkBox = new JCheckBox(columnName);
            checkBox.setFont(new Font("Comic Sans Ms", Font.PLAIN, 12));
            checkBox.setFocusable(false);
            checkBox.addItemListener(e -> {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    removeColumnInStringBuilder("*", selectedColumns, true, columnName);
                } else if (e.getStateChange() == ItemEvent.DESELECTED) {
                    removeColumnInStringBuilder(", " + columnName, selectedColumns, false, null);
                    removeColumnInStringBuilder(columnName + ", ", selectedColumns, false, null);
                    if (selectedColumns.length() == columnName.length()) {
                        removeColumnInStringBuilder(columnName, selectedColumns, false, null);
                    }
                }
                if (selectedColumns.toString().isEmpty()) {
                    selectedColumns.append("*");
                }
                buildCommandText.setText("SELECT " + selectedColumns + " FROM " + datatable + " WHERE 1");
            });
            checkBoxPanel.add(checkBox);
        }
    }

    private void handlingInsertCommand(JTextArea buildCommandText, String datatable, ResultSet resultSet) throws SQLException {
        StringBuilder columns = new StringBuilder();
        StringBuilder values = new StringBuilder();

        StringBuilder data = new StringBuilder();

        while (resultSet.next()) {
            String columnName = resultSet.getString("COLUMN_NAME");
            data.append(columnName).append(" ");
            if (columns.toString().isEmpty()) {
                columns.append(columnName);
                values.append("NULL");
            } else {
                columns.append(", ").append(columnName);
                values.append(", ").append("NULL");
            }
        }

        String[] splitData = data.toString().split(" ");
        tableData = new String[splitData.length][2];
        for (int i = 0; i < splitData.length; i++) {
            tableData[i][0] = splitData[i];
            tableData[i][1] = "NULL";
        }
        model.setDataVector(tableData, TABLE_HEADERS);

        buildCommandText.setText("INSERT INTO " + datatable + " (" + columns + ") VALUES (" + values + ") WHERE 1");
    }

    private static void handlingUpdateCommand(JTextArea buildCommandText, String datatable, ResultSet resultSet) throws SQLException {
        StringBuilder columnsAndValues = new StringBuilder();
        StringBuilder data = new StringBuilder();
        while (resultSet.next()) {
            String columnName = resultSet.getString("COLUMN_NAME");
            data.append(columnName).append(" ");
            if (columnsAndValues.toString().isEmpty()) {
                columnsAndValues.append(columnName).append(" = NULL");
            } else {
                columnsAndValues.append(", ").append(columnName).append(" = NULL");
            }
        }

        String[] splitData = data.toString().split(" ");
        tableData = new String[splitData.length][2];
        for (int i = 0; i < splitData.length; i++) {
            tableData[i][0] = splitData[i];
            tableData[i][1] = "NULL";
        }
        model.setDataVector(tableData, TABLE_HEADERS);

        buildCommandText.setText("UPDATE " + datatable + " SET " + columnsAndValues + " WHERE 1");
    }

    private static void removeColumnInStringBuilder(String columnToRemove, StringBuilder selectedColumns, boolean extra, String extraName) {
        int index = selectedColumns.indexOf(columnToRemove);
        if (extra) {
            if (index != -1) {
                selectedColumns.delete(index, index + columnToRemove.length());
                selectedColumns.append(extraName);
            } else {
                selectedColumns.append(", ").append(extraName);
            }
        } else {
            if (index != -1) {
                selectedColumns.delete(index, index + columnToRemove.length());
            }
        }
    }

    private static String getStackTraceText(Throwable ex) {
        StringWriter stringWriter = new StringWriter();
        ex.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString().replace("\t", " ");
    }

    private static void showErrorPopup(Throwable ex) {
        JTextArea textArea = new JTextArea(getStackTraceText(ex));
        textArea.setEditable(false);
        textArea.setFont(new Font("Consolas", Font.PLAIN, 16));

        JScrollPane errorScrollPane = new JScrollPane(textArea);
        errorScrollPane.setPreferredSize(new Dimension(600, 400));
        JOptionPane.showMessageDialog(null, errorScrollPane, "Error", JOptionPane.ERROR_MESSAGE);
    }

}