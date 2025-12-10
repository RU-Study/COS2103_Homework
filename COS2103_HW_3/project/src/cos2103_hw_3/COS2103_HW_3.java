package cos2103_hw_3;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class COS2103_HW_3 extends javax.swing.JFrame {
    Truck[] queue = new Truck[10];
    int front = -1, rear = -1, n = 9, in_queue = 0;
    JLabel JOPLabel = new JLabel("");

    public COS2103_HW_3() {
        initComponents();

        javax.swing.border.Border blackBorder = BorderFactory.createLineBorder(java.awt.Color.BLACK);
        javax.swing.border.Border paddingBorder = BorderFactory.createEmptyBorder(10, 15, 10, 15);
        javax.swing.border.Border compoundBorder = BorderFactory.createCompoundBorder(blackBorder, paddingBorder);

        ip_form_id.setBorder(compoundBorder);

        lp_table.getTableHeader().setFont(new java.awt.Font("Prompt", 0, 16));
        lp_table.getTableHeader().setForeground(new java.awt.Color(0, 0, 0));
       
        JOPLabel.setFont(new java.awt.Font("Prompt", 0, 14));
        JOPLabel.setForeground(new java.awt.Color(0, 0, 0));

    }

    // Todo: Navigation start
    public void switchPage(int page) {
        insert_page.setVisible(false);
        delete_page.setVisible(false);
        list_page.setVisible(false);

        nav_menu_1.setBackground(new java.awt.Color(50, 50, 50));
        nav_menu_2.setBackground(new java.awt.Color(50, 50, 50));
        nav_menu_3.setBackground(new java.awt.Color(50, 50, 50));

        switch (page) {
            case 1: insert_page.setVisible(true); break;
            case 2: 
                dp_in_queue.setText("จำนวนรถที่รอคิวอยู่ : " + in_queue);
                delete_page.setVisible(true);
                break;
            case 3: 
                showDataInQueue();
                list_page.setVisible(true); 
                break;
        }
    }

    // ? menu 1 :> click & hover
    private void nav_menu_1MouseEntered(java.awt.event.MouseEvent evt) {
       nav_menu_1.setBackground(new java.awt.Color(60, 60, 60));
    }

    private void nav_menu_1MouseExited(java.awt.event.MouseEvent evt) {
        nav_menu_1.setBackground(new java.awt.Color(50, 50, 50));
    }

    private void nav_menu_1MouseClicked(java.awt.event.MouseEvent evt) {
        switchPage(1);
    }

    // ? menu 2 :> click & hover
    private void nav_menu_2MouseEntered(java.awt.event.MouseEvent evt) {
       nav_menu_2.setBackground(new java.awt.Color(60, 60, 60));
    }

    private void nav_menu_2MouseExited(java.awt.event.MouseEvent evt) {
        nav_menu_2.setBackground(new java.awt.Color(50, 50, 50));
    }

    private void nav_menu_2MouseClicked(java.awt.event.MouseEvent evt) {
        switchPage(2);
    }

    // ? menu 3 :> click & hover
    private void nav_menu_3MouseEntered(java.awt.event.MouseEvent evt) {
       nav_menu_3.setBackground(new java.awt.Color(60, 60, 60));
    }

    private void nav_menu_3MouseExited(java.awt.event.MouseEvent evt) {
        nav_menu_3.setBackground(new java.awt.Color(50, 50, 50));
    }

    private void nav_menu_3MouseClicked(java.awt.event.MouseEvent evt) {
        switchPage(3);
    }

    // Todo: Navigation end

    // Todo: เพิ่มรถเข้าคิว [Insert] || START
    public boolean queueInsert(String id, int type) {
        Truck item = new Truck(id, type);

        if ((front == 0 && rear == n) || (front == rear + 1)) {
            return false;
        } else if (front == -1) {
            front = 0;
            rear = 0;
        } else if (rear == n) {
            rear = 0;
        } else {
            rear++;
        }

        queue[rear] = item;
        in_queue++;
        return true;
    }

    private void ip_form_submitActionPerformed(java.awt.event.ActionEvent evt) {
        String id = ip_form_id.getText();
        int type = ip_truck_type.getSelectedIndex();
        ip_form_alert.setText("");

        if (id.equals("")) {
            ip_form_alert.setText("กรุณากรอกเลขทะเบียน");
        } else if (type == 0) {
            ip_form_alert.setText("กรุณาเลือกประเภทของรถ");
        } else if (queueInsert(id, type - 1)) {
            JOPLabel.setText("บันข้อมูลลงในคิวแล้ว");
            JOptionPane.showMessageDialog(null, JOPLabel);
            ip_form_alert.setText("");
            ip_form_id.setText("");
            ip_truck_type.setSelectedIndex(0);
        } else {
            JOPLabel.setText("คิวเต็มแล้ว");
            JOptionPane.showMessageDialog(null, JOPLabel);
            ip_form_alert.setText("คิวเต็มแล้ว");
        }
    }

    // !! เพิ่มรถเข้าคิว [Insert] || END

    // Todo: ชั่งน้ำหนัก [Delete] || START
    public Truck queueDelete() {
        if (front == -1) {
            throw new IllegalStateException("Queue underflow");
        }

        Truck item = queue[front];
        in_queue--;

        if (front == rear) {
            front = -1;
            rear = -1;
        } else if (front == n) {
            front = 0;
        } else {
            front++;
        }
        
        return item;
    }
    
    private void dp_call_btnActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (front != -1) {
                JOPLabel.setText("กรุณาป้อนน้ำหนัก [ตัน] ของรถหมายเลขทะเบียน " + queue[front].id);
                String input = JOptionPane.showInputDialog(JOPLabel);
    
                if (input != null) {
                    double weight = Double.parseDouble(input);
                    Truck item = queueDelete();
                    double[] criterion = {15.0, 25.0, 50.5};
                    Object status = (weight <= criterion[item.type]) ? "อยู่ใน" : "เกิน";
                    
                    dp_in_queue.setText("จำนวนรถที่รอคิวอยู่ : " + in_queue);
                    dp_id.setText("เลขทะเบียน : " + item.id);
                    dp_type.setText("ประเภทรถ : " + item.getType());
                    dp_weight.setText("น้ำหนัก [ตัน] : " + weight);
                    dp_status.setText("สถานะ : นำหนัก" + status + "เกณฑ์");
                }
            } else {
                throw new IllegalStateException("Queue underflow");
            }
            
        } catch (NumberFormatException e) {
            JOPLabel.setText("กรุณาป้อนน้ำหนักเป็นตัวเลข");
            JOptionPane.showMessageDialog(null, JOPLabel);
        } catch (IllegalStateException e) {
            JOPLabel.setText("ไม่มีรถรออยู่ในคิว");
            JOptionPane.showMessageDialog(null, JOPLabel);
        }
    }

    // !! ชั่งน้ำหนัก [Delete] || END

    // Todo: รายการรถในคิว || START

    public void showDataInQueue() {
        DefaultTableModel model = (DefaultTableModel) lp_table.getModel();
        model.setRowCount(0);
        
        if (front > -1) {

            if (front <= rear) {
                for (int i = front; i <= rear; i++) {
                    model.addRow(new Object[] {queue[i].id, queue[i].getType()});
                }
            } else {
                for (int i = front; i <= n; i++) {
                    model.addRow(new Object[] {queue[i].id, queue[i].getType()});
                }
                for (int i = 0; i <= rear; i++) {
                    model.addRow(new Object[] {queue[i].id, queue[i].getType()});
                }
            }
        }
    }

    // !! รายการรถในคิว || END

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        frame = new javax.swing.JPanel();
        navigation = new javax.swing.JPanel();
        program_name = new javax.swing.JLabel();
        nav_menu_1 = new javax.swing.JPanel();
        nav_menu_1_label = new javax.swing.JLabel();
        nav_menu_2 = new javax.swing.JPanel();
        nav_menu_2_label = new javax.swing.JLabel();
        nav_menu_3 = new javax.swing.JPanel();
        nav_menu_3_label = new javax.swing.JLabel();
        page_container = new javax.swing.JPanel();
        insert_page = new javax.swing.JPanel();
        ip_page_head = new javax.swing.JLabel();
        ip_form_label_1 = new javax.swing.JLabel();
        ip_form_id = new javax.swing.JTextField();
        ip_form_label_2 = new javax.swing.JLabel();
        ip_truck_type = new javax.swing.JComboBox<>();
        ip_form_alert = new javax.swing.JLabel();
        ip_form_submit = new javax.swing.JButton();
        delete_page = new javax.swing.JPanel();
        dp_page_head = new javax.swing.JLabel();
        dp_in_queue = new javax.swing.JLabel();
        dp_id = new javax.swing.JLabel();
        dp_type = new javax.swing.JLabel();
        dp_weight = new javax.swing.JLabel();
        dp_status = new javax.swing.JLabel();
        dp_call_btn = new javax.swing.JButton();
        dp_criterion = new javax.swing.JPanel();
        dp_criterion_text_r1 = new javax.swing.JLabel();
        dp_criterion_text_r2 = new javax.swing.JLabel();
        dp_criterion_text_r3 = new javax.swing.JLabel();
        dp_criterion_text_r4 = new javax.swing.JLabel();
        list_page = new javax.swing.JPanel();
        lp_page_head = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        lp_table = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("คิวชั่งน้ำหนักรถ");
        setBackground(new java.awt.Color(255, 255, 255));

        frame.setBackground(new java.awt.Color(71, 71, 71));

        navigation.setBackground(new java.awt.Color(31, 31, 31));

        program_name.setFont(new java.awt.Font("Prompt", 0, 28)); // NOI18N
        program_name.setForeground(new java.awt.Color(255, 255, 0));
        program_name.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        program_name.setText("คิวชั่งน้ำหนักรถ");

        nav_menu_1.setBackground(new java.awt.Color(50, 50, 50));
        nav_menu_1.setForeground(new java.awt.Color(255, 255, 255));
        nav_menu_1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        nav_menu_1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav_menu_1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nav_menu_1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nav_menu_1MouseExited(evt);
            }
        });

        nav_menu_1_label.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        nav_menu_1_label.setForeground(new java.awt.Color(255, 255, 255));
        nav_menu_1_label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        nav_menu_1_label.setText("เพิ่มรถเข้าคิว");

        javax.swing.GroupLayout nav_menu_1Layout = new javax.swing.GroupLayout(nav_menu_1);
        nav_menu_1.setLayout(nav_menu_1Layout);
        nav_menu_1Layout.setHorizontalGroup(
            nav_menu_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nav_menu_1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nav_menu_1_label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        nav_menu_1Layout.setVerticalGroup(
            nav_menu_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(nav_menu_1_label, javax.swing.GroupLayout.DEFAULT_SIZE, 45, Short.MAX_VALUE)
        );

        nav_menu_2.setBackground(new java.awt.Color(50, 50, 50));
        nav_menu_2.setForeground(new java.awt.Color(255, 255, 255));
        nav_menu_2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        nav_menu_2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav_menu_2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nav_menu_2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nav_menu_2MouseExited(evt);
            }
        });

        nav_menu_2_label.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        nav_menu_2_label.setForeground(new java.awt.Color(255, 255, 255));
        nav_menu_2_label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        nav_menu_2_label.setText("ชั่งน้ำหนัก");

        javax.swing.GroupLayout nav_menu_2Layout = new javax.swing.GroupLayout(nav_menu_2);
        nav_menu_2.setLayout(nav_menu_2Layout);
        nav_menu_2Layout.setHorizontalGroup(
            nav_menu_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nav_menu_2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nav_menu_2_label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        nav_menu_2Layout.setVerticalGroup(
            nav_menu_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(nav_menu_2_label, javax.swing.GroupLayout.DEFAULT_SIZE, 45, Short.MAX_VALUE)
        );

        nav_menu_3.setBackground(new java.awt.Color(50, 50, 50));
        nav_menu_3.setForeground(new java.awt.Color(255, 255, 255));
        nav_menu_3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        nav_menu_3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                nav_menu_3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nav_menu_3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nav_menu_3MouseExited(evt);
            }
        });

        nav_menu_3_label.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        nav_menu_3_label.setForeground(new java.awt.Color(255, 255, 255));
        nav_menu_3_label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        nav_menu_3_label.setText("รายการรถในคิว");

        javax.swing.GroupLayout nav_menu_3Layout = new javax.swing.GroupLayout(nav_menu_3);
        nav_menu_3.setLayout(nav_menu_3Layout);
        nav_menu_3Layout.setHorizontalGroup(
            nav_menu_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(nav_menu_3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nav_menu_3_label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        nav_menu_3Layout.setVerticalGroup(
            nav_menu_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(nav_menu_3_label, javax.swing.GroupLayout.DEFAULT_SIZE, 45, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout navigationLayout = new javax.swing.GroupLayout(navigation);
        navigation.setLayout(navigationLayout);
        navigationLayout.setHorizontalGroup(
            navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(nav_menu_1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(navigationLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(program_name, javax.swing.GroupLayout.DEFAULT_SIZE, 271, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(nav_menu_2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(nav_menu_3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        navigationLayout.setVerticalGroup(
            navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navigationLayout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(program_name)
                .addGap(53, 53, 53)
                .addComponent(nav_menu_1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nav_menu_2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nav_menu_3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(187, Short.MAX_VALUE))
        );

        page_container.setBackground(new java.awt.Color(71, 71, 71));

        insert_page.setBackground(new java.awt.Color(71, 71, 71));

        ip_page_head.setFont(new java.awt.Font("Prompt", 0, 30)); // NOI18N
        ip_page_head.setForeground(new java.awt.Color(255, 255, 0));
        ip_page_head.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ip_page_head.setText("ฟอร์มเพิ่มรถเข้าคิว");

        ip_form_label_1.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        ip_form_label_1.setForeground(new java.awt.Color(255, 255, 255));
        ip_form_label_1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ip_form_label_1.setText("เลขทะเบียน : ");

        ip_form_id.setBackground(new java.awt.Color(60, 60, 60));
        ip_form_id.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        ip_form_id.setForeground(new java.awt.Color(255, 255, 255));
        ip_form_id.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        ip_form_label_2.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        ip_form_label_2.setForeground(new java.awt.Color(255, 255, 255));
        ip_form_label_2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ip_form_label_2.setText("ประเภทรถ : ");

        ip_truck_type.setBackground(new java.awt.Color(50, 50, 50));
        ip_truck_type.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        ip_truck_type.setForeground(new java.awt.Color(255, 255, 255));
        ip_truck_type.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "- เลือกประเภทรถ -", "รถบรรทุก 6 ล้อ", "รถบรรทุก 10 ล้อ", "รถพ่วง" }));
        ip_truck_type.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(30, 30, 30)));

        ip_form_alert.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        ip_form_alert.setForeground(new java.awt.Color(255, 255, 51));
        ip_form_alert.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        ip_form_submit.setBackground(new java.awt.Color(0, 0, 0));
        ip_form_submit.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        ip_form_submit.setForeground(new java.awt.Color(255, 255, 255));
        ip_form_submit.setText("บันทึก");
        ip_form_submit.setBorder(null);
        ip_form_submit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ip_form_submit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ip_form_submitActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout insert_pageLayout = new javax.swing.GroupLayout(insert_page);
        insert_page.setLayout(insert_pageLayout);
        insert_pageLayout.setHorizontalGroup(
            insert_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insert_pageLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(insert_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(insert_pageLayout.createSequentialGroup()
                        .addComponent(ip_page_head, javax.swing.GroupLayout.DEFAULT_SIZE, 349, Short.MAX_VALUE)
                        .addGap(389, 389, 389))
                    .addGroup(insert_pageLayout.createSequentialGroup()
                        .addGroup(insert_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ip_form_submit, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(insert_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(ip_form_alert, javax.swing.GroupLayout.PREFERRED_SIZE, 423, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(insert_pageLayout.createSequentialGroup()
                                    .addGroup(insert_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(ip_form_label_1, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(ip_form_label_2, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(18, 18, 18)
                                    .addGroup(insert_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(ip_truck_type, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(ip_form_id, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        insert_pageLayout.setVerticalGroup(
            insert_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insert_pageLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(ip_page_head)
                .addGap(18, 18, 18)
                .addGroup(insert_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ip_form_id, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ip_form_label_1))
                .addGap(18, 18, 18)
                .addGroup(insert_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ip_truck_type, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ip_form_label_2))
                .addGap(31, 31, 31)
                .addComponent(ip_form_alert, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(ip_form_submit, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(179, Short.MAX_VALUE))
        );

        delete_page.setBackground(new java.awt.Color(71, 71, 71));

        dp_page_head.setFont(new java.awt.Font("Prompt", 0, 30)); // NOI18N
        dp_page_head.setForeground(new java.awt.Color(255, 255, 0));
        dp_page_head.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        dp_page_head.setText("ชั่งน้ำหนักรถ");

        dp_in_queue.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        dp_in_queue.setForeground(new java.awt.Color(102, 255, 0));
        dp_in_queue.setText("จำนวนรถที่รอคิวอยู่ : - คัน");

        dp_id.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        dp_id.setForeground(new java.awt.Color(255, 255, 255));
        dp_id.setText("เลขทะเบียน : -");

        dp_type.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        dp_type.setForeground(new java.awt.Color(255, 255, 255));
        dp_type.setText("ประเภทรถ : -");

        dp_weight.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        dp_weight.setForeground(new java.awt.Color(255, 255, 255));
        dp_weight.setText("น้ำหนัก [ตัน] : -");

        dp_status.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        dp_status.setForeground(new java.awt.Color(255, 255, 255));
        dp_status.setText("สถานะ : -");

        dp_call_btn.setBackground(new java.awt.Color(0, 0, 0));
        dp_call_btn.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        dp_call_btn.setForeground(new java.awt.Color(255, 255, 255));
        dp_call_btn.setText("เรียกรถเข้าชั่งน้ำหนัก");
        dp_call_btn.setBorder(null);
        dp_call_btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        dp_call_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dp_call_btnActionPerformed(evt);
            }
        });

        dp_criterion.setBackground(new java.awt.Color(90, 90, 90));
        dp_criterion.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        dp_criterion_text_r1.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        dp_criterion_text_r1.setForeground(new java.awt.Color(51, 255, 0));
        dp_criterion_text_r1.setText("เกณฑ์น้ำหนักของรถ");

        dp_criterion_text_r2.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        dp_criterion_text_r2.setForeground(new java.awt.Color(255, 255, 255));
        dp_criterion_text_r2.setText("รถบรรทุก 6 ล้อ : ไม่เกิน 15.0 ตัน");

        dp_criterion_text_r3.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        dp_criterion_text_r3.setForeground(new java.awt.Color(255, 255, 255));
        dp_criterion_text_r3.setText("รถบรรทุก 10 ล้อ : ไม่เกิน 25.0 ตัน");

        dp_criterion_text_r4.setFont(new java.awt.Font("Prompt", 0, 16)); // NOI18N
        dp_criterion_text_r4.setForeground(new java.awt.Color(255, 255, 255));
        dp_criterion_text_r4.setText("รถพ่วง : ไม่เกิน 50.5 ตัน");

        javax.swing.GroupLayout dp_criterionLayout = new javax.swing.GroupLayout(dp_criterion);
        dp_criterion.setLayout(dp_criterionLayout);
        dp_criterionLayout.setHorizontalGroup(
            dp_criterionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dp_criterionLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(dp_criterionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(dp_criterionLayout.createSequentialGroup()
                        .addComponent(dp_criterion_text_r1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(dp_criterion_text_r2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(dp_criterion_text_r3, javax.swing.GroupLayout.DEFAULT_SIZE, 311, Short.MAX_VALUE)
                    .addComponent(dp_criterion_text_r4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        dp_criterionLayout.setVerticalGroup(
            dp_criterionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dp_criterionLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(dp_criterion_text_r1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(dp_criterion_text_r2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(dp_criterion_text_r3, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(dp_criterion_text_r4, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout delete_pageLayout = new javax.swing.GroupLayout(delete_page);
        delete_page.setLayout(delete_pageLayout);
        delete_pageLayout.setHorizontalGroup(
            delete_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(delete_pageLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(delete_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(delete_pageLayout.createSequentialGroup()
                        .addComponent(dp_page_head, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(389, 389, 389))
                    .addGroup(delete_pageLayout.createSequentialGroup()
                        .addGroup(delete_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(delete_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(dp_id, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(dp_in_queue, javax.swing.GroupLayout.DEFAULT_SIZE, 360, Short.MAX_VALUE))
                            .addComponent(dp_status, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dp_weight, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dp_type, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(delete_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(dp_call_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dp_criterion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(35, Short.MAX_VALUE))))
        );
        delete_pageLayout.setVerticalGroup(
            delete_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(delete_pageLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(dp_page_head)
                .addGap(18, 18, 18)
                .addGroup(delete_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dp_in_queue, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dp_call_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(delete_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(delete_pageLayout.createSequentialGroup()
                        .addComponent(dp_id, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(dp_type, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(dp_weight, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(dp_status, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(dp_criterion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(118, Short.MAX_VALUE))
        );

        list_page.setBackground(new java.awt.Color(71, 71, 71));

        lp_page_head.setFont(new java.awt.Font("Prompt", 0, 30)); // NOI18N
        lp_page_head.setForeground(new java.awt.Color(255, 255, 0));
        lp_page_head.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lp_page_head.setText("รายการรถในคิว");

        lp_table.setBackground(new java.awt.Color(51, 51, 51));
        lp_table.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        lp_table.setForeground(new java.awt.Color(255, 255, 255));
        lp_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null}
            },
            new String [] {
                "เลขทะเบียน", "ประเภท"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        lp_table.setRowHeight(40);
        jScrollPane1.setViewportView(lp_table);

        javax.swing.GroupLayout list_pageLayout = new javax.swing.GroupLayout(list_page);
        list_page.setLayout(list_pageLayout);
        list_pageLayout.setHorizontalGroup(
            list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(list_pageLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lp_page_head, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 719, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        list_pageLayout.setVerticalGroup(
            list_pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(list_pageLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lp_page_head)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 469, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout page_containerLayout = new javax.swing.GroupLayout(page_container);
        page_container.setLayout(page_containerLayout);
        page_containerLayout.setHorizontalGroup(
            page_containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(insert_page, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(page_containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(delete_page, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(page_containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(list_page, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        page_containerLayout.setVerticalGroup(
            page_containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(insert_page, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(page_containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(delete_page, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(page_containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(list_page, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout frameLayout = new javax.swing.GroupLayout(frame);
        frame.setLayout(frameLayout);
        frameLayout.setHorizontalGroup(
            frameLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(frameLayout.createSequentialGroup()
                .addComponent(navigation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(page_container, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        frameLayout.setVerticalGroup(
            frameLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(navigation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(page_container, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(frame, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(frame, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
            java.util.logging.Logger.getLogger(COS2103_HW_3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                COS2103_HW_3 frame = new COS2103_HW_3();

                frame.setVisible(true);
                frame.insert_page.setVisible(true);
                frame.delete_page.setVisible(false);
                frame.list_page.setVisible(false);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel delete_page;
    private javax.swing.JButton dp_call_btn;
    private javax.swing.JPanel dp_criterion;
    private javax.swing.JLabel dp_criterion_text_r1;
    private javax.swing.JLabel dp_criterion_text_r2;
    private javax.swing.JLabel dp_criterion_text_r3;
    private javax.swing.JLabel dp_criterion_text_r4;
    private javax.swing.JLabel dp_id;
    private javax.swing.JLabel dp_in_queue;
    private javax.swing.JLabel dp_page_head;
    private javax.swing.JLabel dp_status;
    private javax.swing.JLabel dp_type;
    private javax.swing.JLabel dp_weight;
    private javax.swing.JPanel frame;
    private javax.swing.JPanel insert_page;
    private javax.swing.JLabel ip_form_alert;
    private javax.swing.JTextField ip_form_id;
    private javax.swing.JLabel ip_form_label_1;
    private javax.swing.JLabel ip_form_label_2;
    private javax.swing.JButton ip_form_submit;
    private javax.swing.JLabel ip_page_head;
    private javax.swing.JComboBox<String> ip_truck_type;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel list_page;
    private javax.swing.JLabel lp_page_head;
    private javax.swing.JTable lp_table;
    private javax.swing.JPanel nav_menu_1;
    private javax.swing.JLabel nav_menu_1_label;
    private javax.swing.JPanel nav_menu_2;
    private javax.swing.JLabel nav_menu_2_label;
    private javax.swing.JPanel nav_menu_3;
    private javax.swing.JLabel nav_menu_3_label;
    private javax.swing.JPanel navigation;
    private javax.swing.JPanel page_container;
    private javax.swing.JLabel program_name;
    // End of variables declaration//GEN-END:variables
}
