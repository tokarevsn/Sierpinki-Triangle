//Written by Sean Tokarev
import java.awt.*;
import javax.swing.*;
import java.util.*;
public class SierpinkiTriangle extends Canvas
{
	public double cosDegrees(int degrees)
	{
		return Math.cos(degrees * Math.PI / 180);	//Needed to find the midpoint for every triangle
	}
	public static void main(String[] args)
	{
		JFrame frame = new JFrame("Sierpinki's Triangle");
		frame.setSize(900,900);
		SierpinkiTriangle sp = new SierpinkiTriangle();
		frame.add(sp);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	public void paint(Graphics g)
	{
		drawTriangle(420,0,400,g);
	}
	public void drawTriangle(int x, int y, int side, Graphics g)
	{
		int halfSide = side / 2;
		double h = Math.sqrt(3.0)/2.0 * side;	// Triangle Height
		int[] xPoints = new int[3];
		int[] yPoints = new int[3];
		
		// Determine the verticies of the outside triangle
		xPoints[0] = x;	//Top
		yPoints[0] = y;
		xPoints[1] = x+halfSide;	// Right side
		yPoints[1] = (int)(y+h);
		xPoints[2] = x-halfSide;	// Left side
		yPoints[2] = (int)(y+h);
		// Draw the outside triangle in black
		g.setColor(Color.BLACK);
		g.fillPolygon(xPoints, yPoints, 3);	
		// Determine the verticies of the inside triangle 
		int[] xPoints2 = new int[3];
		int[] yPoints2 = new int[3];
		double a = halfSide * cosDegrees(60);
		double b = halfSide * cosDegrees(30);
		xPoints2[0] = (int)(x - a);	// Left vertex
		yPoints2[0] = (int)(y + b);
		xPoints2[1] = (int)(x + a);	// Right vertex
		yPoints2[1] = (int)(y + b);
		xPoints2[2] = x;	
		yPoints2[2] = (int)(y+h);	// Bottom vertex
		// Draw the inside triangle in white
		g.setColor(Color.WHITE);
		g.fillPolygon(xPoints2, yPoints2, 3);
		if(halfSide >= 4)	// Check the termination condition	
		{
			drawTriangle(x, y, halfSide, g);	// Top	
			drawTriangle(xPoints2[0], yPoints2[0], halfSide, g); // Left	
			drawTriangle(xPoints2[1], yPoints2[1], halfSide, g); // Right
		}
	}
}
