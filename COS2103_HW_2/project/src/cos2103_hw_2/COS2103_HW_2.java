package cos2103_hw_2;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class COS2103_HW_2 extends javax.swing.JFrame {
    int StackA[], StackB[], StackC[], maxStk, min;
    int[] top = {-1, -1, -1};
    JLabel JOPLabel = new JLabel("");

    public COS2103_HW_2() {
        JOPLabel.setFont(new java.awt.Font("Prompt", 0, 14));
        JOPLabel.setForeground(new java.awt.Color(0, 0, 0));
 
        // Todo: Create stack
        boolean pass = true;
        do {
            JOPLabel.setText("ป้อนขนาดของ Stack");
            String input = JOptionPane.showInputDialog(null, JOPLabel, "ขนาดของ Stack", 3);
            
            if (input == null) { System.exit(0); }
            
            try {
                maxStk = Integer.parseInt(input);
                
                StackA = new int[maxStk];
                StackB = new int[maxStk];
                StackC = new int[maxStk];

                pass = false;
            } catch (NumberFormatException err) {
                System.err.println(err);
                JOPLabel.setText("ป้อนขนาดของ Stack เป็นตัวเลข");
                JOptionPane.showMessageDialog(null, JOPLabel, "Error", 0, null);
            }
        
        } while (pass);

        initComponents();
    }

    // Todo: Push
    public boolean push(int stack[], int item, int index) {
        if (top[index] < maxStk - 1) {
            top[index] ++;
            stack[top[index]] = item;
            return true;
        } 
        
        throw new IllegalStateException("Stack overflow");
    }

    // Todo: Pop
    public int pop(int stack[], int index) {
        if (top[index] > -1) {
            int item = stack[top[index]];
            top[index]--;
            return item;
        }

        throw new IllegalStateException("Stack underflow");
    }

    // Todo: Show stack
    public void showStack() {
        
        stack_a_data.setText("");
        stack_b_data.setText("");
        stack_c_data.setText("");

        for (int i = top[0]; i > -1; i--) {
            stack_a_data.setText(stack_a_data.getText() + StackA[i] + "\n");
        }

        for (int i = top[1]; i > -1; i--) {
            stack_b_data.setText(stack_b_data.getText() + StackB[i] + "\n");
        }

        for (int i = top[2]; i > -1; i--) {
            stack_c_data.setText(stack_c_data.getText() + StackC[i] + "\n");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Panel = new javax.swing.JPanel();
        program_head = new javax.swing.JLabel();
        input_label = new javax.swing.JLabel();
        input_stack = new javax.swing.JTextField();
        push_btn = new javax.swing.JButton();
        stack_a = new javax.swing.JPanel();
        stack_a_label = new javax.swing.JLabel();
        stack_a_data = new javax.swing.JTextArea();
        stack_b = new javax.swing.JPanel();
        stack_b_label = new javax.swing.JLabel();
        stack_b_data = new javax.swing.JTextArea();
        stack_c = new javax.swing.JPanel();
        stack_c_label = new javax.swing.JLabel();
        stack_c_data = new javax.swing.JTextArea();
        pop_a_push_b = new javax.swing.JButton();
        pop_b_push_a = new javax.swing.JButton();
        pop_b_push_c = new javax.swing.JButton();
        pop_c_push_b = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("โปรแกรมเรียงตัวเลข");
        setBackground(new java.awt.Color(255, 30, 30));
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N

        Panel.setBackground(new java.awt.Color(31, 31, 31));

        program_head.setFont(new java.awt.Font("Prompt", 0, 36)); // NOI18N
        program_head.setForeground(new java.awt.Color(255, 255, 0));
        program_head.setText("โปรแกรมเรียงตัวเลข");

        input_label.setFont(new java.awt.Font("Prompt", 0, 20)); // NOI18N
        input_label.setForeground(new java.awt.Color(255, 255, 0));
        input_label.setText("ป้อนตัวเลข :");

        input_stack.setBackground(new java.awt.Color(41, 41, 41));
        input_stack.setFont(new java.awt.Font("Prompt", 0, 18)); // NOI18N
        input_stack.setForeground(new java.awt.Color(255, 255, 255));
        input_stack.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        push_btn.setBackground(new java.awt.Color(0, 0, 0));
        push_btn.setFont(new java.awt.Font("Prompt", 1, 18)); // NOI18N
        push_btn.setForeground(new java.awt.Color(255, 255, 0));
        push_btn.setText("บันทึก");
        push_btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        push_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                push_btnActionPerformed(evt);
            }
        });

        stack_a.setBackground(new java.awt.Color(0, 153, 255));

        stack_a_label.setFont(new java.awt.Font("Prompt", 1, 16)); // NOI18N
        stack_a_label.setForeground(new java.awt.Color(255, 255, 255));
        stack_a_label.setText("STACK : A");

        stack_a_data.setBackground(new java.awt.Color(153, 153, 255));
        stack_a_data.setColumns(20);
        stack_a_data.setFont(new java.awt.Font("Prompt", 1, 18)); // NOI18N
        stack_a_data.setForeground(new java.awt.Color(255, 255, 255));
        stack_a_data.setRows(5);
        stack_a_data.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        stack_a_data.setDisabledTextColor(new java.awt.Color(0, 0, 102));
        stack_a_data.setSelectionColor(new java.awt.Color(153, 153, 255));

        javax.swing.GroupLayout stack_aLayout = new javax.swing.GroupLayout(stack_a);
        stack_a.setLayout(stack_aLayout);
        stack_aLayout.setHorizontalGroup(
            stack_aLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stack_aLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(stack_aLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(stack_a_label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(stack_a_data, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        stack_aLayout.setVerticalGroup(
            stack_aLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stack_aLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(stack_a_label)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(stack_a_data)
                .addContainerGap())
        );

        stack_b.setBackground(new java.awt.Color(255, 255, 102));

        stack_b_label.setFont(new java.awt.Font("Prompt", 1, 16)); // NOI18N
        stack_b_label.setForeground(new java.awt.Color(0, 0, 0));
        stack_b_label.setText("STACK : B");

        stack_b_data.setBackground(new java.awt.Color(255, 255, 153));
        stack_b_data.setColumns(20);
        stack_b_data.setFont(new java.awt.Font("Prompt", 1, 18)); // NOI18N
        stack_b_data.setForeground(new java.awt.Color(0, 0, 0));
        stack_b_data.setRows(5);
        stack_b_data.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        stack_b_data.setDisabledTextColor(new java.awt.Color(0, 0, 102));
        stack_b_data.setSelectedTextColor(new java.awt.Color(0, 0, 0));
        stack_b_data.setSelectionColor(new java.awt.Color(255, 255, 153));

        javax.swing.GroupLayout stack_bLayout = new javax.swing.GroupLayout(stack_b);
        stack_b.setLayout(stack_bLayout);
        stack_bLayout.setHorizontalGroup(
            stack_bLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stack_bLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(stack_bLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(stack_b_label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(stack_b_data, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        stack_bLayout.setVerticalGroup(
            stack_bLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stack_bLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(stack_b_label)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(stack_b_data)
                .addContainerGap())
        );

        stack_c.setBackground(new java.awt.Color(255, 102, 102));

        stack_c_label.setFont(new java.awt.Font("Prompt", 1, 16)); // NOI18N
        stack_c_label.setForeground(new java.awt.Color(255, 255, 255));
        stack_c_label.setText("STACK : C");

        stack_c_data.setBackground(new java.awt.Color(255, 204, 204));
        stack_c_data.setColumns(20);
        stack_c_data.setFont(new java.awt.Font("Prompt", 1, 18)); // NOI18N
        stack_c_data.setForeground(new java.awt.Color(0, 0, 0));
        stack_c_data.setRows(5);
        stack_c_data.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        stack_c_data.setDisabledTextColor(new java.awt.Color(0, 0, 102));
        stack_c_data.setSelectedTextColor(new java.awt.Color(0, 0, 0));
        stack_c_data.setSelectionColor(new java.awt.Color(255, 204, 204));

        javax.swing.GroupLayout stack_cLayout = new javax.swing.GroupLayout(stack_c);
        stack_c.setLayout(stack_cLayout);
        stack_cLayout.setHorizontalGroup(
            stack_cLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stack_cLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(stack_cLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(stack_c_label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(stack_c_data, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        stack_cLayout.setVerticalGroup(
            stack_cLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stack_cLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(stack_c_label)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(stack_c_data, javax.swing.GroupLayout.DEFAULT_SIZE, 288, Short.MAX_VALUE)
                .addContainerGap())
        );

        pop_a_push_b.setBackground(new java.awt.Color(0, 0, 0));
        pop_a_push_b.setFont(new java.awt.Font("Prompt", 1, 18)); // NOI18N
        pop_a_push_b.setForeground(new java.awt.Color(255, 255, 0));
        pop_a_push_b.setText("A --> B");
        pop_a_push_b.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pop_a_push_b.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pop_a_push_bActionPerformed(evt);
            }
        });

        pop_b_push_a.setBackground(new java.awt.Color(0, 0, 0));
        pop_b_push_a.setFont(new java.awt.Font("Prompt", 1, 18)); // NOI18N
        pop_b_push_a.setForeground(new java.awt.Color(255, 255, 0));
        pop_b_push_a.setText("A <-- B");
        pop_b_push_a.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pop_b_push_a.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pop_b_push_aActionPerformed(evt);
            }
        });

        pop_b_push_c.setBackground(new java.awt.Color(0, 0, 0));
        pop_b_push_c.setFont(new java.awt.Font("Prompt", 1, 18)); // NOI18N
        pop_b_push_c.setForeground(new java.awt.Color(255, 255, 0));
        pop_b_push_c.setText("B --> C");
        pop_b_push_c.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pop_b_push_c.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pop_b_push_cActionPerformed(evt);
            }
        });

        pop_c_push_b.setBackground(new java.awt.Color(0, 0, 0));
        pop_c_push_b.setFont(new java.awt.Font("Prompt", 1, 18)); // NOI18N
        pop_c_push_b.setForeground(new java.awt.Color(255, 255, 0));
        pop_c_push_b.setText("B <-- C");
        pop_c_push_b.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pop_c_push_b.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pop_c_push_bActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PanelLayout = new javax.swing.GroupLayout(Panel);
        Panel.setLayout(PanelLayout);
        PanelLayout.setHorizontalGroup(
            PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(program_head)
                    .addGroup(PanelLayout.createSequentialGroup()
                        .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelLayout.createSequentialGroup()
                                .addComponent(stack_a, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40)
                                .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(pop_a_push_b, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(pop_b_push_a, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(PanelLayout.createSequentialGroup()
                                .addComponent(input_label)
                                .addGap(18, 18, 18)
                                .addComponent(input_stack, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(stack_b, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(push_btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(40, 40, 40)
                        .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(pop_b_push_c, javax.swing.GroupLayout.DEFAULT_SIZE, 115, Short.MAX_VALUE)
                            .addComponent(pop_c_push_b, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(40, 40, 40)
                        .addComponent(stack_c, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        PanelLayout.setVerticalGroup(
            PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(program_head)
                .addGap(18, 18, 18)
                .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(input_label, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(input_stack)
                        .addComponent(push_btn)))
                .addGap(18, 18, 18)
                .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(PanelLayout.createSequentialGroup()
                        .addComponent(pop_a_push_b)
                        .addGap(253, 253, 253)
                        .addComponent(pop_b_push_a))
                    .addGroup(PanelLayout.createSequentialGroup()
                        .addComponent(pop_b_push_c)
                        .addGap(253, 253, 253)
                        .addComponent(pop_c_push_b))
                    .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(stack_c, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(stack_a, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(stack_b, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(0, 31, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void push_btnActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            
            int item = Integer.parseInt(input_stack.getText());

            if (item <= min || (top[0] == -1 && top[1] == -1 && top[2] == -1)) {
                push(StackA, item, 0);
                showStack();
                min = item;
            } else {
                JOPLabel.setText("กรุณากรอกตัวเลขที่น้อยกว่า " + min);
                JOptionPane.showMessageDialog(null, JOPLabel, "Error", 0, null);
            }

            input_stack.setText("");

        } catch (NumberFormatException e) {
            JOPLabel.setText("กรุณากรอกตัวเลข");
            JOptionPane.showMessageDialog(null, JOPLabel, "Error", 0, null);
            System.err.println(e.getMessage());
        } catch (IllegalStateException e) {
            JOPLabel.setText(e.getMessage());
            JOptionPane.showMessageDialog(null, JOPLabel, "Error", 0, null);
        }
    }

    private void pop_a_push_bActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int item = pop(StackA, 0);
            
            try {
                push(StackB, item, 1);
                showStack();
            } catch (IllegalStateException e) {
                push(StackA, item, 0);
                showStack();
                throw e;
            }

        } catch (IllegalStateException e) {
            JOPLabel.setText(e.getMessage());
            JOptionPane.showMessageDialog(null, JOPLabel, "Error", 0, null);
        }
    }

    private void pop_b_push_cActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int item = pop(StackB, 1);
            
            try {
                push(StackC, item, 2);
                showStack();
            } catch (IllegalStateException e) {
                push(StackB, item, 1);
                showStack();
                throw e;
            }

        } catch (IllegalStateException e) {
            JOPLabel.setText(e.getMessage());
            JOptionPane.showMessageDialog(null, JOPLabel, "Error", 0, null);
        }
    }

    private void pop_c_push_bActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int item = pop(StackC, 2);
            
            try {
                push(StackB, item, 1);
                showStack();
            } catch (IllegalStateException e) {
                push(StackC, item, 2);
                showStack();
                throw e;
            }

        } catch (IllegalStateException e) {
            JOPLabel.setText(e.getMessage());
            JOptionPane.showMessageDialog(null, JOPLabel, "Error", 0, null);
        }
    }

    private void pop_b_push_aActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int item = pop(StackB, 1);
            
            try {
                push(StackA, item, 0);
                showStack();
            } catch (IllegalStateException e) {
                push(StackB, item, 1);
                showStack();
                throw e;
            }

        } catch (IllegalStateException e) {
            JOPLabel.setText(e.getMessage());
            JOptionPane.showMessageDialog(null, JOPLabel, "Error", 0, null);
        }
    }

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
            java.util.logging.Logger.getLogger(COS2103_HW_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(COS2103_HW_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new COS2103_HW_2().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Panel;
    private javax.swing.JLabel input_label;
    private javax.swing.JTextField input_stack;
    private javax.swing.JButton pop_a_push_b;
    private javax.swing.JButton pop_b_push_a;
    private javax.swing.JButton pop_b_push_c;
    private javax.swing.JButton pop_c_push_b;
    private javax.swing.JLabel program_head;
    private javax.swing.JButton push_btn;
    private javax.swing.JPanel stack_a;
    private javax.swing.JTextArea stack_a_data;
    private javax.swing.JLabel stack_a_label;
    private javax.swing.JPanel stack_b;
    private javax.swing.JTextArea stack_b_data;
    private javax.swing.JLabel stack_b_label;
    private javax.swing.JPanel stack_c;
    private javax.swing.JTextArea stack_c_data;
    private javax.swing.JLabel stack_c_label;
    // End of variables declaration//GEN-END:variables
}
