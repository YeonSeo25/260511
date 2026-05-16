import javax.swing.*; //import 해주기
import java.awt.*; //화면에 보이게 하는 거

public class MyDrawPanelTest {
	public static void main(String[] args) {
		JFrame frame = new JFrame();
		MyDrawPanel panel = new MyDrawPanel();
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //함수 호출 () 괄호 안에 있는 건 변수(상수) Exit_On_Close 화면에 닫는 창 만들기
		frame.getContentPane().add(panel);
		
		frame.setSize(1000,500); //메소드 부름
		frame.setVisible(true); //무조건 불러야 함. 아니면 화면 안 나옴

	}
}

class MyDrawPanel extends JPanel { //뭔가 상속받는다? extends - 상속
	@Override
	public void paintComponent(Graphics g) {
		//System.out.println("OKOK!!"); 원래 없던 거
		Graphics2D g2d = (Graphics2D) g;
//		int n = 0;
//		n++;
		
		// 그라디언트 효과
		// 시작색
		int red = (int) (Math.random() * 255);
		int green = (int) (Math.random() * 255);
		int blue = (int) (Math.random() * 255);
		Color startColor = new Color(red, green, blue); //Color도 제공해줌
		// 종료색
		red = (int) (Math.random() * 255);
		green = (int) (Math.random() * 255);
		blue = (int) (Math.random() * 255);
		Color endColor = new Color(red, green, blue);
		// 그라디언트 효과의 원그리기
		GradientPaint gradient = new GradientPaint(70,70, startColor, 150,150, endColor);
		g2d.setPaint(gradient);
		g2d.fillOval(70,70,100,100);

		// 선 그리기
		g2d.drawLine(10,10, 100,100); //x,y 좌표 x,y 좌표
		// 선의 색 바꾸기
		g2d.setColor(Color.black);
		g2d.drawLine(10,50, 100,100);
		
		// 글씨 쓰기
		g2d.drawString("야호!", 50, 50);
		// 글씨 폰트 및 크기 바꾸기 - 폰트명은 C:\WINDOWS\Fonts 에서 찾을 수 있음
		g2d.setFont(new Font("새굴림", Font.ITALIC, 30));
		g2d.drawString("아싸!", 50, 200);
		g2d.setFont(new Font("순천향체", Font.ITALIC, 30));
		g2d.drawString("오케이!", 50, 400);

		// 이미지 그리기
		ImageIcon img = new ImageIcon("src/진달래.jpg"); //ImageIcon - 자바에 있음 src 밑에 진달래.jpg
		g2d.drawImage(img.getImage(), 200,200, 300, 300, null); 
	}
}

