package page;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.*;
import java.util.*;
import javax.swing.table.DefaultTableModel;

import javax.swing.*;

public class app {
    private JFrame fr;
    private JButton btn_admin;

    public void header() {
        JPanel header = new JPanel();
        header.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        header.setBackground(new Color(52, 73, 94));
        JButton admin = new JButton("Admin");
        header.add(admin);
        fr = new JFrame("ระบบร้านค้า อุปกร์ไฟฟ้า");
        fr.add(header, BorderLayout.NORTH);
        fr.setSize(400, 200);
        fr.setLocationRelativeTo(null);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.setVisible(true);
    }

    public void footer() {
        JPanel footerPanel = new JPanel();
        footerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(new Color(160, 160, 160));
        JLabel footerLabel = new JLabel("Footer Section");
        footerLabel.setFont(new Font("TimesRoman", Font.BOLD, 32));
        footerPanel.add(footerLabel);
        fr.add(footerPanel, BorderLayout.SOUTH);
    }

    // public void content() {
    //     JPanel contentPanel = new JPanel();
    //     contentPanel.setLayout(new GridLayout(1, 2, 10, 50));
    //     contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    //     JButton bt1 = new JButton("B1");
    //     JButton bt2 = new JButton("B2");

    //     String[] field = { "Id", "Name", "Image", "Price" };
    //     Object[][] data = {
    //             { "1", "iPhone 14 Pro Max", new ImageIcon(getClass().getResource("/Image/L1.jpg")), "45000" },
    //             { "2", "Samsung Galaxy S23 Ultra", new ImageIcon("img1.jpg"), "40000" },
    //             { "3", "Google Pixel 7 Pro", new ImageIcon("img1.jpg"), "35000" },
    //             { "4", "OnePlus 11", new ImageIcon("img1.jpg"), "30000" },
    //     };

    //     DefaultTableModel model = new DefaultTableModel(data, field) {
    //         @Override
    //         public Class<?> getColumnClass(int column) {
    //             if (column == 2) { // คอลัมน์ที่ 2 (นับจาก 0) คือ "Image"
    //                 return ImageIcon.class;
    //             }
    //             return Object.class;
    //         }
    //     };
    //     JTable table = new JTable(model);
    //     JScrollPane sp = new JScrollPane(table);
    //     table.setRowHeight(100);
    //     contentPanel.add(bt1);
    //     contentPanel.add(table);

    //     fr.add(contentPanel);
    // }
    public void content() {
    // 1. Main Panel แบ่งหน้าจอซ้าย-ขวาด้วย GridLayout(1, 2)
    JPanel contentPanel = new JPanel(new GridLayout(1, 2, 20, 0));
    contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    contentPanel.setBackground(new Color(245, 245, 245)); // สีพื้นหลังเทาอ่อนๆ แบบในรูป

    // --- [ฝั่งซ้าย: รายการที่ซื้อ] ---
    JPanel leftPanel = new JPanel(new BorderLayout());
    leftPanel.setOpaque(false);
    
    JLabel cartTitle = new JLabel("รายการที่ซื้อ", JLabel.LEFT);
    cartTitle.setFont(new Font("Tahoma", Font.BOLD, 18));
    leftPanel.add(cartTitle, BorderLayout.NORTH);

    String[] columns = {"สินค้า", "ราคา"};
    DefaultTableModel cartModel = new DefaultTableModel(null, columns);
    JTable cartTable = new JTable(cartModel);
    cartTable.setRowHeight(30);
    JScrollPane spCart = new JScrollPane(cartTable);
    leftPanel.add(spCart, BorderLayout.CENTER);

    // --- [ฝั่งขวา: รายการสินค้าแบบ Card] ---
    // ใช้ GridLayout(0, 2) หมายถึงกี่แถวก็ได้ แต่มี 2 คอลัมน์ (ตามรูปที่คุณส่งมา)
    JPanel productGrid = new JPanel(new GridLayout(0, 2, 15, 15));
    productGrid.setOpaque(false);

    // ข้อมูลจำลอง 
    String[][] products = {
        {"gma", "400", "/Image/L1.jpg"},
        {"ipad3", "50,000", "/Image/L1.jpg"},
        {"ipad2", "50,000", "/Image/L1.jpg"},
        {"ipad1", "12,000", "/Image/L1.jpg"},
        {"ipad3", "50,000", "/Image/L1.jpg"},
        {"ipad2", "50,000", "/Image/L1.jpg"}
    };

    for (String[] p : products) {
        productGrid.add(createProductCard(p[0], p[1], p[2]));
    }

    JScrollPane spProduct = new JScrollPane(productGrid);
    spProduct.setBorder(null);
    spProduct.setOpaque(false);
    spProduct.getViewport().setOpaque(false);

    // นำใส่ Main Panel
    contentPanel.add(leftPanel);   // ซ้าย
    contentPanel.add(spProduct);   // ขวา

    fr.add(contentPanel, BorderLayout.CENTER);
}

// ฟังก์ชันสร้างการ์ดสินค้าให้เหมือนในรูป
private JPanel createProductCard(String name, String price, String imgPath) {
    JPanel card = new JPanel(new BorderLayout(5, 5));
    card.setBackground(Color.WHITE);
    // เพิ่มเส้นขอบสีเทาอ่อนๆ ให้ดูเหมือนการ์ด
    card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
    ));

    // 1. ส่วนรูปภาพ (ปรับขนาดให้คงที่)
    try {
        ImageIcon icon = new ImageIcon(getClass().getResource(imgPath));
        Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(img), JLabel.CENTER);
        card.add(imgLabel, BorderLayout.NORTH);
    } catch (Exception e) {
        card.add(new JLabel("No Image"), BorderLayout.NORTH);
    }

    // 2. ส่วนชื่อและราคา (วางไว้ตรงกลาง)
    JPanel infoPanel = new JPanel(new GridLayout(2, 1));
    infoPanel.setOpaque(false);
    JLabel lblName = new JLabel(name, JLabel.CENTER);
    lblName.setFont(new Font("Tahoma", Font.PLAIN, 14));
    JLabel lblPrice = new JLabel(price, JLabel.CENTER);
    lblPrice.setForeground(Color.GRAY);
    
    infoPanel.add(lblName);
    infoPanel.add(lblPrice);
    card.add(infoPanel, BorderLayout.CENTER);

    // 3. ปุ่ม Add to cart (สีน้ำเงิน)
    JButton btnAdd = new JButton("🛒 Add to cart");
    btnAdd.setBackground(new Color(13, 110, 253)); // สีน้ำเงินแบบ Bootstrap
    btnAdd.setForeground(Color.WHITE);
    btnAdd.setFocusPainted(false);
    btnAdd.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
    card.add(btnAdd, BorderLayout.SOUTH);

    return card;
}

    public static void main(String[] args) {
        app app = new app();
        app.header();
        app.footer();
        app.content();
    }
}
