//20253634 정연서 10주차 과제
import javax.swing.*;
import java.awt.*;
public class NameCard {
	public static void main(String[] args) {
		JFrame frame = new JFrame();
		MyNameCardPanel panel = new MyNameCardPanel();
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
		frame.getContentPane().add(panel);
		
		frame.setSize(620,500); //창 크기 정하기
		frame.setVisible(true); //창이 보이는 코드

	}

}

class MyNameCardPanel extends JPanel { //뭔가 상속받는다? extends - 상속
	int n = 0;
	@Override
	public void paintComponent(Graphics g) {
		Graphics2D g2d = (Graphics2D) g;
		n++;
		
		g2d.drawString(" "+n, 560, 30);
		g2d.setFont(new Font("새굴림", Font.ITALIC, 25));
		g2d.drawString("Medical IT Engineering", 65, 200);
		g2d.setFont(new Font("새굴림", Font.ITALIC, 25));
		g2d.drawString("Jung Yeon Seo", 100, 250);
		
		g2d.setFont(new Font("새굴림", Font.PLAIN, 25));
		g2d.drawString("* Phone : 010-4***-7***", 35, 300);
		g2d.setFont(new Font("새굴림", Font.PLAIN, 25));
		g2d.drawString("* Email : d00000@naver.com", 35, 350);
		g2d.setFont(new Font("새굴림", Font.PLAIN, 25));
		g2d.drawString("* Address : 학성사 1관", 35, 400);
		
		
		g2d.drawLine(375, 0, 375, 500);
		// 글씨 폰트 및 크기 바꾸기 - 폰트명은 C:\WINDOWS\Fonts 에서 찾을 수 있음
		g2d.setFont(new Font("새굴림", Font.ITALIC, 30));
		
		// 이미지 그리기
		ImageIcon img1 = new ImageIcon("src/시나모롤.jpg"); //ImageIcon - 자바에 있음 src 밑에 시나모롤.jpg
		g2d.drawImage(img1.getImage(), 400,30, 150, 150, null); 
		ImageIcon img2 = new ImageIcon("src/MITE.jpg"); //ImageIcon - 자바에 있음 src 밑에 MITE.jpg
		g2d.drawImage(img2.getImage(), 200,25, 160, 140, null); 
		ImageIcon img3 = new ImageIcon("src/SCH.jpg"); //ImageIcon - 자바에 있음 src 밑에 SCH.jpg
		g2d.drawImage(img3.getImage(), 30,25, 140, 140, null); 
	}
}