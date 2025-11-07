package se.liu.jorjo335;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;


/**
 * Controls the basic viwer of the calendar, including creating a JFrame and adding buttons and event handlers. 
 */
public class CalViewer{
	private Cal calendar;
	private CalComponent component;
	private CalDateHandler calDate;
	private FileHandler fileHandler = new FileHandler();
	

	public CalViewer(Cal calendar) {
		this.calendar = calendar;
		calDate = new CalDateHandler();
		component = new CalComponent(calendar, calDate);
		calDate.calculateNextDisplayDate();
	}

	public boolean isDateTaken(DateType date, int beginTime, int endTime){
		for (int i = 0; i < calendar.getAppointments().size(); i++) {
			Appointment appointment =  calendar.getAppointments().get(i);
			if(date.getDate() == appointment.getDate().getDate()){
				if(beginTime < appointment.getEndTime() && beginTime > appointment.getStartTime()
				|| endTime > appointment.getStartTime() && endTime < appointment.getEndTime()){
					return true;
				}
			}
		}
		return false; 
	}
 	

	/** 
	* Creates JFrame, all buttons and event handlers. 
	*/
	public void show() {

		JFrame frame = new JFrame("365");
		JPanel mainPanel = new JPanel();
		JPanel calPanel = new JPanel();
		JPanel buttonPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

		mainPanel.addMouseListener(new MouseAdapter() {
			@Override 
			public void mousePressed(MouseEvent e) {
				final Point mousePos = component.getMousePosition();
				if (mousePos != null) {
					final int mouseX = mousePos.x;
					final int mouseY = mousePos.y;
					System.out.println(mouseX + "   " + mouseY);
					for (int i = 0; i < calendar.getAppointments().size(); i++) {
						Appointment appointment =  calendar.getAppointments().get(i);
						if (appointment.getAppPos().contains(mousePos)){
							int reply = JOptionPane.showConfirmDialog(
								null,
								"Vill du ta bort aktiviteten?",
								"",
								JOptionPane.YES_NO_OPTION);
							if(reply == JOptionPane.YES_OPTION){
								calendar.removeAppointmentFromCalender(appointment);
								frame.repaint();
							}
						}
					}
				}
			}
		});

		JButton nextButton = new JButton("Nästa vecka");
		nextButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				if (calDate.isNextMonth()) {
					calDate.updateMonth(1);
				}
				calDate.updateDisplayWeek(1);
				calDate.calculateNextDisplayDate();
				SwingUtilities.updateComponentTreeUI(frame);
				frame.repaint();
			}
		});


		JButton prevButton = new JButton("Föregående vecka");
		prevButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ev) {
				calDate.updateDisplayWeek(-1);
				calDate.calculatePrevDisplayDate();
				SwingUtilities.updateComponentTreeUI(frame);
				frame.repaint();
			}
		});
		buttonPanel.add(prevButton);
		buttonPanel.add(nextButton);

		JButton meetingButton = new JButton("Lägg till möte");
		meetingButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent event) {
				String dateString = JOptionPane.showInputDialog(frame,
						"Skriv in datum på formen ddmmyyyy", null);
				DateType date = new DateType(dateString);


				int beginTime = Integer.parseInt(JOptionPane.showInputDialog(frame,
				"När börjar mötet? Skriv in hel timma.", null));
				int endTime = Integer.parseInt(JOptionPane.showInputDialog(frame,
				"När slutar mötet? Skriv in hel timma.", null));

				if(isDateTaken(date, beginTime, endTime)){
					JOptionPane.showMessageDialog(frame, "Den tiden är redan upptagen");
					return;
				}

				
				String subjectString = JOptionPane.showInputDialog(frame,
						"Vad handlar mötet om?", null);		
				String placeString = JOptionPane.showInputDialog(frame,
				"Var är mötetsplatsen?", null);
				
				String chairmanString = JOptionPane.showInputDialog(frame,
						"Vem är ordförande för mötet?", null);

				Appointment appointment = new Meeting(subjectString, date, beginTime, endTime, placeString, chairmanString);
				calendar.addAppointmentToCalender(appointment);
				frame.repaint();
			}
		});
		buttonPanel.add(meetingButton);

		JButton activityButton = new JButton("Lägg till aktivitet");
		activityButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent event) {
				String dateString = JOptionPane.showInputDialog(frame,
						"Skriv in datum på formen ddmmyyyy", null);
				DateType date = new DateType(dateString);
				int beginTime = Integer.parseInt(JOptionPane.showInputDialog(frame,
				"När börjar aktiviteten?", null));
				int endTime = Integer.parseInt(JOptionPane.showInputDialog(frame,
				"När slutar aktiviteten?", null));
				if(isDateTaken(date, beginTime, endTime)){
					JOptionPane.showMessageDialog(frame, "Den tiden är redan upptagen");
					return;
				}
				String subjectString = JOptionPane.showInputDialog(frame,
						"Vad är det för aktivitet?", null);
				String notesString = JOptionPane.showInputDialog(frame,
						"Finns det något annat du vill lägga till?", null);

				Appointment appointment = new Activity(subjectString, date, beginTime, endTime, notesString);
				calendar.addAppointmentToCalender(appointment);
				
				frame.repaint();
			}
		});
		buttonPanel.add(activityButton);
		
		JButton saveButton = new JButton("Spara kalender");
		saveButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				if(fileHandler.createFile(calendar.getCalName(), calendar)){
                    JOptionPane.showMessageDialog(frame, "Kalender sparad");
				}
				else{
                    JOptionPane.showMessageDialog(frame, "Kalender kunde inte sparas");
				}
			}
		});
		buttonPanel.add(saveButton);


		JButton loadButton = new JButton("Ladda in kalender");
		loadButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				JFileChooser jf = new JFileChooser();
				jf.showOpenDialog(null);
        		File f = jf.getSelectedFile();
                if(!f.exists()){
                    JOptionPane.showMessageDialog(frame, "Kalendern finns inte");
                }
                else{
                    calendar = fileHandler.readFile(f);
                    component.setCalendar(calendar);
                    frame.repaint();
                }
			}
		});
		buttonPanel.add(loadButton);

		calPanel.add(component);
		component.repaint();
		mainPanel.add(calPanel);
		mainPanel.add(buttonPanel);

		frame.add(mainPanel);
		frame.setSize(component.getPreferredSize());
		frame.pack();
		frame.setVisible(true);
	}
}
