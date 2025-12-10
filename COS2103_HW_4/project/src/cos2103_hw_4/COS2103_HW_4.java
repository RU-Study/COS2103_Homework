package cos2103_hw_4;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

// import javax.swing.JOptionPane;

public class COS2103_HW_4 extends javax.swing.JFrame {
    Node start = null, last = null; 

    public COS2103_HW_4() {
        initComponents();
        el_table.getTableHeader().setFont(new java.awt.Font("Prompt", 0, 14));
        el_table.getTableHeader().setForeground(new java.awt.Color(0, 0, 102));

        Employee[] A = new Employee[3];
        A[0] = new Employee("A1", "นาง", "บุญมาก", "สุขขี", 45, "บุคคล", 42500);
        A[1] = new Employee("A2", "นางสาว", "งามตา", "สดใส", 25, "บัญชี", 25000);
        A[2] = new Employee("A3", "นาย", "บุญมี", "เสริมสุข", 30, "บุคคล", 32500);
        
        for (int i = 0; i < A.length; i++) {
            Node n = new Node();

            n.data = A[i];
            insetsFirst(n);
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
                showEmployeeList();
                employee_list_page.setVisible(true); 
                break;

            case 1:
                showEmployee();
                employee_page.setVisible(true); 
                break;

            case 2: search_page.setVisible(true); break;

            case 3:
                checkLinkList();
                add_employee_page.setVisible(true);
                break;

            case 4:
                clearDelPage(); 
                del_employee_page.setVisible(true); 
                break;
        }
    }

    private void nav_item2MouseClicked(java.awt.event.MouseEvent evt) {
        switchPage(0); // Todo: รายชื่อทั้งหมด
    }

    private void nav_item3MouseClicked(java.awt.event.MouseEvent evt) {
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

    // Todo: แสดงรายชื่อทั้งหมด
    public void showEmployeeList() {
        DefaultTableModel model = (DefaultTableModel) el_table.getModel();
        model.setRowCount(0);
        Node PTR = start;

        while (PTR != null) {
            model.addRow(new Object[] {
                PTR.data.id,
                PTR.data.namePrefix + " " + PTR.data.fName,
                PTR.data.lName,
                PTR.data.age,
                PTR.data.division,
                PTR.data.salary,
            });

            PTR = PTR.forw;
        }
    }

    // Todo: แสดงรายชื่อรายบุคคล
    Node current_pos = null;
    public void showEmployee() {
        if (start != null && last != null) {
            Employee e = current_pos.data;

            ep_id.setText("หมายเลขประจำตัว : " + e.id);
            ep_dvs.setText("แผนก : " + e.division);
            ep_fname.setText("ชื่อ : " + e.namePrefix + e.fName);
            ep_lname.setText("นามสกุล : " + e.lName);
            ep_age.setText("อายุ : " + e.age);
            ep_salary.setText("เงินเดือน : " + e.salary);

        } else {
            ep_next_pos.setVisible(false);
            ep_back_pos.setVisible(false);
            ep_id.setText("หมายเลขประจำตัว : ");
            ep_dvs.setText("แผนก : ");
            ep_fname.setText("ชื่อ : ");
            ep_lname.setText("นามสกุล : ");
            ep_age.setText("อายุ : ");
            ep_salary.setText("เงินเดือน : ");
        }
    }

    private void ep_next_posActionPerformed(java.awt.event.ActionEvent evt) {
        if (current_pos.forw != null) {
            current_pos = current_pos.forw;
            showEmployee();
        }
    }

    private void ep_back_posActionPerformed(java.awt.event.ActionEvent evt) {
        if (current_pos.back != null) {
            current_pos = current_pos.back;
            showEmployee();
        }
    }

    private void ep_last_posActionPerformed(java.awt.event.ActionEvent evt) {
        if (last != null) {
            current_pos = last;
            showEmployee(); 
        }
    }

    private void ep_start_posActionPerformed(java.awt.event.ActionEvent evt) {
        if (start != null) {
            current_pos = start;
            showEmployee(); 
        }
    }

    // Todo: เรียงรายชื่อ

    private void el_sort_btnActionPerformed(java.awt.event.ActionEvent evt) {
        Node PTR1 = last;

        while (PTR1.back != null) {
            Node PTR2 = last;

            while (PTR2.back != null) {
                if (PTR2.data.id.compareTo(PTR2.back.data.id) < 0) {
                    Employee temp = PTR2.data;

                    PTR2.data = PTR2.back.data;
                    PTR2.back.data = temp;
                }

                PTR2 = PTR2.back;
            }

            PTR1 = PTR1.back;
        }

        showEmployeeList();
    }

    // Todo: ค้นหารายชื่อ
    public Node search(String id) {
        Node PTR = start;

        while (PTR != null) {
            if (id.equals(PTR.data.id)) { return PTR; }
            PTR = PTR.forw;
        }

        throw new IllegalStateException("Employee not fond");
    }

    private void sp_btnActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            current_pos = search(sp_input.getText());
            switchPage(1);
        } catch (IllegalStateException err) {
            sp_alert.setText("ไม่พบข้อมูลของพนักงาน");
        }
    }

    // Todo: เพิ่มรายชื่อ
    public void insetsFirst(Node node) {
        if (start == null && last == null) {
            start = node;
            last = node;
        } else {
            node.forw = start;
            start.back = node;
            start = node;
        }
        current_pos = node;
    }

    public void insertLoc(Node locA, Node locB, Node node) {
        if (locB != null) {
            locA.forw = node;
            node.forw = locB;
            locB.back = node;
            node.back = locA;
        } else {
            locA.forw = node;
            node.forw = null;
            node.back = locA;
            last = node;
        }
        
        current_pos = start;
    }

    public void checkLinkList() {
        if (start == null && last == null) {
            ae_add_pos_label.setVisible(false);
            ae_add_pos_input.setVisible(false);
            ae_add_pos_input.setText("");
            ae_add_pos_note.setVisible(false);
        } else {
            ae_add_pos_label.setVisible(true);
            ae_add_pos_input.setVisible(true);
            ae_add_pos_note.setVisible(true);
        }
    }

    public void clearInsertPage() {
        ae_add_pos_input.setText("");
        ae_id_input.setText("");
        ae_dvs_select.setSelectedIndex(0);
        ae_fname_select.setSelectedIndex(0);;
        ae_fname_input.setText("");
        ae_lname_input.setText("");
        ae_age_input.setText("");
        ae_salary_input.setText("");
        
        checkLinkList();
        JOptionPane.showMessageDialog(null, "Save success");

    }

    private void ae_submit_btnActionPerformed(java.awt.event.ActionEvent evt) {                                              
        String searchId = ae_add_pos_input.getText();
        String id = ae_id_input.getText();
        String division = ae_dvs_select.getSelectedItem().toString();
        String namePrefix = ae_fname_select.getSelectedItem().toString();
        String fname = ae_fname_input.getText();
        String lname = ae_lname_input.getText();
        String age_input = ae_age_input.getText();
        String salary_input = ae_salary_input.getText();
        int age;
        float salary;

        ae_alert.setText("");

        if (id.equals("")) {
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
                age = Integer.parseInt(age_input);
                salary = Float.parseFloat(salary_input);

                Node node = new Node();
                node.data = new Employee(id, namePrefix, fname, lname, age, division, salary);

                if (searchId.equals("")) {
                    insetsFirst(node);
                    clearInsertPage();
                } else {
                    try {
                        Node loc = search(searchId);
                        insertLoc(loc, loc.forw, node);
                        
                        clearInsertPage();
                    } catch (IllegalStateException e) {
                        ae_alert.setText("ไม่พบข้อมูลของพนักงานที่จะนำไปแทรกต่อ");
                    }
                }
            } catch (NumberFormatException e) {
                ae_alert.setText("กรุณาป้อนเงินเดือนและอายุเป็นตัวเลข");
            }

        }
    }

    // Todo: ลบรายชื่อ
    boolean checkDel = false;
    
    public void clearDelPage() {
        dp_search_input.setText("");
        dp_alert.setText("");
        dp_fname.setText("ชื่อ : ");
        dp_lname.setText("นามสกุล : ");            
        dp_age.setText("อายุ : ");
        dp_dvs.setText("แผนก : ");
        dp_salary.setText("เงินเดือน : ");
        checkDel = false;
    }

    public void deleteEmployees(Node loc) {

        if (loc == last) { last = last.back; }
        if (loc == start) { start = start.forw; }

        if (loc.back != null) {
            loc.back.forw = loc.forw;
        }

        if (loc.forw != null) {
            loc.forw.back = loc.back;
        }

        JOptionPane.showMessageDialog(null, "Delete success");
    }

    private void dp_search_btnActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            current_pos = search(dp_search_input.getText());
            Employee e = current_pos.data;

            dp_fname.setText("ชื่อ : " + e.namePrefix + " " + e.fName);
            dp_lname.setText("นามสกุล : " + e.lName);            
            dp_age.setText("อายุ : " + e.age);
            dp_dvs.setText("แผนก : " + e.division);
            dp_salary.setText("เงินเดือน : " + e.salary);
            checkDel = true;

        } catch (IllegalStateException e) {
            dp_alert.setText("ไม่พบข้อมูลของพนักงาน");
        }
    }

    private void dp_del_btnActionPerformed(java.awt.event.ActionEvent evt) {
        if (checkDel) {
            deleteEmployees(current_pos);
            current_pos = start;
            clearDelPage();
        }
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
        el_sort_btn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        el_table = new javax.swing.JTable();
        employee_page = new javax.swing.JPanel();
        ep_head = new javax.swing.JLabel();
        ep_id = new javax.swing.JLabel();
        ep_dvs = new javax.swing.JLabel();
        ep_fname = new javax.swing.JLabel();
        ep_lname = new javax.swing.JLabel();
        ep_age = new javax.swing.JLabel();
        ep_salary = new javax.swing.JLabel();
        ep_next_pos = new javax.swing.JButton();
        ep_back_pos = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        ep_last_pos = new javax.swing.JButton();
        ep_start_pos = new javax.swing.JButton();
        search_page = new javax.swing.JPanel();
        sp_title = new javax.swing.JLabel();
        sp_input = new javax.swing.JTextField();
        sp_btn = new javax.swing.JButton();
        sp_alert = new javax.swing.JLabel();
        add_employee_page = new javax.swing.JPanel();
        ae_head = new javax.swing.JLabel();
        ae_add_pos_label = new javax.swing.JLabel();
        ae_add_pos_input = new javax.swing.JTextField();
        ae_add_pos_note = new javax.swing.JLabel();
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
        ae_alert = new javax.swing.JLabel();
        ae_submit_btn = new javax.swing.JButton();
        del_employee_page = new javax.swing.JPanel();
        dp_head = new javax.swing.JLabel();
        dp_search_title = new javax.swing.JLabel();
        dp_search_input = new javax.swing.JTextField();
        dp_search_btn = new javax.swing.JButton();
        dp_alert = new javax.swing.JLabel();
        dp_fname = new javax.swing.JLabel();
        dp_lname = new javax.swing.JLabel();
        dp_age = new javax.swing.JLabel();
        dp_dvs = new javax.swing.JLabel();
        dp_salary = new javax.swing.JLabel();
        dp_del_btn = new javax.swing.JButton();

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

        el_sort_btn.setBackground(new java.awt.Color(0, 0, 102));
        el_sort_btn.setFont(new java.awt.Font("Prompt", 0, 14)); // NOI18N
        el_sort_btn.setForeground(new java.awt.Color(255, 255, 255));
        el_sort_btn.setText("เรียง");
        el_sort_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                el_sort_btnActionPerformed(evt);
            }
        });

        el_table.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        el_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "หมายเลข", "ชื่อ", "นามสกุล", "อายุ", "แผนก", "เงินเดือน"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        el_table.setRowHeight(40);
        el_table.setSelectionMode(javax.swing.ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        jScrollPane1.setViewportView(el_table);

        javax.swing.GroupLayout employee_list_pageLayout = new javax.swing.GroupLayout(employee_list_page);
        employee_list_page.setLayout(employee_list_pageLayout);
        employee_list_pageLayout.setHorizontalGroup(
            employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, employee_list_pageLayout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1013, Short.MAX_VALUE)
                    .addGroup(employee_list_pageLayout.createSequentialGroup()
                        .addComponent(el_head, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(el_sort_btn)))
                .addGap(35, 35, 35))
        );
        employee_list_pageLayout.setVerticalGroup(
            employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(employee_list_pageLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(employee_list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(el_head)
                    .addComponent(el_sort_btn))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 458, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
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

        ep_last_pos.setBackground(new java.awt.Color(0, 0, 102));
        ep_last_pos.setFont(new java.awt.Font("Prompt", 0, 14)); // NOI18N
        ep_last_pos.setForeground(new java.awt.Color(255, 255, 255));
        ep_last_pos.setText(">|");
        ep_last_pos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ep_last_posActionPerformed(evt);
            }
        });

        ep_start_pos.setBackground(new java.awt.Color(0, 0, 102));
        ep_start_pos.setFont(new java.awt.Font("Prompt", 0, 14)); // NOI18N
        ep_start_pos.setForeground(new java.awt.Color(255, 255, 255));
        ep_start_pos.setText("|<");
        ep_start_pos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ep_start_posActionPerformed(evt);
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
                        .addGroup(employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(employee_pageLayout.createSequentialGroup()
                                .addGap(450, 450, 450)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(33, 33, 33))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, employee_pageLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(ep_start_pos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(ep_back_pos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(ep_next_pos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)))
                        .addComponent(ep_last_pos, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(200, Short.MAX_VALUE))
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 111, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ep_last_pos)
                    .addComponent(ep_back_pos)
                    .addComponent(ep_next_pos)
                    .addComponent(ep_start_pos))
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
                .addGap(200, 200, 200)
                .addGroup(search_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(sp_alert, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(search_pageLayout.createSequentialGroup()
                        .addComponent(sp_title, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(sp_input, javax.swing.GroupLayout.PREFERRED_SIZE, 332, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(sp_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(259, Short.MAX_VALUE))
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
                .addContainerGap(176, Short.MAX_VALUE))
        );

        ae_head.setFont(new java.awt.Font("Prompt", 0, 36)); // NOI18N
        ae_head.setForeground(new java.awt.Color(0, 0, 102));
        ae_head.setText("เพิ่มข้อมูลพนักงาน");

        ae_add_pos_label.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        ae_add_pos_label.setForeground(new java.awt.Color(0, 0, 102));
        ae_add_pos_label.setText("รหัสของคนที่จะนำไปต่อ :");

        ae_add_pos_input.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_add_pos_input.setForeground(new java.awt.Color(0, 0, 102));

        ae_add_pos_note.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_add_pos_note.setForeground(new java.awt.Color(102, 0, 0));
        ae_add_pos_note.setText("<-- **กรณีต้องการแทรกไว้ด้านหน้าสุด ไม่ต้องกรอกช่องนี้");

        ae_id_label.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ae_id_label.setForeground(new java.awt.Color(0, 0, 102));
        ae_id_label.setText("หมายเลขประจำตัว :");

        ae_id_input.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_id_input.setForeground(new java.awt.Color(0, 0, 102));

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

        ae_age_label.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ae_age_label.setForeground(new java.awt.Color(0, 0, 102));
        ae_age_label.setText("อายุ :");

        ae_age_input.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_age_input.setForeground(new java.awt.Color(0, 0, 102));

        ae_salary_label.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ae_salary_label.setForeground(new java.awt.Color(0, 0, 102));
        ae_salary_label.setText("เงินเดือน :");

        ae_salary_input.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_salary_input.setForeground(new java.awt.Color(0, 0, 102));

        ae_alert.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ae_alert.setForeground(new java.awt.Color(102, 0, 0));

        ae_submit_btn.setBackground(new java.awt.Color(0, 0, 102));
        ae_submit_btn.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        ae_submit_btn.setForeground(new java.awt.Color(255, 255, 255));
        ae_submit_btn.setText("บันทึก");
        ae_submit_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ae_submit_btnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout add_employee_pageLayout = new javax.swing.GroupLayout(add_employee_page);
        add_employee_page.setLayout(add_employee_pageLayout);
        add_employee_pageLayout.setHorizontalGroup(
            add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(add_employee_pageLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ae_head, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(add_employee_pageLayout.createSequentialGroup()
                        .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(ae_id_label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ae_add_pos_label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(add_employee_pageLayout.createSequentialGroup()
                                .addComponent(ae_fname_label)
                                .addGap(27, 27, 27)
                                .addComponent(ae_fname_select, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(ae_salary_label, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, add_employee_pageLayout.createSequentialGroup()
                                    .addComponent(ae_id_input, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(ae_dvs_label, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(ae_dvs_select, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(add_employee_pageLayout.createSequentialGroup()
                                    .addComponent(ae_add_pos_input, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(ae_add_pos_note, javax.swing.GroupLayout.PREFERRED_SIZE, 416, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(add_employee_pageLayout.createSequentialGroup()
                                .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(add_employee_pageLayout.createSequentialGroup()
                                        .addComponent(ae_salary_input, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(ae_age_label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, add_employee_pageLayout.createSequentialGroup()
                                        .addComponent(ae_fname_input, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(ae_lname_label, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 18, 18)
                                .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(ae_lname_input)
                                    .addComponent(ae_age_input, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addComponent(ae_submit_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, add_employee_pageLayout.createSequentialGroup()
                        .addComponent(ae_alert, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(266, 266, 266)))
                .addContainerGap(157, Short.MAX_VALUE))
        );
        add_employee_pageLayout.setVerticalGroup(
            add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(add_employee_pageLayout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(ae_head)
                .addGap(23, 23, 23)
                .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ae_add_pos_label)
                    .addComponent(ae_add_pos_input, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ae_add_pos_note, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ae_id_label)
                    .addComponent(ae_id_input, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ae_dvs_label)
                    .addComponent(ae_dvs_select, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ae_fname_select, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ae_fname_input, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ae_lname_label)
                    .addComponent(ae_lname_input, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ae_fname_label))
                .addGap(21, 21, 21)
                .addGroup(add_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ae_salary_label)
                    .addComponent(ae_salary_input, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ae_age_label)
                    .addComponent(ae_age_input, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(ae_alert, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(ae_submit_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(121, Short.MAX_VALUE))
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

        dp_alert.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        dp_alert.setForeground(new java.awt.Color(255, 0, 0));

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
                .addGap(30, 30, 30)
                .addGroup(del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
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
                        .addComponent(dp_alert, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(dp_del_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(101, Short.MAX_VALUE))
        );
        del_employee_pageLayout.setVerticalGroup(
            del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(del_employee_pageLayout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(dp_head)
                .addGap(18, 18, 18)
                .addGroup(del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(dp_alert, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(dp_search_title)
                        .addComponent(dp_search_input, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(dp_search_btn)))
                .addGap(36, 36, 36)
                .addGroup(del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dp_fname)
                    .addComponent(dp_lname))
                .addGap(18, 18, 18)
                .addGroup(del_employee_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dp_age)
                    .addComponent(dp_dvs))
                .addGap(18, 18, 18)
                .addComponent(dp_salary)
                .addGap(48, 48, 48)
                .addComponent(dp_del_btn)
                .addContainerGap(110, Short.MAX_VALUE))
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
                .addComponent(add_employee_page, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                    .addContainerGap(51, Short.MAX_VALUE)
                    .addComponent(employee_list_page, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(39, 39, 39)))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                    .addContainerGap(61, Short.MAX_VALUE)
                    .addComponent(employee_page, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(48, 48, 48)))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                    .addContainerGap(51, Short.MAX_VALUE)
                    .addComponent(del_employee_page, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(66, 66, 66)))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                    .addContainerGap(65, Short.MAX_VALUE)
                    .addComponent(search_page, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(39, 39, 39)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            java.util.logging.Logger.getLogger(COS2103_HW_4.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_4.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_4.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_4.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                COS2103_HW_4 frame = new COS2103_HW_4();

                frame.setVisible(true);
                frame.switchPage(3);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel add_employee_page;
    private javax.swing.JTextField ae_add_pos_input;
    private javax.swing.JLabel ae_add_pos_label;
    private javax.swing.JLabel ae_add_pos_note;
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
    private javax.swing.JPanel del_employee_page;
    private javax.swing.JLabel dp_age;
    private javax.swing.JLabel dp_alert;
    private javax.swing.JButton dp_del_btn;
    private javax.swing.JLabel dp_dvs;
    private javax.swing.JLabel dp_fname;
    private javax.swing.JLabel dp_head;
    private javax.swing.JLabel dp_lname;
    private javax.swing.JLabel dp_salary;
    private javax.swing.JButton dp_search_btn;
    private javax.swing.JTextField dp_search_input;
    private javax.swing.JLabel dp_search_title;
    private javax.swing.JLabel el_head;
    private javax.swing.JButton el_sort_btn;
    private javax.swing.JTable el_table;
    private javax.swing.JPanel employee_list_page;
    private javax.swing.JPanel employee_page;
    private javax.swing.JLabel ep_age;
    private javax.swing.JButton ep_back_pos;
    private javax.swing.JLabel ep_dvs;
    private javax.swing.JLabel ep_fname;
    private javax.swing.JLabel ep_head;
    private javax.swing.JLabel ep_id;
    private javax.swing.JButton ep_last_pos;
    private javax.swing.JLabel ep_lname;
    private javax.swing.JButton ep_next_pos;
    private javax.swing.JLabel ep_salary;
    private javax.swing.JButton ep_start_pos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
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
