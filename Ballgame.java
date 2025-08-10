import java.awt.*;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.*;
//import java.awt.event.MouseEvent;
//import java.awt.event.MouseMotionListener;
public class Ballgame extends Frame implements MouseMotionListener
{
int circleX=200, circleY=200, circleRadius=20;
Ballgame()
{
addMouseMotionListener(this);

addWindowListener(new WindowAdapter()
{
public void windowClosing(WindowEvent e)
{
System.exit(0);
}
});

setSize(400,400);
setLayout(null);
setTitle("BALL GAME");
setVisible(true);
}

public void paint(Graphics g)
{
super.paint(g);
g.setColor(Color.RED);
g.drawOval(circleX,circleY,2*circleRadius,2*circleRadius);
g.fillOval(circleX, circleY, 2*circleRadius, 2*circleRadius);
}


public void mouseDragged(MouseEvent e)
{

}
public void mouseMoved(MouseEvent e)
{
int x= e.getX();
int y=e.getY();

if(x<circleX+circleRadius)
{
circleX++;
}
if(x>circleX+circleRadius)
{
circleX--;
}

if(y<circleX+circleRadius)
{
circleY++;
}
if(y>circleX+circleRadius)
{
circleY--;
}
repaint();
}
public static void main(String args[])
{
new Ballgame();
}
}