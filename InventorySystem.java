import javax.swing.*;
import java.awt.*;
//import java.awt.event.*;

public class InventorySystem extends JFrame {

    JTextField cname, phone;

    JTextField soap, cream, wash, spray, gel, lotion;
    JTextField rice, oil, daal, wheat, sugar, tea;
    JTextField maza, cola, frooti, thumbs, limca, sprite;

    JTextArea bill;

    public InventorySystem() {

        setTitle("Inventory Management System | Project Zone");
        setSize(900,600);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("Inventory Management System | Project Zone");
        title.setBounds(250,10,400,30);
        add(title);

        JLabel l1 = new JLabel("Customer Name");
        l1.setBounds(50,50,120,25);
        add(l1);

        cname = new JTextField();
        cname.setBounds(170,50,150,25);
        add(cname);

        JLabel l2 = new JLabel("Phone No");
        l2.setBounds(350,50,100,25);
        add(l2);

        phone = new JTextField();
        phone.setBounds(430,50,150,25);
        add(phone);

        JPanel cos = new JPanel();
        cos.setBorder(BorderFactory.createTitledBorder("Cosmetics"));
        cos.setBounds(50,100,200,200);
        cos.setLayout(new GridLayout(6,2));

        soap = new JTextField("0");
        cream = new JTextField("0");
        wash = new JTextField("0");
        spray = new JTextField("0");
        gel = new JTextField("0");
        lotion = new JTextField("0");

        cos.add(new JLabel("Bath Soap")); cos.add(soap);
        cos.add(new JLabel("Face Cream")); cos.add(cream);
        cos.add(new JLabel("Face Wash")); cos.add(wash);
        cos.add(new JLabel("Hair Spray")); cos.add(spray);
        cos.add(new JLabel("Hair Gel")); cos.add(gel);
        cos.add(new JLabel("Body Lotion")); cos.add(lotion);

        add(cos);

        JPanel gro = new JPanel();
        gro.setBorder(BorderFactory.createTitledBorder("Grocery"));
        gro.setBounds(300,100,200,200);
        gro.setLayout(new GridLayout(6,2));

        rice = new JTextField("0");
        oil = new JTextField("0");
        daal = new JTextField("0");
        wheat = new JTextField("0");
        sugar = new JTextField("0");
        tea = new JTextField("0");

        gro.add(new JLabel("Rice")); gro.add(rice);
        gro.add(new JLabel("Food Oil")); gro.add(oil);
        gro.add(new JLabel("Daal")); gro.add(daal);
        gro.add(new JLabel("Wheat")); gro.add(wheat);
        gro.add(new JLabel("Sugar")); gro.add(sugar);
        gro.add(new JLabel("Tea")); gro.add(tea);

        add(gro);

        JPanel cold = new JPanel();
        cold.setBorder(BorderFactory.createTitledBorder("Cold Drinks"));
        cold.setBounds(550,100,200,200);
        cold.setLayout(new GridLayout(6,2));

        maza = new JTextField("0");
        cola = new JTextField("0");
        frooti = new JTextField("0");
        thumbs = new JTextField("0");
        limca = new JTextField("0");
        sprite = new JTextField("0");

        cold.add(new JLabel("Maza")); cold.add(maza);
        cold.add(new JLabel("Coca Cola")); cold.add(cola);
        cold.add(new JLabel("Frooti")); cold.add(frooti);
        cold.add(new JLabel("Thumbs Up")); cold.add(thumbs);
        cold.add(new JLabel("Limca")); cold.add(limca);
        cold.add(new JLabel("Sprite")); cold.add(sprite);

        add(cold);

        bill = new JTextArea();
        bill.setBounds(50,320,700,150);
        add(bill);

        JButton total = new JButton("Total");
        total.setBounds(100,500,100,30);
        add(total);

        JButton gen = new JButton("Generate Bill");
        gen.setBounds(250,500,150,30);
        add(gen);

        JButton clear = new JButton("Clear");
        clear.setBounds(450,500,100,30);
        add(clear);

        JButton exit = new JButton("Exit");
        exit.setBounds(600,500,100,30);
        add(exit);

        total.addActionListener(e -> calculate());
        gen.addActionListener(e -> generateBill());
        clear.addActionListener(e -> reset());
        exit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    void calculate() {
        int c = val(soap)+val(cream)+val(wash)+val(spray)+val(gel)+val(lotion);
        int g = val(rice)+val(oil)+val(daal)+val(wheat)+val(sugar)+val(tea);
        int d = val(maza)+val(cola)+val(frooti)+val(thumbs)+val(limca)+val(sprite);

        bill.setText("Cosmetics Total: "+c+"\nGrocery Total: "+g+"\nCold Drinks Total: "+d);
    }
    void generateBill() {

    bill.setText("Customer: "+cname.getText()+"\nPhone: "+phone.getText()+"\n\n");

    bill.append("Items:\n");

    addItem("Bath Soap", soap);
    addItem("Face Cream", cream);
    addItem("Rice", rice);
    addItem("Food Oil", oil);
    addItem("Coca Cola", cola);

    int total = (val(soap) * 50) + 
                (val(cream) * 100) + 
                (val(rice) * 60) + 
                (val(oil) * 150) + 
                (val(cola) * 40);

    bill.append("\nTotal Amount: " + total);
}

    void addItem(String name, JTextField t) {
        int v = val(t);
        if(v>0)
            bill.append(name+" : "+v+"\n");
    }

    int val(JTextField t) {
        return Integer.parseInt(t.getText());
    }

    void reset() {
        cname.setText("");
        phone.setText("");

        JTextField[] all = {soap,cream,wash,spray,gel,lotion,rice,oil,daal,wheat,sugar,tea,maza,cola,frooti,thumbs,limca,sprite};
        for(JTextField t: all)
            t.setText("0");

        bill.setText("");
    }

    public static void main(String[] args) {
        new InventorySystem();
    }
}