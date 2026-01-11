import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.*;


public class paint extends JFrame implements MouseMotionListener{

	JLabel label;
	JButton colorButton,resetButton;
	Color color;
	Graphics g;
	ImageIcon icon = new ImageIcon("icon.png");
	
	paint(){
		
		label = new JLabel();
		label.setBounds(20,40,100,20);
	
		colorButton = new JButton("Color");
		colorButton.setFocusable(false);
		
		
		colorButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				
				JColorChooser colorChooser = new JColorChooser();
				color = colorChooser.showDialog(null, "Choose color", Color.black);	
			}
			
		});
		

		this.addMouseMotionListener(this);
		
		this.addWindowListener(new WindowAdapter() {
			
			public void windowPerformed(WindowEvent e) {
				dispose();
			}
		});
		
		resetButton = new JButton("Reset");
		resetButton.setFocusable(false);
		resetButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				dispose();
				new paint();			}
			
		});
			
		this.add(label);
		this.add(colorButton);
		this.add(resetButton);
		
		this.setSize(1100,650);
		this.setVisible(true);
		this.setCursor(CROSSHAIR_CURSOR);;
		this.setTitle("Paint");
		this.getContentPane().setBackground(Color.white);
		this.setLayout(new FlowLayout());
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setIconImage(icon.getImage());
		
		
	
	}
	
	public static void main(String[] args) {
		new paint();
	}

	@Override
	public void mouseDragged(MouseEvent e) {
		
		label.setText("X= "+e.getX() + "Y= "+e.getY());
		g  =  getGraphics();
		g.setColor(color);
		g.fillOval(e.getX(), e.getY(), 7, 7);
			
		
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		label.setText("X= "+e.getX() + "Y= "+e.getY());
		
	}
	
}
