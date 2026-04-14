import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Controladores {
	private JTextField txtNum1;
	private JTextField txtNum2;
	private JTextField txtNum3;

	
	public Controladores(
		JTextField txtNum1,
		JTextField txtNum2,
		JTextField txtNum3 ) {
		
		this.txtNum1 = txtNum1;
		this.txtNum2 = txtNum2;
		this.txtNum3 = txtNum3;
	}
	
	public ActionListener soma() {
		return new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String num1 = txtNum1.getText(); 
				String num2 = txtNum2.getText();
				
				
				Float numero1 = Float.parseFloat(num1);
				Float numero2 = Float.parseFloat(num2);
				
				float result = numero1 + numero2;
				
				String res = Float.toString(result);
				
				txtNum3.setText(res);
				
			}
			
		};
	}
		public ActionListener subtrai() {
			return new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					String num1 = txtNum1.getText(); 
					String num2 = txtNum2.getText();
					

					Float numero1 = Float.parseFloat(num1);
					Float numero2 = Float.parseFloat(num2);
					
					float result = numero1 - numero2;
					
					String res = Float.toString(result);
					
					txtNum3.setText(res);
					
				}
				
			};
			
	}
		
		public ActionListener multiplica() {
			return new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					String num1 = txtNum1.getText(); 
					String num2 = txtNum2.getText();
					
					

					Float numero1 = Float.parseFloat(num1);
					Float numero2 = Float.parseFloat(num2);
					
					float result = numero1 * numero2;
					
					String res = Float.toString(result);
					
					txtNum3.setText(res);
					
				}
				
			};
			
	}
		
		public ActionListener divisao() {
			return new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					String num1 = txtNum1.getText(); 
					String num2 = txtNum2.getText();
					
					

					Float numero1 = Float.parseFloat(num1);
					Float numero2 = Float.parseFloat(num2);
					
					float result = numero1 / numero2;
					
					String res = Float.toString(result);
					
					txtNum3.setText(res);
					
				}
				
			};
			
	}
}
