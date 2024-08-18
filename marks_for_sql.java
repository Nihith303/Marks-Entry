import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class marks_for_sql implements ActionListener {
    private final String JDBC_URL = "jdbc:mysql://localhost:3306/college";
    private final String USER = "root";
    private final String PASSWORD = "Nihith&*3003";
    Connection connection = null;
    Statement statement = null;
    ResultSet resultSet =  null;
    PreparedStatement PS = null;
    Label l1, l2, l3, l4, l5, l6;
    TextField t1, t2, t3, t4, t5;
    Button but, sea;
    Frame f;

    public marks_for_sql() {
        f = new Frame();
        l1 = new Label("Name : ");
        l2 = new Label("Reg_no : ");
        l3 = new Label("PYTHON : ");
        l4 = new Label("JAVA : ");
        l5 = new Label("DBMS : ");
        l6 = new Label("Enter the marks of student in");
        t1 = new TextField();
        t2 = new TextField();
        t3 = new TextField();
        t4 = new TextField();
        t5 = new TextField();
        but = new Button("Submit");
        sea = new Button("View Table");
        l1.setBounds(20, 50, 50, 20);
        l2.setBounds(20, 80, 50, 20);
        l3.setBounds(20, 130, 50, 20);
        l4.setBounds(20, 160, 50, 20);
        l5.setBounds(20, 190, 50, 20);
        l6.setBounds(40, 100, 160, 20);
        t1.setBounds(80, 50, 100, 20);
        t2.setBounds(80, 80, 100, 20);
        t3.setBounds(80, 130, 100, 20);
        t4.setBounds(80, 160, 100, 20);
        t5.setBounds(80, 190, 100, 20);
        but.setBounds(25, 240, 50, 20);
        sea.setBounds(175, 240, 75, 20);
        but.addActionListener(this);
        sea.addActionListener(this);
        f.add(l1);  f.add(t1);
        f.add(l2);  f.add(t2);
        f.add(l3);  f.add(t3);
        f.add(l4);  f.add(t4);
        f.add(l5);  f.add(t5);
        f.add(l6);  f.add(but);
        f.add(sea);
        f.setSize(300, 300);
        f.setLayout(null);
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == but) {
            Dialog dialog = new Dialog(f, "Verification", true);
            Label l1 = new Label("Name   : " + t1.getText());
            Label l2 = new Label("Reg_No : " + t2.getText());
            Label l3 = new Label("Python : " + t3.getText());
            Label l4 = new Label("Java   : " + t4.getText());
            Label l5 = new Label("DBMS   : " + t5.getText());
            Button cancel = new Button("cancel");
            Button confirm = new Button("confirm");
            l1.setBounds(25, 40, 150, 15);
            l2.setBounds(25, 65, 150, 15);
            l3.setBounds(25, 90, 150, 15);
            l4.setBounds(25, 115, 150, 15);
            l5.setBounds(25, 140, 150, 15);
            cancel.setBounds(40, 160, 50, 15);
            confirm.setBounds(120, 160, 50, 15);
            dialog.add(l1);  dialog.add(l2);
            dialog.add(l3);  dialog.add(l4);
            dialog.add(l5);  dialog.add(cancel);
            dialog.add(confirm);
            cancel.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    dialog.dispose();
                }
            });
            confirm.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent q) {
                    dialog.setVisible(false);
                    insert();
                }
            });
            dialog.setLayout(null);
            dialog.setSize(200, 200);
            dialog.setVisible(true);
        }else if(e.getSource() == sea){
            search(t2.getText());
        }
    }

    public void insert() {
        String name = null;
        long reg_no = 0;
        int py = 0, ja = 0, bd = 0;
        try {
            name = t1.getText();
            reg_no = Long.parseLong(t2.getText());
            py = Integer.parseInt(t3.getText());
            ja = Integer.parseInt(t4.getText());
            bd = Integer.parseInt(t5.getText());
            int no_row = 0;
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
                String sqlQuery = "insert into marks values (?, ?, ?, ?, ?)";
                PS = connection.prepareStatement(sqlQuery);
                PS.setString(1, name);
                PS.setLong(2, reg_no);
                PS.setInt(3, py);
                PS.setInt(4, ja);
                PS.setInt(5, bd);
                no_row = PS.executeUpdate();
                if (no_row == 0)
                    dialogbox("Insertion Failed");
                else
                    dialogbox("Insertion Successful");
            } catch (SQLIntegrityConstraintViolationException n) {
                dialogbox("Duplicate data in Primary value");
            } catch (SQLException | ClassNotFoundException x) {
                x.printStackTrace();
            } finally {
                try {
                    if (connection != null)
                        connection.close();
                } catch (SQLException q) {
                    dialogbox("Connention is not closed");
                }
            }
        } catch (NumberFormatException ex) {
            dialogbox("Enter appropiate values");
        }
    }

    public void search(String no_to_search){
        final byte le_la = 10;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
            statement = connection.createStatement();
            // String query= "select * from marks where reg_no = "+no_to_search;
            String query = "select * from marks order by reg_no";
            resultSet = statement.executeQuery(query);
            Dialog di = new Dialog(f, "Result Table", true);
            Label l1 = new Label("Name");
            l1.setBounds(20, 40, 100, 15);
            Label l2 = new Label("Reg_NO");
            l2.setBounds(120, 40, 100, 15);
            Label l3 = new Label("Python");
            l3.setBounds(220, 40, 50, 15);
            Label l4 = new Label("Java");
            l4.setBounds(270, 40, 50, 15);
            Label l5 = new Label("DBMS");
            l5.setBounds(320, 40, 50, 15);
            Label l6 = new Label("-------------------------------------------------------------------------------------------------");
            l6.setBounds(20, 55, 335, 10);
            di.add(l1); di.add(l2); di.add(l3); di.add(l4); di.add(l5); di.add(l6);
            int y = 70, i = 0;
            Label[] st_name = new Label[le_la];
            Label[] st_reg = new Label[le_la];
            Label[] st_py = new Label[le_la];
            Label[] st_java = new Label[le_la];
            Label[] st_dbms = new Label[le_la];
            while(resultSet.next()){
                st_name[i] = new Label(resultSet.getString("student_name"));
                st_name[i].setBounds(20, y, 100, 15);
                st_reg[i] = new Label(Long.toString(resultSet.getLong("reg_no")));
                st_reg[i].setBounds(120, y, 100, 15);
                st_py[i] = new Label(Integer.toString(resultSet.getInt("python")));
                st_py[i].setBounds(220, y, 50, 15);
                st_java[i] = new Label(Integer.toString(resultSet.getInt("java")));
                st_java[i].setBounds(270, y, 50, 15);
                st_dbms[i] = new Label(Integer.toString(resultSet.getInt("dbms")));
                st_dbms[i].setBounds(320, y, 50, 15);
                di.add(st_name[i]); di.add(st_reg[i]); di.add(st_py[i]); di.add(st_java[i]); di.add(st_dbms[i]);
                y += 20; i++;
            }
            Button close = new Button("Close Table");
            close.setBounds(150, y+5, 100, 15);
            close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                di.dispose();
                }
            });
            di.add(close);
            di.setLayout(null);
            di.setSize(400, y+40);
            di.setVisible(true);
        }catch(SQLException | ClassNotFoundException e){
            e.printStackTrace();
        }finally{
            try{
            if(resultSet != null)   resultSet.close();
            if(statement != null)   statement.close();
            if(connection != null)  connection.close();
            }catch(SQLException a){
                a.printStackTrace();
            }
        }
    }

    public void dialogbox(String result_label) {
        Dialog d = new Dialog(f, "Opertion Result", true);
        d.setLayout(new FlowLayout());
        d.add(new Label(result_label));
        Button closeButton = new Button("Close");
        d.add(closeButton);
        closeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                d.dispose();
            }
        });
        d.setSize(200, 100);
        d.setVisible(true);
    }
    public static void main(String[] args) {
        new marks_for_sql();
    }
}
