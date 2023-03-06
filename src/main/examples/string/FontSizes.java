package string;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.GraphicsEnvironment;

public class FontSizes {

	public static void main(String[] args) {
		Font f1 = new Font("Tahoma", Font.BOLD, 9);
		Font f2 = new Font("Serif", Font.BOLD, 11);
//		Graphics g = new Graphics();
//		FontMetrics fm1 = new FontMetrics(f1);
		GraphicsEnvironment.getLocalGraphicsEnvironment().getAllFonts();
	}
}
