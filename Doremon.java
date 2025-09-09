import java.applet.*;
import java.awt.*;

public class Doremon extends Applet
{
	public void paint(Graphics g)
	{
		g.setColor(Color.black);

		g.drawOval( 500 , 200 , 445 , 340);
		g.setColor(Color.cyan);
		g.fillOval(500 , 200 , 445 , 340 );

		g.setColor(Color.black);
		g.drawOval( 538 , 285 , 365 , 255); // Inner Face
		g.setColor(Color.white);
		g.fillOval( 538 , 285 , 365 , 255);

		g.setColor(Color.black);
		g.drawOval( 655 , 235 , 75 , 105); // Left Eye
		g.setColor(Color.white);
		g.fillOval( 655 , 235 , 75 , 105);

		g.setColor(Color.black);
		g.fillOval( 690 , 270 , 30 , 45); //Left inner eye
		g.setColor(Color.white);
		g.fillOval( 700 , 290 , 13 , 13);


		g.setColor(Color.black);
		g.drawOval( 733 , 236 , 75 , 105); // Rigth Eye
		g.setColor(Color.white);
		g.fillOval( 733 , 236 , 75 , 105);

		g.setColor(Color.black);
		g.fillOval( 745 , 270 , 30 , 45); //Left inner eye
		g.setColor(Color.white);
		g.fillOval( 750 , 290 , 13 , 13);

		g.setColor(Color.black);
		g.drawRect( 570 , 507 , 310 , 30);
		g.drawLine(727 , 383 , 727 , 415);
		g.drawLine(635 , 416 , 810 , 416); //Mouth
		g.fillArc(635 , 340 , 173 , 155 ,180 , 180);
		g.drawArc( 635 , 340 , 173 , 155 ,180 , 180);

		g.setColor(Color.yellow);
		g.fillArc(670 , 450 , 115 , 93 , 17 , 150);

		g.setColor(Color.black);
		g.drawLine( 539 , 330 , 657 , 360);
		g.drawLine( 537 , 380 , 657 , 380);
		g.drawLine( 535 , 430 , 657 , 400);

		g.drawLine( 797 , 360 , 917 , 330);
		g.drawLine( 797 , 380 , 917 , 380);
		g.drawLine( 797 , 400 , 917 , 430);

		g.setColor(Color.black);
		g.drawOval( 680  , 510  , 85 , 85);
		g.drawArc(  680 , 540 , 85 , 45 , 20  , 140);
		g.fillOval( 710 , 555 , 25 , 25);

		g.setColor(Color.black);
		g.drawOval( 430 , 680 , 90 , 90);
		g.drawOval( 1000 , 380, 90 , 90);

		//Body Left
		g.setColor(Color.black);
		g.drawLine( 535 , 515 , 570 , 515);

		int x[] = {915 , 1000 , 1050 , 875 , 855 , 735 , 710 , 685 , 555 , 560 , 515 , 460 , 535 } ;
		int y[] = {515 , 430 , 470 , 635 , 850 , 850 , 790 , 850 , 850 , 635 , 705 , 680 , 515 };
		g.setColor(Color.blue);
		g.fillPolygon(x , y , x.length);

		g.setColor( Color.red);
		g.fillRect( 570 , 507 , 310 , 30);

		g.setColor(Color.yellow);
		g.fillOval( 680  , 510  , 85 , 85);

		g.setColor(Color.black);
		g.drawOval( 680  , 510  , 85 , 85);
		g.drawArc(  680 , 540 , 85 , 45 , 20  , 140);
		g.fillOval( 710 , 555 , 25 , 25);

		g.setColor(Color.white);
		g.fillOval( 430 , 680 , 90 , 90);
		g.fillOval( 1000 , 380, 90 , 90);

		g.setColor(Color.black);
		g.drawOval( 703, 325 , 55 , 54);
		g.setColor(Color.red);
		g.fillOval( 703, 325 , 55 , 55);
		g.setColor(Color.white);
		g.fillOval(710 , 345 , 22 , 22);

		g.setColor(Color.black);
		g.drawArc( 590 , 500 , 260 , 250 ,  135 , 270); //Stomach

		g.setColor(Color.white);
		g.fillArc( 590 , 500 , 260 , 250 ,  135 , 270); //Stomach

		g.setColor(Color.white);
		g.fillArc( 630 , 550 , 180 , 175 , 180 , 180);

		g.setColor(Color.black);
		g.drawArc( 630 , 550 , 180 , 175 , 180 , 180);
		g.drawLine( 630 , 635 , 810 , 635 );

		g.setColor(Color.black);
		g.drawArc( 555, 800 , 130 , 100 , 180 , 180); //Left Leg
		g.drawArc( 735, 800 , 120 , 100 , 180 , 180); //Right Leg
	}
}