package cos2103_hw_1;

import javax.swing.JOptionPane;

public class COS2103_HW_1 extends javax.swing.JFrame {
    Employee employees[];
    int count = -1;
    
    public COS2103_HW_1() {
        initComponents();
    }

    // Todo: กำหนด Size ของ Array
    private void as_buttonActionPerformed(java.awt.event.ActionEvent evt) {                                          
        String input = as_input.getText();

        try {
            int size = Integer.parseInt(input);
            employees = new Employee[size];

            jPanel2.setVisible(false);
            jPanel1.setVisible(true);

            insert(0, "A003", "บุคคล", "นาย", "บุญมาก", "สุขขี", 45, 42500);
            insert(1, "A002", "บัญชี", "นางสาว", "งามตา", "สดใส", 25, 25000);
            insert(0, "A001", "บุคคล", "นาย", "บุญมี", "เสริมสุข", 30, 32500);

            switchPage(3);

        } catch (NumberFormatException e) {
            as_alert.setText("กรุณาป้อนจำนวนพนักงานเป็นตัวเลข");
        }
    }

    // Todo: Navigation
    public void switchPage(int page) {
        search_page.setVisible(false);
        employee_list_page.setVisible(false);
        employee_page.setVisible(false);
        add_employee_page.setVisible(false);
        del_employee_page.setVisible(false);

        switch (page) {
            case 0: 
                employee_list_page.setVisible(true); 
                showEmployeeList();
                break;

            case 1: 
                employee_page.setVisible(true); 
                showEmployee();
                break;
            case 2: search_page.setVisible(true); break;
            case 3: add_employee_page.setVisible(true); break;
            case 4: del_employee_page.setVisible(true); break;
        }
    }

    private void nav_item2MouseClicked(java.awt.event.MouseEvent evt) {
        switchPage(0); // Todo: รายชื่อทั้งหมด
    }

    private void nav_item3MouseClicked(java.awt.event.MouseEvent evt) {
        if (employees[current_pos] == null) {
            for (int i = 0; i < employees.length; i++) {
                if (employees[i] != null) {
                    current_pos = i;
                    break;
                }
            }
        }

        switchPage(1); // Todo: รายบุคคล   
    }

    private void nav_item1MouseClicked(java.awt.event.MouseEvent evt) {
        switchPage(2); // Todo: ค้นหา
    }
    
    private void nav_item4MouseClicked(java.awt.event.MouseEvent evt) {
        switchPage(3); // Todo: เพิ่มรายชื่อ
    }

    private void nav_item5MouseClicked(java.awt.event.MouseEvent evt) {
        switchPage(4); // Todo: ลบ
    }

    // Todo: แสดงรายชื่อรายบุคคล
    int current_pos = 0;
    public void showEmployee() {
        if (count >= 0) {
            Employee e = employees[current_pos];

            ep_id.setText("หมายเลขประจำตัว : " + e.id);
            ep_dvs.setText("แผนก : " + e.division);
            ep_fname.setText("ชื่อ : " + e.namePrefix + e.fName);
            ep_lname.setText("นามสกุล : " + e.lName);
            ep_age.setText("อายุ : " + e.age);
            ep_salary.setText("เงินเดือน : " + e.salary);
            ep_current_pos.setText("" + (current_pos + 1));

            ep_next_pos.setVisible(true);
            ep_back_pos.setVisible(true);

            if (count == 0) {
                ep_next_pos.setVisible(false);
                ep_back_pos.setVisible(false);
            } else if (current_pos == count) {
                ep_next_pos.setVisible(false);
            } else if (current_pos == 0) {
                ep_back_pos.setVisible(false);
            } 
        } else {
            ep_next_pos.setVisible(false);
            ep_back_pos.setVisible(false);
            ep_current_pos.setText("-");
            ep_id.setText("หมายเลขประจำตัว : ");
            ep_dvs.setText("แผนก : ");
            ep_fname.setText("ชื่อ : ");
            ep_lname.setText("นามสกุล : ");
            ep_age.setText("อายุ : ");
            ep_salary.setText("เงินเดือน : ");
        }
    }

    private void ep_next_posActionPerformed(java.awt.event.ActionEvent evt) {
        current_pos = current_pos + 1;
        showEmployee();
    }

    private void ep_back_posActionPerformed(java.awt.event.ActionEvent evt) {
        current_pos = current_pos - 1;
        showEmployee();
    }

    // Todo: แสดงรายชื่อทั้งหมด
    public void showEmployeeList() {
        el_td_id.setText("");
        el_td_fname.setText("");
        el_td_lname.setText("");
        el_td_age.setText("");
        el_td_dvs.setText("");
        el_td_salary.setText("");

        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null) {
                Employee e = employees[i];
    
                el_td_id.setText(el_td_id.getText() + e.id + "\n");
                el_td_fname.setText(el_td_fname.getText() + e.namePrefix + e.fName + "\n");
                el_td_lname.setText(el_td_lname.getText() + e.lName + "\n");
                el_td_age.setText(el_td_age.getText() + e.age + "\n");
                el_td_dvs.setText(el_td_dvs.getText() + e.division + "\n");
                el_td_salary.setText(el_td_salary.getText() + e.salary + "\n");
            }
        }
    }

    // Todo: เรียงรายชื่อ
    public void sortEmployees() {
        for (int i = 0; i <= count; i++) {
            for (int j = 0; j < count - i; j++) {

                if (employees[j].id.compareTo(employees[j + 1].id) > 0) {
                    Employee temp = employees[j];

                    employees[j] = employees[j + 1];
                    employees[j + 1] = temp;
                }
            }
        }
    }

    private void el_sort_btnActionPerformed(java.awt.event.ActionEvent evt) {
        sortEmployees();
        showEmployeeList();  
    }

    // Todo: ค้นหารายชื่อ
    public int searchEmployee(String id) {
        for (int i = 0; i <= count; i++) {
            if (employees[i].id.equals(id)) {
                return i;
            }
        }

        return -1;
    }

    private void sp_btnActionPerformed(java.awt.event.ActionEvent evt) {
        current_pos = searchEmployee(sp_input.getText());

        if (current_pos >= 0) {
            switchPage(1);
            sp_input.setText("");
        } else {
            sp_alert.setText("ไม่พบข้อมูลพนักงาน");
        }
    }

    // Todo: เพิ่มรายชื่อ
    public boolean insert(int index, String id, String division, String namePrefix, String fname, String lname, int age, double salary) {
        
        if (count < employees.length - 1) {
            Employee data = new Employee(id, namePrefix, fname, lname, age, division, salary);
            
            for (int i = count; i >= index ; i--) {
                employees[i + 1] = employees[i];
            }

            employees[index] = data;
            count++;

            return true;
        }

        return false;
    }

    private void ae_id_inputActionPerformed(java.awt.event.ActionEvent evt) {}
    private void ae_lname_inputActionPerformed(java.awt.event.ActionEvent evt) {}
    private void ae_age_inputActionPerformed(java.awt.event.ActionEvent evt) {}
    private void ae_salary_inputActionPerformed(java.awt.event.ActionEvent evt) {}
    
    private void ae_submit_btnActionPerformed(java.awt.event.ActionEvent evt) {                                              
        
        String pos_input = ae_add_pos_input.getText();
        String id = ae_id_input.getText();
        String division = ae_dvs_select.getSelectedItem().toString();
        String namePrefix = ae_fname_select.getSelectedItem().toString();
        String fname = ae_fname_input.getText();
        String lname = ae_lname_input.getText();
        String age_input = ae_age_input.getText();
        String salary_input = ae_salary_input.getText();
        int index, age;
        double salary;

        ae_alert.setText("");

        if (pos_input.equals("")) {
            ae_alert.setText("กรุณาป้อนตำแหน่งที่ต้องการแทรกข้อมูล");
        } else if (id.equals("")) {
            ae_alert.setText("กรุณาป้อนหมายเลขประจำตัว");
        } else if (division.equals("-- เลือกแผนก --")) {
            ae_alert.setText("กรุณาเลือกแผนก");
        } else if (namePrefix.equals("คำนำหน้า")) {
            ae_alert.setText("กรุณาเลือกคำนำหน้า");
        } else if (fname.equals("")) {
            ae_alert.setText("กรุณาป้อนชื่อ");
        } else if (lname.equals("")) {
            ae_alert.setText("กรุณาป้อนนามสกุล");
        } else if (age_input.equals("")) {
            ae_alert.setText("กรุณาป้อนอายุ");
        } else if (salary_input.equals("")) {
            ae_alert.setText("กรุณาป้อนเงินเดือน");
        } else {

            try {
                index = Integer.parseInt(pos_input) - 1;
                age = Integer.parseInt(age_input);
                salary = Double.parseDouble(salary_input);

                if (index >= 0) {
                    if (insert(index, id, division, namePrefix, fname, lname, age, salary)) {
                        ae_add_pos_input.setText("");
                        ae_id_input.setText("");
                        ae_dvs_select.setSelectedIndex(0);
                        ae_fname_select.setSelectedIndex(0);
                        ae_fname_input.setText("");
                        ae_lname_input.setText("");
                        ae_age_input.setText("");
                        ae_salary_input.setText("");
                        
                        JOptionPane.showMessageDialog(null, "Save success");
                    } else {
                        JOptionPane.showMessageDialog(null, "Array Full");
                    }
                } else {
                    ae_alert.setText("กรุณาป้อนตำแหน่งที่มากกว่า 0");
                }

            } catch (NumberFormatException e) {
                ae_alert.setText("กรุณาป้อนตำแหน่ง, เงินเดือน, อายุเป็นตัวเลข");
            }
        }         
    }

    // Todo: ลบรายชื่อ
    public void deleteEmployees(int pos) {
        for (int i = pos; i < count; i++) {
            employees[i] = employees[i + 1];
        }
        
        employees[count] = null;
        count--;
        JOptionPane.showMessageDialog(null, "Delete success");
    }

    private void dp_search_btnActionPerformed(java.awt.event.ActionEvent evt) {
        int pos = searchEmployee(dp_search_input.getText());

        if (pos != -1) {
            Employee e = employees[pos];

            dp_pos.setText("" + pos);
            dp_fname.setText("ชื่อ : " + e.namePrefix + e.fName);
            dp_lname.setText("นามสกุล : " + e.lName);            
            dp_age.setText("อายุ : " + e.age);
            dp_dvs.setText("แผนก : " + e.division);
            dp_salary.setText("เงินเดือน : " + e.salary);
        } else {
            JOptionPane.showMessageDialog(null, "Employee not found");
        }
    }

    private void dp_del_btnActionPerformed(java.awt.event.ActionEvent evt) {
        deleteEmployees(Integer.parseInt(dp_pos.getText()));

        dp_search_input.setText("");
        dp_pos.setText("");
        dp_fname.setText("ชื่อ : ");
        dp_lname.setText("นามสกุล : ");            
        dp_age.setText("อายุ : ");
        dp_dvs.setText("แผนก : ");
        dp_salary.setText("เงินเดือน : ");
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        navigation = new javax.swing.JPanel();
        nav_logo = new javax.swing.JLabel();
        nav_item1 = new javax.swing.JLabel();
        nav_item2 = new javax.swing.JLabel();
        nav_item3 = new javax.swing.JLabel();
        nav_item4 = new javax.swing.JLabel();
        nav_item5 = new javax.swing.JLabel();
        employee_list_page = new javax.swing.JPanel();
        el_head = new javax.swing.JLabel();
        el_th_id = new javax.swing.JLabel();
        el_th_fname = new javax.swing.JLabel();
        el_th_lname = new javax.swing.JLabel();
        el_th_age = new javax.swing.JLabel();
        el_th_dvs = new javax.swing.JLabel();
        el_th_salary = new javax.swing.JLabel();
        el_td_id = new javax.swing.JTextArea();
        el_td_fname = new javax.swing.JTextArea();
        el_td_lname = new javax.swing.JTextArea();
        el_td_age = new javax.swing.JTextArea();
        el_td_dvs = new javax.swing.JTextArea();
        el_td_salary = new javax.swing.JTextArea();
        el_sort_btn = new javax.swing.JButton();
        employee_page = new javax.swing.JPanel();
        ep_head = new javax.swing.JLabel();
        ep_id = new javax.swing.JLabel();
        ep_dvs = new javax.swing.JLabel();
        ep_fname = new javax.swing.JLabel();
        ep_lname = new javax.swing.JLabel();
        ep_age = new javax.swing.JLabel();
        ep_salary = new javax.swing.JLabel();
        ep_current_pos = new javax.swing.JLabel();
        ep_next_pos = new javax.swing.JButton();
        ep_back_pos = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        search_page = new javax.swing.JPanel();
        sp_title = new javax.swing.JLabel();
        sp_input = new javax.swing.JTextField();
        sp_btn = new javax.swing.JButton();
        sp_alert = new javax.swing.JLabel();
        add_employee_page = new javax.swing.JPanel();
        ae_head = new javax.swing.JLabel();
        ae_add_pos_label = new javax.swing.JLabel();
        ae_add_pos_input = new javax.swing.JTextField();
        ae_id_label = new javax.swing.JLabel();
        ae_id_input = new javax.swing.JTextField();
        ae_dvs_label = new javax.swing.JLabel();
        ae_dvs_select = new javax.swing.JComboBox<>();
        ae_fname_label = new javax.swing.JLabel();
        ae_fname_select = new javax.swing.JComboBox<>();
        ae_fname_input = new javax.swing.JTextField();
        ae_lname_label = new javax.swing.JLabel();
        ae_lname_input = new javax.swing.JTextField();
        ae_age_label = new javax.swing.JLabel();
        ae_age_input = new javax.swing.JTextField();
        ae_salary_label = new javax.swing.JLabel();
        ae_salary_input = new javax.swing.JTextField();
        ae_submit_btn = new javax.swing.JButton();
        ae_alert = new javax.swing.JLabel();
        del_employee_page = new javax.swing.JPanel();
        dp_head = new javax.swing.JLabel();
        dp_search_title = new javax.swing.JLabel();
        dp_search_input = new javax.swing.JTextField();
        dp_search_btn = new javax.swing.JButton();
        dp_pos = new javax.swing.JLabel();
        dp_fname = new javax.swing.JLabel();
        dp_lname = new javax.swing.JLabel();
        dp_age = new javax.swing.JLabel();
        dp_dvs = new javax.swing.JLabel();
        dp_salary = new javax.swing.JLabel();
        dp_del_btn = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        as_label = new javax.swing.JLabel();
        as_input = new javax.swing.JTextField();
        as_alert = new javax.swing.JLabel();
        as_button = new javax.swing.JButton();
        as_logo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("ฐานข้อมูลพนักงาน");

        navigation.setBackground(new java.awt.Color(255, 255, 255));

        nav_logo.setFont(new java.awt.Font("Prompt", 0, 24)); // NOI18N
        nav_logo.setForeground(new java.awt.Color(0, 0, 102));
        nav_logo.setText("ฐานข้อมูลพนักงาน");

        nav_item1.setFont(new java.awt.Font("Prompt Light", 0, 20)); // NOI18N
        nav_item1.setForeground(new java.awt.Color(0, 0, 102));
        nav_item1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        nav_item1.setText("ค้นหา");
        nav_item1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        nav_item1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav_item1MouseClicked(evt);
            }
        });

        nav_item2.setFont(new java.awt.Font("Prompt Light", 0, 20)); // NOI18N
        nav_item2.setForeground(new java.awt.Color(0, 0, 102));
        nav_item2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        nav_item2.setText("รายชื่อ");
        nav_item2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        nav_item2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav_item2MouseClicked(evt);
            }
        });

        nav_item3.setFont(new java.awt.Font("Prompt Light", 0, 20)); // NOI18N
        nav_item3.setForeground(new java.awt.Color(0, 0, 102));
        nav_item3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        nav_item3.setText("รายบุคคล");
        nav_item3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        nav_item3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav_item3MouseClicked(evt);
            }
        });

        nav_item4.setFont(new java.awt.Font("Prompt Light", 0, 20)); // NOI18N
        nav_item4.setForeground(new java.awt.Color(0, 0, 102));
        nav_item4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        nav_item4.setText("เพื่มข้อมูล");
        nav_item4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        nav_item4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav_item4MouseClicked(evt);
            }
        });

        nav_item5.setFont(new java.awt.Font("Prompt Light", 0, 20)); // NOI18N
        nav_item5.setForeground(new java.awt.Color(0, 0, 102));
        nav_item5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        nav_item5.setText("ลบข้อมูล");
        nav_item5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        nav_item5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav_item5MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout navigationLayout = new javax.swing.GroupLayout(navigation);
        navigation.setLayout(navigationLayout);
        navigationLayout.setHorizontalGroup(
            navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navigationLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(nav_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(nav_item2)
                .addGap(18, 18, 18)
                .addComponent(nav_item3)
                .addGap(18, 18, 18)
                .addComponent(nav_item1)
                .addGap(18, 18, 18)
                .addComponent(nav_item4)
                .addGap(18, 18, 18)
                .addComponent(nav_item5)
                .addGap(39, 39, 39))
        );
        navigationLayout.setVerticalGroup(
            navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navigationLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(nav_logo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nav_item5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nav_item4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nav_item3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nav_item1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nav_item2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        el_head.setFont(new java.awt.Font("Prompt", 0, 36)); // NOI18N
        el_head.setForeground(new java.awt.Color(0, 0, 102));
        el_head.setText("ข้อมูลพนักงาน");

        el_th_id.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        el_th_id.setForeground(new java.awt.Color(0, 0, 102));
        el_th_id.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        el_th_id.setText("รหัสพนักงาน");
        el_th_id.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        el_th_fname.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        el_th_fname.setForeground(new java.awt.Color(0, 0, 102));
        el_th_fname.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        el_th_fname.setText("ชื่อ");
        el_th_fname.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        el_th_lname.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        el_th_lname.setForeground(new java.awt.Color(0, 0, 102));
        el_th_lname.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        el_th_lname.setText("นามสกุล");
        el_th_lname.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        el_th_age.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        el_th_age.setForeground(new java.awt.Color(0, 0, 102));
        el_th_age.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        el_th_age.setText("อายุ");
        el_th_age.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        el_th_dvs.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        el_th_dvs.setForeground(new java.awt.Color(0, 0, 102));
        el_th_dvs.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        el_th_dvs.setText("แผนก");
        el_th_dvs.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        el_th_salary.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        el_th_salary.setForeground(new java.awt.Color(0, 0, 102));
        el_th_salary.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        el_th_salary.setText("เงินเดือน");
        el_th_salary.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        el_td_id.setBackground(new java.awt.Color(214, 217, 223));
        el_td_id.setColumns(20);
        el_td_id.setFont(new java.awt.Font("Prompt", 0, 14)); // NOI18N
        el_td_id.setForeground(new java.awt.Color(0, 0, 102));
        el_td_id.setRows(5);
        el_td_id.setBorder(null);
        el_td_id.setMargin(new java.awt.Insets(10, 10, 10, 10));

        el_td_fname.setBackground(new java.awt.Color(214, 217, 223));
        el_td_fname.setColumns(20);
        el_td_fname.setFont(new java.awt.Font("Prompt", 0, 14)); // NOI18N
        el_td_fname.setForeground(new java.awt.Color(0, 0, 102));
        el_td_fname.setRows(5);
        el_td_fname.setBorder(null);

        el_td_lname.setBackground(new java.awt.Color(214, 217, 223));
        el_td_lname.setColumns(20);
        el_td_lname.setFont(new java.awt.Font("Prompt", 0, 14)); // NOI18N
        el_td_lname.setForeground(new java.awt.Color(0, 0, 102));
        el_td_lname.setRows(5);
        el_td_lname.setBorder(null);

        el_td_age.setBackground(new java.awt.Color(214, 217, 223));
        el_td_age.setColumns(20);
        el_td_age.setFont(new java.awt.Font("Prompt", 0, 14)); // NOI18N
        el_td_age.setForeground(new java.awt.Color(0, 0, 102));
        el_td_age.setRows(5);
        el_td_age.setBorder(null);

        el_td_dvs.setBackground(new java.awt.Color(214, 217, 223));
        el_td_dvs.setColumns(20);
        el_td_dvs.setFont(new java.awt.Font("Prompt", 0, 14)); // NOI18N
        el_td_dvs.setForeground(new java.awt.Color(0, 0, 102));
        el_td_dvs.setRows(5);
        el_td_dvs.setBorder(null);

        el_td_salary.setBackground(new java.awt.Color(214, 217, 223));
        el_td_salary.setColumns(20);
        el_td_salary.setFont(new java.awt.Font("Prompt", 0, 14)); // NOI18N
        el_td_salary.setForeground(new java.awt.Color(0, 0, 102));
        el_td_salary.setRows(5);
        el_td_salary.setBorder(null);

        el_sort_btn.setBackground(new java.awt.Color(0, 0, 102));
        el_sort_btn.setFont(new java.awt.Font("Prompt", 0, 14)); // NOI18N
        el_sort_btn.setForeground(new java.awt.Color(255, 255, 255));
        el_sort_btn.setText("เรียง");
        el_sort_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                el_sort_btnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout employee_list_pageLayout = new javax.swing.GroupLayout(employee_list_page);
        employee_list_page.setLayout(employee_list_pageLayout);
        employee_list_pageLayout.setHorizontalGroup(
            employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(employee_list_pageLayout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(employee_list_pageLayout.createSequentialGroup()
                        .addComponent(el_head, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 602, Short.MAX_VALUE)
                        .addComponent(el_sort_btn))
                    .addGroup(employee_list_pageLayout.createSequentialGroup()
                        .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(el_th_id, javax.swing.GroupLayout.DEFAULT_SIZE, 143, Short.MAX_VALUE)
                            .addComponent(el_td_id, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(el_th_fname, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(el_td_fname, javax.swing.GroupLayout.DEFAULT_SIZE, 185, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(el_th_lname, javax.swing.GroupLayout.DEFAULT_SIZE, 185, Short.MAX_VALUE)
                            .addComponent(el_td_lname, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(el_th_age, javax.swing.GroupLayout.DEFAULT_SIZE, 65, Short.MAX_VALUE)
                            .addComponent(el_td_age, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(el_th_dvs, javax.swing.GroupLayout.DEFAULT_SIZE, 179, Short.MAX_VALUE)
                            .addComponent(el_td_dvs, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(el_th_salary, javax.swing.GroupLayout.DEFAULT_SIZE, 160, Short.MAX_VALUE)
                            .addComponent(el_td_salary, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE))))
                .addContainerGap(71, Short.MAX_VALUE))
        );
        employee_list_pageLayout.setVerticalGroup(
            employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(employee_list_pageLayout.createSequentialGroup()
                .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(employee_list_pageLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(el_head, javax.swing.GroupLayout.DEFAULT_SIZE, 75, Short.MAX_VALUE))
                    .addGroup(employee_list_pageLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(el_sort_btn)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(el_th_id)
                    .addComponent(el_th_fname)
                    .addComponent(el_th_lname)
                    .addComponent(el_th_age)
                    .addComponent(el_th_dvs)
                    .addComponent(el_th_salary))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(el_td_age)
                        .addComponent(el_td_dvs)
                        .addComponent(el_td_salary, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(el_td_fname)
                    .addComponent(el_td_lname)
                    .addComponent(el_td_id))
                .addGap(35, 35, 35))
        );

        ep_head.setFont(new java.awt.Font("Prompt", 0, 36)); // NOI18N
        ep_head.setForeground(new java.awt.Color(0, 0, 102));
        ep_head.setText("ข้อมูลพนักงาน");

        ep_id.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ep_id.setForeground(new java.awt.Color(0, 0, 102));
        ep_id.setText("เลขประจำตัว : ");

        ep_dvs.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ep_dvs.setForeground(new java.awt.Color(0, 0, 102));
        ep_dvs.setText("แผนก : ");

        ep_fname.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ep_fname.setForeground(new java.awt.Color(0, 0, 102));
        ep_fname.setText("ชื่อ : ");

        ep_lname.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ep_lname.setForeground(new java.awt.Color(0, 0, 102));
        ep_lname.setText("นามสกุล : ");

        ep_age.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ep_age.setForeground(new java.awt.Color(0, 0, 102));
        ep_age.setText("อายุ : ");

        ep_salary.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ep_salary.setForeground(new java.awt.Color(0, 0, 102));
        ep_salary.setText("เงินเดือน : ");

        ep_current_pos.setBackground(new java.awt.Color(255, 255, 255));
        ep_current_pos.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ep_current_pos.setForeground(new java.awt.Color(0, 0, 102));
        ep_current_pos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ep_current_pos.setText("0");

        ep_next_pos.setBackground(new java.awt.Color(0, 0, 102));
        ep_next_pos.setFont(new java.awt.Font("Prompt", 0, 14)); // NOI18N
        ep_next_pos.setForeground(new java.awt.Color(255, 255, 255));
        ep_next_pos.setText(">");
        ep_next_pos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ep_next_posActionPerformed(evt);
            }
        });

        ep_back_pos.setBackground(new java.awt.Color(0, 0, 102));
        ep_back_pos.setFont(new java.awt.Font("Prompt", 0, 14)); // NOI18N
        ep_back_pos.setForeground(new java.awt.Color(255, 255, 255));
        ep_back_pos.setText("<");
        ep_back_pos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ep_back_posActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout employee_pageLayout = new javax.swing.GroupLayout(employee_page);
        employee_page.setLayout(employee_pageLayout);
        employee_pageLayout.setHorizontalGroup(
            employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(employee_pageLayout.createSequentialGroup()
                .addGroup(employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(employee_pageLayout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ep_head, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(employee_pageLayout.createSequentialGroup()
                                .addGroup(employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(ep_age, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(ep_fname, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(ep_id, javax.swing.GroupLayout.DEFAULT_SIZE, 414, Short.MAX_VALUE)))
                                .addGap(18, 18, 18)
                                .addGroup(employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(ep_dvs, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(ep_lname, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(ep_salary, javax.swing.GroupLayout.DEFAULT_SIZE, 414, Short.MAX_VALUE)))))
                    .addGroup(employee_pageLayout.createSequentialGroup()
                        .addGap(399, 399, 399)
                        .addComponent(ep_back_pos)
                        .addGap(18, 18, 18)
                        .addGroup(employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(employee_pageLayout.createSequentialGroup()
                                .addComponent(ep_current_pos, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(ep_next_pos)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        employee_pageLayout.setVerticalGroup(
            employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(employee_pageLayout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(ep_head)
                .addGap(18, 18, 18)
                .addGroup(employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ep_id)
                    .addComponent(ep_dvs))
                .addGap(18, 18, 18)
                .addGroup(employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ep_fname)
                    .addComponent(ep_lname))
                .addGap(18, 18, 18)
                .addGroup(employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ep_age)
                    .addComponent(ep_salary))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 88, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ep_current_pos, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ep_next_pos)
                    .addComponent(ep_back_pos))
                .addGap(93, 93, 93))
        );

        sp_title.setFont(new java.awt.Font("Prompt", 0, 24)); // NOI18N
        sp_title.setForeground(new java.awt.Color(0, 0, 102));
        sp_title.setText("เลขประจำตัว : ");

        sp_input.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        sp_input.setForeground(new java.awt.Color(0, 0, 102));

        sp_btn.setBackground(new java.awt.Color(0, 0, 102));
        sp_btn.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        sp_btn.setForeground(new java.awt.Color(255, 255, 255));
        sp_btn.setText("ค้นหา");
        sp_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sp_btnActionPerformed(evt);
            }
        });

        sp_alert.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        sp_alert.setForeground(new java.awt.Color(102, 0, 0));

        javax.swing.GroupLayout search_pageLayout = new javax.swing.GroupLayout(search_page);
        search_page.setLayout(search_pageLayout);
        search_pageLayout.setHorizontalGroup(
            search_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(search_pageLayout.createSequentialGroup()
                .addGap(74, 74, 74)
                .addGroup(search_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(sp_alert, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(search_pageLayout.createSequentialGroup()
                        .addComponent(sp_title, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(sp_input, javax.swing.GroupLayout.PREFERRED_SIZE, 332, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(sp_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(90, Short.MAX_VALUE))
        );
        search_pageLayout.setVerticalGroup(
            search_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(search_pageLayout.createSequentialGroup()
                .addGap(188, 188, 188)
                .addGroup(search_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(sp_title)
                    .addComponent(sp_input, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sp_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(39, 39, 39)
                .addComponent(sp_alert, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(198, Short.MAX_VALUE))
        );

        ae_head.setFont(new java.awt.Font("Prompt", 0, 36)); // NOI18N
        ae_head.setForeground(new java.awt.Color(0, 0, 102));
        ae_head.setText("เพิ่มข้อมูลพนักงาน");

        ae_add_pos_label.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ae_add_pos_label.setForeground(new java.awt.Color(0, 0, 102));
        ae_add_pos_label.setText("ตำแหน่งที่จะเพิ่ม :");

        ae_add_pos_input.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_add_pos_input.setForeground(new java.awt.Color(0, 0, 102));

        ae_id_label.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ae_id_label.setForeground(new java.awt.Color(0, 0, 102));
        ae_id_label.setText("หมายเลขประจำตัว :");

        ae_id_input.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_id_input.setForeground(new java.awt.Color(0, 0, 102));
        ae_id_input.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ae_id_inputActionPerformed(evt);
            }
        });

        ae_dvs_label.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ae_dvs_label.setForeground(new java.awt.Color(0, 0, 102));
        ae_dvs_label.setText("แผนก :");

        ae_dvs_select.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_dvs_select.setForeground(new java.awt.Color(0, 0, 102));
        ae_dvs_select.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- เลือกแผนก --", "บุคคล", "บัญชี", "จัดซื้อ", "การตลาด", "ธุรการ" }));

        ae_fname_label.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ae_fname_label.setForeground(new java.awt.Color(0, 0, 102));
        ae_fname_label.setText("ชื่อ :");

        ae_fname_select.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_fname_select.setForeground(new java.awt.Color(0, 0, 102));
        ae_fname_select.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "คำนำหน้า", "นาย", "นาง", "นางสาว" }));

        ae_fname_input.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_fname_input.setForeground(new java.awt.Color(0, 0, 102));

        ae_lname_label.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ae_lname_label.setForeground(new java.awt.Color(0, 0, 102));
        ae_lname_label.setText("นามสกุล :");

        ae_lname_input.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_lname_input.setForeground(new java.awt.Color(0, 0, 102));
        ae_lname_input.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ae_lname_inputActionPerformed(evt);
            }
        });

        ae_age_label.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ae_age_label.setForeground(new java.awt.Color(0, 0, 102));
        ae_age_label.setText("อายุ :");

        ae_age_input.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_age_input.setForeground(new java.awt.Color(0, 0, 102));
        ae_age_input.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ae_age_inputActionPerformed(evt);
            }
        });

        ae_salary_label.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ae_salary_label.setForeground(new java.awt.Color(0, 0, 102));
        ae_salary_label.setText("เงินเดือน :");

        ae_salary_input.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_salary_input.setForeground(new java.awt.Color(0, 0, 102));
        ae_salary_input.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ae_salary_inputActionPerformed(evt);
            }
        });

        ae_submit_btn.setBackground(new java.awt.Color(0, 0, 102));
        ae_submit_btn.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ae_submit_btn.setForeground(new java.awt.Color(255, 255, 255));
        ae_submit_btn.setText("บันทึก");
        ae_submit_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ae_submit_btnActionPerformed(evt);
            }
        });

        ae_alert.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_alert.setForeground(new java.awt.Color(102, 0, 0));

        javax.swing.GroupLayout add_employee_pageLayout = new javax.swing.GroupLayout(add_employee_page);
        add_employee_page.setLayout(add_employee_pageLayout);
        add_employee_pageLayout.setHorizontalGroup(
            add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(add_employee_pageLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ae_submit_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ae_alert)
                    .addComponent(ae_head, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(add_employee_pageLayout.createSequentialGroup()
                        .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, add_employee_pageLayout.createSequentialGroup()
                                    .addComponent(ae_id_label, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(ae_id_input, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(add_employee_pageLayout.createSequentialGroup()
                                    .addComponent(ae_add_pos_label, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(ae_add_pos_input, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(add_employee_pageLayout.createSequentialGroup()
                                .addComponent(ae_fname_label)
                                .addGap(18, 18, 18)
                                .addComponent(ae_fname_select, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(ae_fname_input, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(add_employee_pageLayout.createSequentialGroup()
                                .addComponent(ae_age_label, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(ae_age_input, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(add_employee_pageLayout.createSequentialGroup()
                                .addComponent(ae_salary_label, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(ae_salary_input, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(add_employee_pageLayout.createSequentialGroup()
                                .addComponent(ae_lname_label, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(ae_lname_input, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(add_employee_pageLayout.createSequentialGroup()
                                .addComponent(ae_dvs_label, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(ae_dvs_select, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(199, Short.MAX_VALUE))
        );
        add_employee_pageLayout.setVerticalGroup(
            add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(add_employee_pageLayout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(ae_head)
                .addGap(31, 31, 31)
                .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ae_add_pos_label)
                    .addComponent(ae_add_pos_input))
                .addGap(18, 18, 18)
                .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ae_id_label)
                    .addComponent(ae_id_input, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ae_dvs_label)
                    .addComponent(ae_dvs_select, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(ae_fname_label)
                    .addComponent(ae_fname_select, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(ae_fname_input, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(ae_lname_label)
                        .addComponent(ae_lname_input, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ae_age_label)
                    .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(ae_age_input, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(ae_salary_label)
                        .addComponent(ae_salary_input, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(ae_alert)
                .addGap(18, 18, 18)
                .addComponent(ae_submit_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(68, 68, 68))
        );

        dp_head.setFont(new java.awt.Font("Prompt", 0, 36)); // NOI18N
        dp_head.setForeground(new java.awt.Color(0, 0, 102));
        dp_head.setText("ลบข้อมูลพนักงาน");

        dp_search_title.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        dp_search_title.setForeground(new java.awt.Color(0, 0, 102));
        dp_search_title.setText("เลขประจำตัว : ");

        dp_search_input.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        dp_search_input.setForeground(new java.awt.Color(0, 0, 102));

        dp_search_btn.setBackground(new java.awt.Color(0, 0, 102));
        dp_search_btn.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        dp_search_btn.setForeground(new java.awt.Color(255, 255, 255));
        dp_search_btn.setText("ค้นหา");
        dp_search_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dp_search_btnActionPerformed(evt);
            }
        });

        dp_pos.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        dp_pos.setForeground(new java.awt.Color(214, 217, 223));

        dp_fname.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        dp_fname.setForeground(new java.awt.Color(0, 0, 102));
        dp_fname.setText("ชื่อ : ");

        dp_lname.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        dp_lname.setForeground(new java.awt.Color(0, 0, 102));
        dp_lname.setText("นามสกุล : ");

        dp_age.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        dp_age.setForeground(new java.awt.Color(0, 0, 102));
        dp_age.setText("อายุ : ");

        dp_dvs.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        dp_dvs.setForeground(new java.awt.Color(0, 0, 102));
        dp_dvs.setText("แผนก : ");

        dp_salary.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        dp_salary.setForeground(new java.awt.Color(0, 0, 102));
        dp_salary.setText("เงินเดือน : ");

        dp_del_btn.setBackground(new java.awt.Color(153, 0, 0));
        dp_del_btn.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        dp_del_btn.setForeground(new java.awt.Color(255, 255, 255));
        dp_del_btn.setText("ลบ");
        dp_del_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dp_del_btnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout del_employee_pageLayout = new javax.swing.GroupLayout(del_employee_page);
        del_employee_page.setLayout(del_employee_pageLayout);
        del_employee_pageLayout.setHorizontalGroup(
            del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(del_employee_pageLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(del_employee_pageLayout.createSequentialGroup()
                        .addGroup(del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(dp_age, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dp_fname, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dp_salary, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(dp_lname, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dp_dvs, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(dp_head, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(del_employee_pageLayout.createSequentialGroup()
                        .addComponent(dp_search_title, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(dp_search_input, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(dp_search_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(dp_pos, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(dp_del_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(211, Short.MAX_VALUE))
        );
        del_employee_pageLayout.setVerticalGroup(
            del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(del_employee_pageLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(dp_head)
                .addGap(18, 18, 18)
                .addGroup(del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dp_search_title)
                    .addComponent(dp_search_input, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dp_search_btn)
                    .addComponent(dp_pos, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dp_fname)
                    .addComponent(dp_lname))
                .addGap(18, 18, 18)
                .addGroup(del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dp_age)
                    .addComponent(dp_dvs))
                .addGap(18, 18, 18)
                .addComponent(dp_salary)
                .addGap(68, 68, 68)
                .addComponent(dp_del_btn)
                .addContainerGap(86, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(navigation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(add_employee_page, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(employee_list_page, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(employee_page, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(del_employee_page, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(search_page, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(navigation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(add_employee_page, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                    .addGap(0, 45, Short.MAX_VALUE)
                    .addComponent(employee_list_page, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                    .addGap(0, 55, Short.MAX_VALUE)
                    .addComponent(employee_page, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                    .addGap(0, 56, Short.MAX_VALUE)
                    .addComponent(del_employee_page, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                    .addGap(0, 56, Short.MAX_VALUE)
                    .addComponent(search_page, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        as_label.setFont(new java.awt.Font("Prompt", 0, 28)); // NOI18N
        as_label.setForeground(new java.awt.Color(0, 0, 102));
        as_label.setText("จำนวนพนักงาน :");

        as_input.setFont(new java.awt.Font("Prompt", 0, 24)); // NOI18N
        as_input.setForeground(new java.awt.Color(0, 0, 102));

        as_alert.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        as_alert.setForeground(new java.awt.Color(204, 0, 0));

        as_button.setBackground(new java.awt.Color(0, 0, 102));
        as_button.setFont(new java.awt.Font("Prompt", 0, 24)); // NOI18N
        as_button.setForeground(new java.awt.Color(255, 255, 255));
        as_button.setText("ยืนยัน");
        as_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                as_buttonActionPerformed(evt);
            }
        });

        as_logo.setFont(new java.awt.Font("Prompt", 0, 36)); // NOI18N
        as_logo.setForeground(new java.awt.Color(0, 0, 102));
        as_logo.setText("ฐานข้อมูลพนักงาน");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(as_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 479, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(as_button, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(as_label)
                            .addGap(39, 39, 39)
                            .addComponent(as_input, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(as_alert, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(409, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(as_logo, javax.swing.GroupLayout.DEFAULT_SIZE, 75, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(as_label)
                    .addComponent(as_input, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(as_alert, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(as_button)
                .addContainerGap(262, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                COS2103_HW_1 frame = new COS2103_HW_1();

                frame.setVisible(true);
                frame.jPanel1.setVisible(false);
                frame.dp_pos.setVisible(false);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel add_employee_page;
    private javax.swing.JTextField ae_add_pos_input;
    private javax.swing.JLabel ae_add_pos_label;
    private javax.swing.JTextField ae_age_input;
    private javax.swing.JLabel ae_age_label;
    private javax.swing.JLabel ae_alert;
    private javax.swing.JLabel ae_dvs_label;
    private javax.swing.JComboBox<String> ae_dvs_select;
    private javax.swing.JTextField ae_fname_input;
    private javax.swing.JLabel ae_fname_label;
    private javax.swing.JComboBox<String> ae_fname_select;
    private javax.swing.JLabel ae_head;
    private javax.swing.JTextField ae_id_input;
    private javax.swing.JLabel ae_id_label;
    private javax.swing.JTextField ae_lname_input;
    private javax.swing.JLabel ae_lname_label;
    private javax.swing.JTextField ae_salary_input;
    private javax.swing.JLabel ae_salary_label;
    private javax.swing.JButton ae_submit_btn;
    private javax.swing.JLabel as_alert;
    private javax.swing.JButton as_button;
    private javax.swing.JTextField as_input;
    private javax.swing.JLabel as_label;
    private javax.swing.JLabel as_logo;
    private javax.swing.JPanel del_employee_page;
    private javax.swing.JLabel dp_age;
    private javax.swing.JButton dp_del_btn;
    private javax.swing.JLabel dp_dvs;
    private javax.swing.JLabel dp_fname;
    private javax.swing.JLabel dp_head;
    private javax.swing.JLabel dp_lname;
    private javax.swing.JLabel dp_pos;
    private javax.swing.JLabel dp_salary;
    private javax.swing.JButton dp_search_btn;
    private javax.swing.JTextField dp_search_input;
    private javax.swing.JLabel dp_search_title;
    private javax.swing.JLabel el_head;
    private javax.swing.JButton el_sort_btn;
    private javax.swing.JTextArea el_td_age;
    private javax.swing.JTextArea el_td_dvs;
    private javax.swing.JTextArea el_td_fname;
    private javax.swing.JTextArea el_td_id;
    private javax.swing.JTextArea el_td_lname;
    private javax.swing.JTextArea el_td_salary;
    private javax.swing.JLabel el_th_age;
    private javax.swing.JLabel el_th_dvs;
    private javax.swing.JLabel el_th_fname;
    private javax.swing.JLabel el_th_id;
    private javax.swing.JLabel el_th_lname;
    private javax.swing.JLabel el_th_salary;
    private javax.swing.JPanel employee_list_page;
    private javax.swing.JPanel employee_page;
    private javax.swing.JLabel ep_age;
    private javax.swing.JButton ep_back_pos;
    private javax.swing.JLabel ep_current_pos;
    private javax.swing.JLabel ep_dvs;
    private javax.swing.JLabel ep_fname;
    private javax.swing.JLabel ep_head;
    private javax.swing.JLabel ep_id;
    private javax.swing.JLabel ep_lname;
    private javax.swing.JButton ep_next_pos;
    private javax.swing.JLabel ep_salary;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel nav_item1;
    private javax.swing.JLabel nav_item2;
    private javax.swing.JLabel nav_item3;
    private javax.swing.JLabel nav_item4;
    private javax.swing.JLabel nav_item5;
    private javax.swing.JLabel nav_logo;
    private javax.swing.JPanel navigation;
    private javax.swing.JPanel search_page;
    private javax.swing.JLabel sp_alert;
    private javax.swing.JButton sp_btn;
    private javax.swing.JTextField sp_input;
    private javax.swing.JLabel sp_title;
    // End of variables declaration//GEN-END:variables
}
