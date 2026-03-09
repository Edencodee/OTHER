package ui;

import gnu.io.CommPort;
import gnu.io.CommPortIdentifier;
import gnu.io.SerialPort;
import gnu.io.SerialPortEvent;
import gnu.io.SerialPortEventListener;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.ComponentOrientation;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Deque;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TooManyListenersException;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.JToolBar;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import javax.swing.event.ChangeEvent;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.StandardChartTheme;
import org.jfree.data.xy.XYDataItem;
import org.jfree.data.xy.XYSeries;
import org.jfree.ui.ApplicationFrame;
import org.jfree.ui.RefineryUtilities;
import ui.ModbusCommand;
import ui.PosMain.LanguageType;
import ui.PosMain.SerialComn;
import ui.PosMain.SerialMeas;
import ui.PosMain.SerialComn.Device;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class PosMain extends ApplicationFrame implements ActionListener, WindowListener {
	private static final long serialVersionUID = 1L;
	public static final String EXIT_COMMAND = "EXIT";

	// UI Variables
	// --------------------------------------------------------------------
	// 1. JPanel
	private static JPanel explorerPanel; // 资源管理面板 (Explorer Panel)
	private static JPanel serialPanel; // 串口设置面板 (Serial Panel)
	private static JPanel filePanel; // 文件操作面板 (File Panel)
	private static JPanel comListPanel; // 通讯设备列表面板 (COM List Panel)
	private static JPanel selectPanel; // 从机地址选择面板
	private static JPanel comboBoxPanel; // 下拉框面板 (Combo Box Panel)
	private static JPanel flowCtrlPanel; // 流控制面板 (Flow Control Panel)
	private static JPanel measPanel; // 测量面板 (Measurement Panel)
	private static JPanel spectrumPanel; // 频谱面板 (Spectrum Panel)
	private static JPanel listenerPanel; // 监听器面板 (Listener Panel)
	private static JPanel describePanel; // 描述信息面板 (Description Panel)
	private static JPanel cmdListPanel; // 命令列表面板 (Command List Panel)
	private static JPanel infoPanel; // 信息面板 (Info Panel)
	// 2. JTabbedPane
	public static JTabbedPane cfgTabbedPane; // 配置选项卡 (Configuration Tabbed
												// Pane)
	private static JTabbedPane mainTabbedPane; // 主选项卡 (Main Tabbed Pane)
	public static JTabbedPane comTabbedPane; // 通讯选项卡 (Communication Tabbed
												// Pane)
	// 3. JTextPane
	private static JTextPane textPane; // 文本面板（Text Pane）
	private static JTextArea desTextArea; // 描述文本区 (Description Text Area)
	// 4. JComboBox
	public static JComboBox addressComboBox; // 设备地址选择
	private static JComboBox baudRateComboBox; // 波特率下拉框 (Baud Rate Combo Box)
	private static JComboBox dataBitsComboBox; // 数据位下拉框 (Data Bits Combo Box)
	private static JComboBox parityComboBox; // 校验位下拉框 (Parity Combo Box)
	private static JComboBox stopBitsComboBox; // 停止位下拉框 (Stop Bits Combo Box)
	public static JComboBox portComboBox;
	// 5. JCheckBox
	private static JCheckBox dtrCheckBox; // 数据终端就绪复选框 (DTR CheckBox)
	private static JCheckBox rtsCheckBox; // 请求发送复选框 (RTS CheckBox)
	private static JCheckBox xonCheckBox; // XON/XOFF 控制复选框 (XON CheckBox)
	// 6. JFreeChart
	private static PlotSpectrum plotSpectrum; // 频谱绘图 (Plot Spectrum)
	private static PlotScroll plotScroll; // 绘图滚动 (Plot Scroll)
	// 7. JMenu
	private static JMenu fileMenu; // 文件菜单 (File Menu)
	private static JMenu editMenu; // 编辑菜单 (Edit Menu)
	private static JMenu viewMenu; // 视图菜单 (View Menu)
	private static JMenu helpMenu; // 帮助菜单 (Help Menu)
	// 8. JMenuItem
	private static JMenuItem chooseDirMenuItem; // 选择目录菜单项 (Choose Directory
												// Menu Item)
	private static JMenuItem exportSpectrumMenuItem; // 导出频谱菜单项 (Export Spectrum
														// Menu Item)
	private static JMenuItem triPosMenuItem; // 三角测距传感器菜单项 (Triangular Position
												// Menu Item)
	private static JMenuItem parallMenuItem; // 平行激光传感器菜单项 (Parallel Menu Item)
	private static JMenuItem reflexParallMenuItem; // 反射式平行激光传感器菜单项 (Reflex
													// Parallel Menu Item)
	private static JMenuItem reflashPortMenuItem; // 刷新端口菜单项 (Refresh Port Menu
													// Item)
	private static JMenuItem exitMenuItem; // 退出菜单项 (Exit Menu Item)

	private static JMenuItem debugMenuItem; // 打开调试菜单项 (Debug Menu Item)
	private static JMenuItem getMeasResItem; // 读取测量结果菜单项 (Get Measurement
												// Result Menu Item)
	private static JMenuItem modbusGetResItem; // Modbus 读取结果菜单项 (Modbus Get
												// Result Menu Item)
	private static JMenuItem edgModItem; // 边缘模式菜单项 (Edge Mode Menu Item)
	private static JMenuItem widModItem; // 宽度模式菜单项 (Width Mode Menu Item)
	private static JMenuItem fitsItem; // 拟合菜单项 (Fits Menu Item)
	private static JMenuItem intTimeItem; // 积分时间菜单项 (Integration Time Menu
											// Item)
	private static JMenuItem offsItem; // 偏移菜单项 (Offset Menu Item)
	private static JMenuItem setZeroItem; // 设定零点菜单项 (Set Zero Menu Item)
	private static JMenuItem clrZeroItem; // 清除零点菜单项 (Clear Zero Menu Item)
	private static JMenuItem caliItem; // 校正菜单项 (Calibration Menu Item)
	private static JMenuItem resetItem; // 复位菜单项 (Reset Menu Item)

	private static JMenuItem addMathChItem; // 增加运算通道菜单项 (Add Math Channel Menu
											// Item)
	private static JMenuItem languageItem; // English语言设置菜单项 (Language Menu
											// Item)

	private static JMenuItem aboutMenuItem; // 关于菜单项 (About Menu Item)

	// 9. JLabel
	private static JLabel statusBar; // 状态栏 (Status Bar)
	public static JProgressBar progressBar; // 添加进度条
	private static JLabel addLabel; // 设备地址选择
	private static JLabel bpsLabel; // 波特率标签 (Baud Rate Label)
	private static JLabel dataBitsLabel; // 数据位标签 (Data Bits Label)
	private static JLabel parityLabel; // 校验位标签 (Parity Label)
	private static JLabel stopBitsLabel; // 停止位标签 (Stop Bits Label)
	private static JButton browseButton; // 浏览按钮 (Browse Button)

	// 10.JTextField
	private static JTextField directoryTextField; // 目录文本框 (Directory Text
													// Field)
	public static JTextField addressTextField; // 设备地址文本框

	// 11. jToolBar
	// private static JToolBar toolBar;
	// ---------------------------------------------------------------------------------

	// 12. jButton
	public static JButton comSelectButton; // 添加设备地址
	private static JButton addAddressButton; // 添加设备地址
	private static JButton refreshAddressButton;

	/*
	 * 创建静态列表 serials，用于存储 SerialComn 类型的对象 静态列表 serialMeass，用于存储 SerialMeas
	 * 类型的对象。 静态列表cmdList，用于存储 CmdClass 类型的对象。
	 */
	public static List<SerialComn> serials = new ArrayList<SerialComn>();
	private static List<SerialMeas> serialMeass = new ArrayList<SerialMeas>();
	public static List<CmdClass> cmdList = new ArrayList<CmdClass>();
	public static List<String> foundAddresses = new ArrayList<String>();
	// ModbusCmdType初始默认为kGetDist
	private static ModbusCommand.ModbusCmdType modbusCmdType = ModbusCommand.ModbusCmdType.kGetDist;

	private enum SensorType {
		kTriPos, kParalle, kReflex
	};

	private static SensorType sensor = SensorType.kTriPos;

	private static int pixels = 1536;

	private static boolean isDebug = false;
	private static boolean isGetMeas = false;
	private static boolean isModbusGetRes = false;
	
	private static String devAddress = "01";

	private static short intT = 400; // 积分时间初始为400
	private static short offs = 0; // 偏移量初始为0
	private static short fits = 2; // 拟合系数初始为2
	private static short mode = 0;
	private static int mathChCnt = 0; // 运算通道初始为0

	private static Deque<String> exportQueue = new ArrayDeque<String>();
	private static Deque<String> cmdQueue = new ArrayDeque<String>();

	public static JPanel devicePanel;

	// Language
	public enum LanguageType {
		kChinese, kEnglish
	};

	private static LanguageType language = LanguageType.kChinese;

	public PosMain(String s) {
		super(s);

		setContentPane(createContent());
		setJMenuBar(createMenuBar());
		add(createToolBar(), BorderLayout.PAGE_START);
		setMinimumSize(new Dimension(1024, 768));

		PrintStream printStream = new PrintStream(new WOutput(textPane));
		System.setOut(printStream);
		System.setErr(printStream);

		this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
	}

	/* ToolBar */
	private JToolBar createToolBar() {
		JToolBar toolBar = new JToolBar();
		toolBar.setFloatable(false);

		Dimension size = new Dimension(40, 40);

		ImageIcon icon1 = new ImageIcon(
				new ImageIcon("icon/debug.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btn1 = new JButton(icon1);
		btn1.setToolTipText("打开调试");
		btn1.setPreferredSize(size);
		toolBar.add(btn1);

		btn1.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				debugHandler();
			}
		});

		ImageIcon icon2 = new ImageIcon(
				new ImageIcon("icon/read.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btn2 = new JButton(icon2);
		btn2.setToolTipText("读取测量结果");
		btn2.setPreferredSize(size);
		toolBar.add(btn2);
		btn2.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				measureHandler();
			}
		});

		ImageIcon icon3 = new ImageIcon(
				new ImageIcon("icon/modbus.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btn3 = new JButton(icon3);
		btn3.setToolTipText("Modbus读取测量结果");
		btn3.setPreferredSize(size);
		toolBar.add(btn3);
		btn3.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				modbusHandler();
			}
		});

		toolBar.addSeparator();

		ImageIcon icon4 = new ImageIcon(
				new ImageIcon("icon/edge.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btn4 = new JButton(icon4);
		btn4.setToolTipText("边缘模式");
		btn4.setPreferredSize(size);
		toolBar.add(btn4);
		btn4.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				edgHandler();
			}
		});

		ImageIcon icon5 = new ImageIcon(
				new ImageIcon("icon/width.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btn5 = new JButton(icon5);
		btn5.setToolTipText("宽度模式");
		btn5.setPreferredSize(size);
		toolBar.add(btn5);
		btn5.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				widHandler();
			}
		});

		toolBar.addSeparator();

		ImageIcon icon6 = new ImageIcon(
				new ImageIcon("icon/set-zero.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btn6 = new JButton(icon6);
		btn6.setToolTipText("设置零点");
		btn6.setPreferredSize(size);
		toolBar.add(btn6);
		btn6.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				setZeroHandler();
			}
		});

		ImageIcon icon7 = new ImageIcon(
				new ImageIcon("icon/clr-zero.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btn7 = new JButton(icon7);
		btn7.setToolTipText("清除零点");
		btn7.setPreferredSize(size);
		toolBar.add(btn7);
		btn7.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				clrZeroHandler();
			}
		});

		toolBar.addSeparator();

		ImageIcon icon8 = new ImageIcon(
				new ImageIcon("icon/fits.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btn8 = new JButton(icon8);
		btn8.setToolTipText("设置拟合次数");
		btn8.setPreferredSize(size);
		toolBar.add(btn8);
		btn8.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				setFitsHandler();
			}
		});

		ImageIcon icon9 = new ImageIcon(
				new ImageIcon("icon/intT.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btn9 = new JButton(icon9);
		btn9.setToolTipText("设置积分时间");
		btn9.setPreferredSize(size);
		toolBar.add(btn9);
		btn9.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				setIntTHandler();
			}
		});

		ImageIcon iconA = new ImageIcon(
				new ImageIcon("icon/offset.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btnA = new JButton(iconA);
		btnA.setToolTipText("设置偏移");
		btnA.setPreferredSize(size);
		toolBar.add(btnA);
		btnA.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				setOffsHandler();
			}
		});

		toolBar.addSeparator();

		ImageIcon iconB = new ImageIcon(
				new ImageIcon("icon/cali.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btnB = new JButton(iconB);
		btnB.setToolTipText("校正");
		btnB.setPreferredSize(size);
		toolBar.add(btnB);
		btnB.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				caliHandler();
			}
		});

		ImageIcon iconC = new ImageIcon(
				new ImageIcon("icon/reset.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btnC = new JButton(iconC);
		btnC.setToolTipText("复位");
		btnC.setPreferredSize(size);
		toolBar.add(btnC);
		btnC.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				resetHandler();
			}
		});

		toolBar.addSeparator();

		ImageIcon iconD = new ImageIcon(
				new ImageIcon("icon/math.png").getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		JButton btnD = new JButton(iconD);
		btnD.setToolTipText("增加运算通道");
		btnD.setPreferredSize(size);
		toolBar.add(btnD);
		btnD.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				mathHandler();
			}
		});

		return toolBar;
	}

	/* ContentPane */
	private JComponent createContent() {
		/* 1. product image */

		/* 2. explore panel add product image */

		/* 3. com list & device pane add to scroll panel */
		comListPanel = new JPanel();
		comListPanel.setLayout(new BoxLayout(comListPanel, BoxLayout.Y_AXIS));
		comListPanel.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
		JScrollPane jscrollpane1 = new JScrollPane(comListPanel, 20, 31);
		jscrollpane1.getVerticalScrollBar().setUnitIncrement(20);

		devicePanel = new JPanel();
		devicePanel.setLayout(new BoxLayout(devicePanel, BoxLayout.Y_AXIS));
		devicePanel.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));

		/* Device address selection 设备地址选择 */
		selectPanel = new JPanel(new GridLayout(3, 2));
		Border border = BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1);
		selectPanel.setBorder(border);
		addressTextField = new JTextField(8);
		comSelectButton = new JButton(language == LanguageType.kEnglish ? "Add Device Addresses：" : "自动获取设备地址");
		addAddressButton = new JButton(language == LanguageType.kEnglish ? "Add Device Addresses：" : "添加设备地址 :");
		refreshAddressButton = new JButton(language == LanguageType.kEnglish ? "Refresh Addresses List：" : " 刷新地址列表 ");
		portComboBox = new JComboBox();
		addressComboBox = new JComboBox();
		comSelectButton.setPreferredSize(new Dimension(100, 25));
		addressComboBox.setPreferredSize(new Dimension(100, 25));
		selectPanel.add(comSelectButton);
		selectPanel.add(portComboBox);
		selectPanel.add(addAddressButton);
		selectPanel.add(addressTextField);
		selectPanel.add(refreshAddressButton);
		selectPanel.add(addressComboBox);

		portComboBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.out.println("Selected:" + (String) portComboBox.getSelectedItem());
			}
		});

		addressComboBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (addressComboBox.getItemCount() == 0) {
					// JOptionPane.showMessageDialog(null, "下拉列表为空，无法处理！", "警告",JOptionPane.WARNING_MESSAGE);
					return;
				}
				// 获取选择的地址
				String selectedItem = (String) addressComboBox.getSelectedItem();
				if (selectedItem != null) {
					// JOptionPane.showMessageDialog(null, "您选择的项是：" +selectedItem);
					ScanDevice.addressSelection();
				}

			}
		});

		comSelectButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// 获取设备地址
				String selectedAddress = (String) addressComboBox.getSelectedItem();
				String portName = (String) portComboBox.getSelectedItem();
				SerialPort serialPort = SerialComn.getSerialPortByName(portName);
				ScanDevice.autoScanDevices(serialPort);
				comSelectButton.setText("正在获取设备...");
				// PosMain.progressBar.setString("正在获取设备...");
			}
		});

		addAddressButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// 获取设备地址
				String selectedAddress = (String) addressComboBox.getSelectedItem();
				String portName = (String) portComboBox.getSelectedItem();
				SerialPort serialPort = SerialComn.getSerialPortByName(portName);
				ScanDevice.addDevice(serialPort);
			}
		});

		refreshAddressButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// addAddressButton.setText(language == LanguageType.kEnglish ? "Refresh Address" : "刷新设备地址");
				// 处理获取设备地址的逻辑
				String portName = (String) portComboBox.getSelectedItem();
				SerialPort serialPort = SerialComn.getSerialPortByName(portName);
				ScanDevice.refreshAddressList(serialPort);
				ScanDevice.refreshDevices();
				System.out.println("Device Address List has updated! ");
			}
		});


		/* 4. serial communicate setting */
		bpsLabel = new JLabel(language == LanguageType.kEnglish ? "Baud rate:" : "波特率：");
		String[] bpsStrs = { "9600", "38400", "57600", "115200", "256000", "500000" };
		baudRateComboBox = new JComboBox(bpsStrs);
		baudRateComboBox.setSize(100, 5);
		baudRateComboBox.setSelectedIndex(3);
		dataBitsLabel = new JLabel(language == LanguageType.kEnglish ? "Data bits:" : "数据位：");
		String[] dataBitStrs = { "5", "6", "7", "8" };
		dataBitsComboBox = new JComboBox(dataBitStrs);
		dataBitsComboBox.setSelectedIndex(3);
		parityLabel = new JLabel(language == LanguageType.kEnglish ? "Parity:" : "校验位：");
		String[] parityStrs = { "None", "Old", "Even", "Mark", "Space" };
		parityComboBox = new JComboBox(parityStrs);
		parityComboBox.setSelectedIndex(0);
		stopBitsLabel = new JLabel(language == LanguageType.kEnglish ? "Stop bits:" : "停止位：");
		String[] stopBitsStrs = { "1", "1.5", "2" };
		stopBitsComboBox = new JComboBox(stopBitsStrs);
		stopBitsComboBox.setSelectedIndex(0);
		comboBoxPanel = new JPanel(new GridLayout(4, 2));
		comboBoxPanel.add(bpsLabel);
		comboBoxPanel.add(baudRateComboBox);
		comboBoxPanel.add(dataBitsLabel);
		comboBoxPanel.add(dataBitsComboBox);
		comboBoxPanel.add(parityLabel);
		comboBoxPanel.add(parityComboBox);
		comboBoxPanel.add(stopBitsLabel);
		comboBoxPanel.add(stopBitsComboBox);

		/* 5. serial flow control */
		dtrCheckBox = new JCheckBox("DTR/DSR");
		rtsCheckBox = new JCheckBox("RTS/CTS");
		xonCheckBox = new JCheckBox("XON/XOFF");
		flowCtrlPanel = new JPanel(new GridLayout(4, 1));
		flowCtrlPanel.add(dtrCheckBox);
		flowCtrlPanel.add(rtsCheckBox);
		flowCtrlPanel.add(xonCheckBox);

		/* 6. serial setting & flow control add to setting panel */
		JPanel settingPanel = new JPanel();
		settingPanel.setLayout(new BoxLayout(settingPanel, BoxLayout.X_AXIS));
		settingPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 4, 1));
		settingPanel.add(comboBoxPanel);
		settingPanel.add(Box.createHorizontalStrut(5));
		settingPanel.add(flowCtrlPanel);
		settingPanel.setSize(320, 120);

		/* 7. left bottom split pane in serial tab */
		final JSplitPane panelBtm = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
		// panelBtm.setBottomComponent(selectPanel);
		panelBtm.setBottomComponent(settingPanel);
		panelBtm.setTopComponent(jscrollpane1);
		panelBtm.setEnabled(false);
		panelBtm.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				try {
					panelBtm.setDividerLocation(panelBtm.getHeight() - 150);
				} catch (IllegalArgumentException e1) {
				}
			}
		});

		final JSplitPane panelLeftBtm = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
		// 修改此处布局
		panelLeftBtm.setBottomComponent(selectPanel);
		panelLeftBtm.setTopComponent(panelBtm);
		// panelLeftBtm.setBottomComponent(settingPanel);
		// panelLeftBtm.setTopComponent(panelBtm);
		panelLeftBtm.setEnabled(false);
		panelLeftBtm.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				try {
					panelLeftBtm.setDividerLocation(panelLeftBtm.getHeight() - 120);
				} catch (IllegalArgumentException e1) {
				}
			}
		});

		/* 8. serial tab */
		serialPanel = new JPanel(new BorderLayout());
		serialPanel.setBorder(BorderFactory.createEmptyBorder(5, 1, 5, 1));
		serialPanel.setPreferredSize(new Dimension(285, 400));
		serialPanel.add(panelLeftBtm);

		/* 9. file tab */
		filePanel = new JPanel(/* new BorderLayout() */);
		filePanel.setLayout(new BoxLayout(filePanel, BoxLayout.Y_AXIS));
		filePanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
		filePanel.setPreferredSize(new Dimension(285, 400));
		browseButton = new JButton(language == LanguageType.kEnglish ? "Working directory" : "工作目录");
		browseButton.setAlignmentX(JPanel.CENTER_ALIGNMENT);
		browseButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				browseDirectory();
			}
		});
		directoryTextField = new JTextField();
		Dimension size2 = new Dimension(280, 40);
		directoryTextField.setMaximumSize(size2);
		directoryTextField.setMinimumSize(size2);
		directoryTextField.setPreferredSize(size2);
		// directoryTextField.setEditable(false);
		directoryTextField.setFont(new Font("Arial", Font.BOLD, 12));
		directoryTextField.setAlignmentX(JPanel.CENTER_ALIGNMENT);

		// filePanel.add(directoryLabel);
		filePanel.add(browseButton);
		filePanel.add(directoryTextField);

		/* 10. add serial & file tab into configure pane */
		cfgTabbedPane = new JTabbedPane();
		cfgTabbedPane.add(language == LanguageType.kEnglish ? "Serial" : "串口", serialPanel);
		cfgTabbedPane.add("设备", devicePanel);
		cfgTabbedPane.add(language == LanguageType.kEnglish ? "Working Directory" : "工作目录", filePanel);

		/* 11. add explore and configure pane into left pane */
		final JSplitPane panelLeft = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
		panelLeft.setBottomComponent(cfgTabbedPane);
		// explorerPanel已删，需要做出修改
		// panelLeft.setTopComponent(explorerPanel);
		panelLeft.setEnabled(false);
		panelLeft.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				try {
					panelLeft.setDividerLocation(
							panelLeft.getHeight() - ((panelLeft.getHeight() - 160) / (int) 30) * 30);
				} catch (IllegalArgumentException e1) {
				}
			}
		});

		/* 12. spectrum tab */
		// plotSpectrum = new PlotSpectrum(language == LanguageType.kEnglish?:"Spectrum": "波谱");
		plotSpectrum = new PlotSpectrum("Spectrum");
		plotSpectrum.setDomainAxis(0.0001, 1535.9999);// 设置频谱图的域轴（X 轴）范围，最小值为0.0001，最大值为1535.9999。
		spectrumPanel = plotSpectrum.createPanel();
		spectrumPanel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
		spectrumPanel.setPreferredSize(new Dimension(800, 400));

		/* 13. measPanel tab */
		// plotScroll = new PlotScroll(language == LanguageType.kEnglish?: "Measure" :"测量");
		plotScroll = new PlotScroll("Measure");
		plotScroll.setRangeAxis(-5000, 5000);
		measPanel = plotScroll.createPanel();
		measPanel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
		measPanel.setPreferredSize(new Dimension(800, 400));

		/* 14. com panels */
		// com1Panel = new JPanel(new BorderLayout());
		// com1Panel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
		// com1Panel.setPreferredSize(new Dimension(450, 392));
		// ...

		// com2Panel = new JPanel(new BorderLayout());
		// ...

		/* 15. add all com panels into com tab */
		comTabbedPane = new JTabbedPane();
		// comTabbedPane.add("com1", com1Panel);
		// comTabbedPane.add("com2", com2Panel);
		comTabbedPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
		comTabbedPane.setTabPlacement(JTabbedPane.BOTTOM);
		comTabbedPane.setMinimumSize(new Dimension(200, 392));
		comTabbedPane.addChangeListener(new ChangeListener(){
			@Override
		    public void stateChanged(ChangeEvent e) {
				 int selectedIndex = comTabbedPane.getSelectedIndex(); 
				 if (selectedIndex != -1) {
			            String title = comTabbedPane.getTitleAt(selectedIndex); 
			            
			            if(title.contains("Device")){
			            	String[] parts = title.split(" ");
			            	if (parts.length > 1) {
							    String deviceAddress = parts[1];
							    devAddress = deviceAddress;
							    ScanDevice.updateModbusCmd(deviceAddress);
							}
			            }else if(title.contains("COM")){
			            	ScanDevice.updateModbusCmd("01");
			            }
			            
			            
			        } 
			}
		});
		
		
		@SuppressWarnings("unchecked")
		Enumeration<CommPortIdentifier> portIdentifiers = CommPortIdentifier.getPortIdentifiers();
		while (portIdentifiers.hasMoreElements()) {
			CommPortIdentifier portIdentifier = portIdentifiers.nextElement();
			if (portIdentifier.getPortType() == CommPortIdentifier.PORT_SERIAL) {

				// System.out.println("Found serial port: " +
				// portIdentifier.getName());
				String port = portIdentifier.getName();
				SerialComn serial = new SerialComn(port);
				comListPanel.add(serial);
				serials.add(serial);

			}
		}

		/* 16. cmd list panel add to scroll pane */
		cmdListPanel = new JPanel(new GridLayout(ModbusCommand.cmdNameCn.length, 1));
		// cmdListPanel.setBorder(BorderFactory.createEmptyBorder(2, 20, 2, 2));
		for (int i = 0; i < ModbusCommand.cmdNameCn.length; i++) {
			CmdClass cmd = new CmdClass(ModbusCommand.modbusCmd[i],
					language == LanguageType.kEnglish ? ModbusCommand.cmdName[i] : ModbusCommand.cmdNameCn[i], i);
			cmdListPanel.add(cmd);
			cmdList.add(cmd);
		}
		JScrollPane jscrollpane2 = new JScrollPane(cmdListPanel, 20, 31);
		jscrollpane2.getVerticalScrollBar().setUnitIncrement(20);
		// jscrollpane2.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

		/* Editing */
		/* 16.1. add com tab & cmd list panel into serial tab */
		final JSplitPane splitPanelh1 = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
		splitPanelh1.setLeftComponent(comTabbedPane);
		splitPanelh1.setRightComponent(jscrollpane2);
		splitPanelh1.setPreferredSize(new Dimension(800, 400));
		// 监听面板大小变化事件
		splitPanelh1.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				try {
					splitPanelh1.setDividerLocation(splitPanelh1.getWidth() - 400);
				} catch (IllegalArgumentException e1) {
				}
			}
		});

		/* 17. mathPanel */
		listenerPanel = new JPanel(new GridLayout(0, 2));
		// listenerPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0,
		// 0));

		JScrollPane jscrollpane3 = new JScrollPane(listenerPanel, 20, 31);
		jscrollpane3.getVerticalScrollBar().setUnitIncrement(20);
		jscrollpane3.setPreferredSize(new Dimension(800, 400));

		// desTextPane = new JTextPane();
		// desTextPane.setEditable(false);
		desTextArea = new JTextArea();
		desTextArea.setLineWrap(true);
		desTextArea.setWrapStyleWord(true);
		// JScrollPane jscrollpane4 = new JScrollPane(desTextPane, 20, 31);
		JScrollPane jscrollpane4 = new JScrollPane(desTextArea, 20, 31);
		jscrollpane4.getVerticalScrollBar().setUnitIncrement(20);
		describePanel = new JPanel(new BorderLayout());
		describePanel.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
		describePanel.setPreferredSize(new Dimension(200, 400));
		describePanel.add(jscrollpane4);

		final JSplitPane splitPanelh2 = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
		splitPanelh2.setLeftComponent(jscrollpane3);
		splitPanelh2.setRightComponent(describePanel);
		splitPanelh2.setPreferredSize(new Dimension(800, 400));
		splitPanelh2.setEnabled(false);
		splitPanelh2.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				try {
					splitPanelh2.setDividerLocation(splitPanelh2.getWidth() - 200);
					int col = (splitPanelh2.getWidth() - 200) / 250;
					((GridLayout) listenerPanel.getLayout()).setColumns(col);
				} catch (IllegalArgumentException e1) {
					System.out.println("IllegalArgumentException");
				}
			}
		});

		/* 18. add search, spectrums, serial & math tab into measure pane */
		mainTabbedPane = new JTabbedPane();
		mainTabbedPane.add(language == LanguageType.kEnglish ? "Measure" : "测量", measPanel);
		mainTabbedPane.add(language == LanguageType.kEnglish ? "Spectrums" : "波谱", spectrumPanel);
		mainTabbedPane.add(language == LanguageType.kEnglish ? "Serial" : "串口", splitPanelh1);
		mainTabbedPane.add(language == LanguageType.kEnglish ? "Listener" : "监听", splitPanelh2);

		/* 19. info scroll pane */
		textPane = new JTextPane();
		textPane.setEditable(false);
		JScrollPane jscrollpane = new JScrollPane(textPane, 20, 31);
		jscrollpane.getVerticalScrollBar().setUnitIncrement(20);
		infoPanel = new JPanel(new BorderLayout());
		infoPanel.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));
		infoPanel.setPreferredSize(new Dimension(800, 150));
		infoPanel.add(jscrollpane);

		/* 20. add measure & info pane into right pane */
		final JSplitPane panelRight = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
		panelRight.setTopComponent(mainTabbedPane);
		panelRight.setBottomComponent(infoPanel);
		panelRight.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				try {
					panelRight.setDividerLocation(panelRight.getHeight() - 150);
				} catch (IllegalArgumentException e1) {
				}
			}
		});

		/* 21. add left & right pane into split pane */
		final JSplitPane splitPaneh = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
		splitPaneh.setLeftComponent(panelLeft);
		splitPaneh.setRightComponent(panelRight);
		// splitPaneh.setEnabled(false);

		/* 22. status bar */
		// 进度条
		JPanel statusPanel = new JPanel();
		statusPanel.setLayout(new BorderLayout()); 
		progressBar = new JProgressBar(0, 10); //最多扫描n个地址
		progressBar.setStringPainted(true);
		progressBar.setPreferredSize(new Dimension(400, 30));
		statusPanel.add(progressBar, BorderLayout.CENTER);

		/* 23. add status & split pane into panel */
		JPanel jpanel = new JPanel(new BorderLayout());
		jpanel.add(splitPaneh);
		jpanel.add(statusPanel, BorderLayout.SOUTH);

		return jpanel;
	}

	/* MenuBar */
	private JMenuBar createMenuBar() {
		JMenuBar jmenubar = new JMenuBar();

		// File menu
		fileMenu = new JMenu(language == LanguageType.kEnglish ? "File" : "文件", false);
		fileMenu.setMnemonic('F');

		chooseDirMenuItem = new JMenuItem(language == LanguageType.kEnglish ? "Choose working directory" : "选择工作目录",
				'C');
		chooseDirMenuItem.setActionCommand("CHOOSE");
		chooseDirMenuItem.addActionListener(this);
		fileMenu.add(chooseDirMenuItem);

		exportSpectrumMenuItem = new JMenuItem(language == LanguageType.kEnglish ? "Export spectrum" : "导出波谱图", 'E');
		exportSpectrumMenuItem.setActionCommand("EXPORT");
		exportSpectrumMenuItem.addActionListener(this);
		fileMenu.add(exportSpectrumMenuItem);

		fileMenu.addSeparator();

		// Sensors
		triPosMenuItem = new JMenuItem(language == LanguageType.kEnglish ? "Tri-Pos sensor" : "三角测距传感器", 'T');
		triPosMenuItem.setActionCommand("TRI");
		triPosMenuItem.addActionListener(this);
		fileMenu.add(triPosMenuItem);

		parallMenuItem = new JMenuItem(language == LanguageType.kEnglish ? "Parallel sensor" : "平行激光传感器", 'P');
		parallMenuItem.setActionCommand("PARALL");
		parallMenuItem.addActionListener(this);
		fileMenu.add(parallMenuItem);

		reflexParallMenuItem = new JMenuItem(
				language == LanguageType.kEnglish ? "Reflex parallel sensor" : "反射式平行激光传感器", 'R');
		reflexParallMenuItem.setActionCommand("REFLEX");
		reflexParallMenuItem.addActionListener(this);
		fileMenu.add(reflexParallMenuItem);

		fileMenu.addSeparator();

		// Reflashport
		reflashPortMenuItem = new JMenuItem(language == LanguageType.kEnglish ? "Reflash port" : "刷新串口", 'f');
		reflashPortMenuItem.setActionCommand("REFLASH");
		reflashPortMenuItem.addActionListener(this);
		fileMenu.add(reflashPortMenuItem);

		// exit
		exitMenuItem = new JMenuItem(language == LanguageType.kEnglish ? "Exit" : "退出", 'x');
		exitMenuItem.setActionCommand("EXIT");
		exitMenuItem.addActionListener(this);
		fileMenu.add(exitMenuItem);

		jmenubar.add(fileMenu);

		// Edit menu
		editMenu = new JMenu(language == LanguageType.kEnglish ? "Edit" : "编缉", false);
		editMenu.setMnemonic('E');

		debugMenuItem = new JMenuItem(language == LanguageType.kEnglish ? "Turn on debug" : "打开调试", 'u');
		debugMenuItem.setActionCommand("DEBUG");
		debugMenuItem.addActionListener(this);
		editMenu.add(debugMenuItem);

		getMeasResItem = new JMenuItem(language == LanguageType.kEnglish ? "Get measure result" : "读取测量结果", 'm');
		getMeasResItem.setActionCommand("MEAS");
		getMeasResItem.addActionListener(this);
		editMenu.add(getMeasResItem);

		modbusGetResItem = new JMenuItem(language == LanguageType.kEnglish ? "Modbus get result" : "Modbus读取测量结果", 'l');
		modbusGetResItem.setActionCommand("MODBUS");
		modbusGetResItem.addActionListener(this);
		editMenu.add(modbusGetResItem);

		editMenu.addSeparator();

		edgModItem = new JMenuItem(language == LanguageType.kEnglish ? "Set edge mode" : "边缘模式", 'd');
		edgModItem.setActionCommand("EDG");
		edgModItem.addActionListener(this);
		edgModItem.setEnabled(false);
		editMenu.add(edgModItem);

		widModItem = new JMenuItem(language == LanguageType.kEnglish ? "Set width mode" : "宽度模式", 'w');
		widModItem.setActionCommand("WID");
		widModItem.addActionListener(this);
		widModItem.setEnabled(false);
		editMenu.add(widModItem);

		editMenu.addSeparator();

		setZeroItem = new JMenuItem(language == LanguageType.kEnglish ? "Set zero" : "设置零点", 'z');
		setZeroItem.setActionCommand("SET_ZERO");
		setZeroItem.addActionListener(this);
		editMenu.add(setZeroItem);

		clrZeroItem = new JMenuItem(language == LanguageType.kEnglish ? "Clr zero" : "清除零点", 'o');
		clrZeroItem.setActionCommand("CLR_ZERO");
		clrZeroItem.addActionListener(this);
		editMenu.add(clrZeroItem);

		editMenu.addSeparator();

		fitsItem = new JMenuItem(language == LanguageType.kEnglish ? "Set fit times" : "设置拟合次数", 's');
		fitsItem.setActionCommand("SET_FITS");
		fitsItem.addActionListener(this);
		fitsItem.setEnabled(false);
		editMenu.add(fitsItem);

		intTimeItem = new JMenuItem(language == LanguageType.kEnglish ? "Set integrate time" : "设置积分时间", 'g');
		intTimeItem.setActionCommand("SET_INT_T");
		intTimeItem.addActionListener(this);
		intTimeItem.setEnabled(false);
		editMenu.add(intTimeItem);

		offsItem = new JMenuItem(language == LanguageType.kEnglish ? "Set offset" : "设置偏移", 'f');
		offsItem.setActionCommand("SET_OFFS");
		offsItem.addActionListener(this);
		offsItem.setEnabled(false);
		editMenu.add(offsItem);

		editMenu.addSeparator();

		caliItem = new JMenuItem(language == LanguageType.kEnglish ? "Calibrate" : "校正", 'b');
		caliItem.setActionCommand("CALI");
		caliItem.addActionListener(this);
		editMenu.add(caliItem);

		resetItem = new JMenuItem(language == LanguageType.kEnglish ? "Reset" : "复位", 'R');
		resetItem.setActionCommand("RESET");
		resetItem.addActionListener(this);
		editMenu.add(resetItem);

		jmenubar.add(editMenu);

		// View Menu
		viewMenu = new JMenu(language == LanguageType.kEnglish ? "View" : "视图", false);
		viewMenu.setMnemonic('V');

		addMathChItem = new JMenuItem(language == LanguageType.kEnglish ? "Add math channel" : "增加运算通道", 'h');
		addMathChItem.setActionCommand("MATH");
		addMathChItem.addActionListener(this);
		viewMenu.add(addMathChItem);

		languageItem = new JMenuItem(language == LanguageType.kEnglish ? "简体中文" : "English", 'g');
		languageItem.setActionCommand("LANG");
		languageItem.addActionListener(this);
		viewMenu.add(languageItem);

		jmenubar.add(viewMenu);

		// Help Menu
		helpMenu = new JMenu(language == LanguageType.kEnglish ? "Help" : "帮助", false);
		helpMenu.setMnemonic('H');

		aboutMenuItem = new JMenuItem(language == LanguageType.kEnglish ? "About" : "关于", 'A');
		aboutMenuItem.setActionCommand("ABOUT");
		aboutMenuItem.addActionListener(this);
		helpMenu.add(aboutMenuItem);

		jmenubar.add(helpMenu);

		return jmenubar;
	}

	// Quit the system
	private void sysQuit() {
		int response = JOptionPane.showConfirmDialog(this, "Are you sure to close the application?", "Confirm Close",
				JOptionPane.YES_NO_OPTION);

		if (response == JOptionPane.YES_OPTION) {
			try {
				for (SerialComn serial : serials) {
					serial.close();
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			System.exit(0);
		}
	}

	@Override
	public void windowClosing(WindowEvent e) {
		sysQuit();
	}

	private void browseDirectory() {
		JFileChooser fileChooser = new JFileChooser();
		fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);// 设置文件选择模式为仅允许选择目录
		fileChooser.setDialogTitle("Choose working directory");// 标题

		int userSelection = fileChooser.showOpenDialog(null);
		if (userSelection == JFileChooser.APPROVE_OPTION) {
			File selectedDirectory = fileChooser.getSelectedFile();
			// System.out.println("Directory " +
			// selectedDirectory.getAbsolutePath());
			directoryTextField.setText(selectedDirectory.getAbsolutePath());
		}

		cfgTabbedPane.setSelectedIndex(1);
	}

	/* event handling */
	private void debugHandler() {
		if ((debugMenuItem.getText() == "Turn on debug") || (debugMenuItem.getText() == "打开调试")) {
			debugMenuItem.setText(language == LanguageType.kEnglish ? "Turn off debug" : "关闭调试");
			isDebug = true;
			mainTabbedPane.setSelectedIndex(1);
			getMeasResItem.setEnabled(false);
			modbusGetResItem.setEnabled(false);
		} else {
			debugMenuItem.setText(language == LanguageType.kEnglish ? "Turn on debug" : "打开调试");
			isDebug = false;
			getMeasResItem.setEnabled(true);
			modbusGetResItem.setEnabled(true);
		}
	}

	private void measureHandler() {
		if ((getMeasResItem.getText() == "Get measure result") || (getMeasResItem.getText() == "读取测量结果")) {
			getMeasResItem.setText(language == LanguageType.kEnglish ? "Stop getting result" : "停止读取");
			isGetMeas = true;
			mainTabbedPane.setSelectedIndex(0);
			debugMenuItem.setEnabled(false);
			modbusGetResItem.setEnabled(false);
		} else {
			getMeasResItem.setText(language == LanguageType.kEnglish ? "Get measure result" : "读取测量结果");
			isGetMeas = false;
			debugMenuItem.setEnabled(true);
			modbusGetResItem.setEnabled(true);
		}
	}

	private void modbusHandler() {
		if ((modbusGetResItem.getText() == "Modbus get result") || (modbusGetResItem.getText() == "Modbus读取测量结果")) {
			modbusGetResItem.setText(language == LanguageType.kEnglish ? "Stop modbus getting" : "停止Modbus读取");
			isModbusGetRes = true;
			mainTabbedPane.setSelectedIndex(0);
			getMeasResItem.setEnabled(false);
			debugMenuItem.setEnabled(false);
		} else {
			modbusGetResItem.setText(language == LanguageType.kEnglish ? "Modbus get result" : "Modbus读取测量结果");
			isModbusGetRes = false;
			getMeasResItem.setEnabled(true);
			debugMenuItem.setEnabled(true);
		}
	}

	private void edgHandler() {
		for (SerialComn serial : serials) {
			if (serial.selectCheckBox.isSelected()) {
				serial.setMod = 0;
			}
		}
	}

	private void widHandler() {
		for (SerialComn serial : serials) {
			if (serial.selectCheckBox.isSelected()) {
				serial.setMod = 1;
			}
		}
	}

	private void setZeroHandler() {
		for (SerialComn serial : serials) {
			if (serial.selectCheckBox.isSelected()) {
				serial.setZero = 1;
			}
		}
	}

	private void clrZeroHandler() {
		for (SerialComn serial : serials) {
			if (serial.selectCheckBox.isSelected()) {
				serial.setZero = 0;
			}
		}
	}

	private void setFitsHandler() {
		String str = JOptionPane.showInputDialog(language == LanguageType.kEnglish ? "Input fit times" : "输入拟合次数",
				fits);
		if (str != null) {
			try {
				fits = Short.parseShort(str);
				for (SerialComn serial : serials) {
					if (serial.selectCheckBox.isSelected()) {
						serial.setFits = 0;
					}
				}
			} catch (NumberFormatException e) {
				if (language == LanguageType.kEnglish) {
					JOptionPane.showMessageDialog(null, "Input error", "Error", JOptionPane.ERROR_MESSAGE);
				} else {
					JOptionPane.showMessageDialog(null, "输入错误", "错误", JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}

	private void setIntTHandler() {
		String str = JOptionPane.showInputDialog(language == LanguageType.kEnglish ? "Input integrate time" : "输入积分时间",
				intT);
		if (str != null) {
			try {
				intT = Short.parseShort(str);
				for (SerialComn serial : serials) {
					if (serial.selectCheckBox.isSelected()) {
						serial.setIntT = 0;
					}
				}
			} catch (NumberFormatException e) {
				if (language == LanguageType.kEnglish) {
					JOptionPane.showMessageDialog(null, "Input error", "Error", JOptionPane.ERROR_MESSAGE);
				} else {
					JOptionPane.showMessageDialog(null, "输入错误", "错误", JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}

	private void setOffsHandler() {
		String str = JOptionPane.showInputDialog(language == LanguageType.kEnglish ? "Input offs" : "输入偏移量", offs);
		if (str != null) {
			try {
				offs = Short.parseShort(str);
				for (SerialComn serial : serials) {
					if (serial.selectCheckBox.isSelected()) {
						serial.setOfs = 0;
					}
				}
			} catch (NumberFormatException e) {
				if (language == LanguageType.kEnglish) {
					JOptionPane.showMessageDialog(null, "Input error", "Error", JOptionPane.ERROR_MESSAGE);
				} else {
					JOptionPane.showMessageDialog(null, "输入错误", "错误", JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}

	private void caliHandler() {
		for (SerialComn serial : serials) {
			if (serial.selectCheckBox.isSelected()) {
				serial.adjust = 0;
			}
		}
	}

	private void resetHandler() {
		for (SerialComn serial : serials) {
			if (serial.selectCheckBox.isSelected()) {
				serial.reset = 0;
			}
		}
	}

	private void mathHandler() {
		mainTabbedPane.setSelectedIndex(3);
		String str = JOptionPane.showInputDialog(language == LanguageType.kEnglish ? "Input formula" : "输入公式",
				"COM?+COM?");
		if (str == null) {
			return;
		}
		if (str.contains("+")) {
			String[] strs = str.split("\\+");
			if (strs.length < 2) {
				if (language == LanguageType.kEnglish) {
					JOptionPane.showMessageDialog(null, "Input error, not COMx+COMX", "Error",
							JOptionPane.ERROR_MESSAGE);
				} else {
					JOptionPane.showMessageDialog(null, "输入错误, 非COMx-COMX", "错误", JOptionPane.ERROR_MESSAGE);
				}
			} else {
				boolean isFound0 = false, isFound1 = false;
				JTextField tf0 = null, tf1 = null;
				for (SerialComn serial : serials) {
					if (!isFound0 && serial.portName.equalsIgnoreCase(strs[0])) {
						isFound0 = true;
						tf0 = serial.listener.result;
					}
					if (!isFound1 && serial.portName.equalsIgnoreCase(strs[1])) {
						isFound1 = true;
						tf1 = serial.listener.result;
					}
					if (isFound0 && isFound1) {
						break;
					}
				}
				if (!isFound0 || !isFound1) {
					if (language == LanguageType.kEnglish) {
						JOptionPane.showMessageDialog(null, "Input error, COMx not found", "Error",
								JOptionPane.ERROR_MESSAGE);
					} else {
						JOptionPane.showMessageDialog(null, "输入错误, 没发现 COMx", "错误", JOptionPane.ERROR_MESSAGE);
					}
				} else {
					desTextArea.append("MATH" + mathChCnt + " = " + str + "\n");
					SerialMath math = new SerialMath("MATH" + mathChCnt, tf0, tf1, "+");
					listenerPanel.add(math);
					serialMeass.add(math);
					mathChCnt++;
					listenerPanel.revalidate();
					listenerPanel.repaint();
				}
			}
		} else if (str.contains("-")) {
			String[] strs = str.split("-", 2);
			if (strs.length < 2) {
				if (language == LanguageType.kEnglish) {
					JOptionPane.showMessageDialog(null, "Input error, not COMx-COMX", "Error",
							JOptionPane.ERROR_MESSAGE);
				} else {
					JOptionPane.showMessageDialog(null, "输入错误, 非COMx-COMX", "错误", JOptionPane.ERROR_MESSAGE);
				}
			} else {
				boolean isFound0 = false, isFound1 = false;

				JTextField tf0 = null, tf1 = null;
				for (SerialComn serial : serials) {
					if (!isFound0 && serial.portName.equalsIgnoreCase(strs[0])) {
						isFound0 = true;
						tf0 = serial.listener.result;
					}
					if (!isFound1 && serial.portName.equalsIgnoreCase(strs[1])) {
						isFound1 = true;
						tf1 = serial.listener.result;
					}
					if (isFound0 && isFound1) {
						break;
					}
				}

				if (!isFound0 || !isFound1) {
					if (language == LanguageType.kEnglish) {
						JOptionPane.showMessageDialog(null, "Input error, COMx not found", "Error",
								JOptionPane.ERROR_MESSAGE);
					} else {
						JOptionPane.showMessageDialog(null, "输入错误, 没发现 COMx", "错误", JOptionPane.ERROR_MESSAGE);
					}
				} else {
					desTextArea.append("MATH" + mathChCnt + " = " + str + "\n");
					SerialMath math = new SerialMath("MATH" + mathChCnt, tf0, tf1, "-");
					listenerPanel.add(math);
					serialMeass.add(math);
					mathChCnt++;
					listenerPanel.revalidate();
					listenerPanel.repaint();
				}
			}
		} else {
			if (language == LanguageType.kEnglish) {
				JOptionPane.showMessageDialog(null, "Input error, no + or -", "Error", JOptionPane.ERROR_MESSAGE);
			} else {
				JOptionPane.showMessageDialog(null, "输入错误, 非 + 或 -", "错误", JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	@Override
	public void actionPerformed(ActionEvent actionevent) {
		String s = actionevent.getActionCommand();

		if (s.equals("CHOOSE")) {
			browseDirectory();
		} else if (s.equals("EXPORT")) {
			for (SerialComn serial : serials) {
				if (serial.isOpen) {
					exportQueue.offer(serial.portName);
				}
			}
		} else if (s.equals("TRI")) {
			sensor = SensorType.kTriPos;

			pixels = 1536;
			plotSpectrum.setDomainAxis(0.0001, 1535.9999);
			baudRateComboBox.setSelectedIndex(3);

			edgModItem.setEnabled(false);
			widModItem.setEnabled(false);
			fitsItem.setEnabled(false);
			intTimeItem.setEnabled(false);
			offsItem.setEnabled(false);

			System.out.println("Tri-Pos sensor selected.");
		} else if (s.equals("PARALL")) {
			sensor = SensorType.kParalle;

			pixels = 2496;
			plotSpectrum.setDomainAxis(0.0001, 2495.9999);
			baudRateComboBox.setSelectedIndex(5);

			edgModItem.setEnabled(true);
			widModItem.setEnabled(true);
			fitsItem.setEnabled(true);
			intTimeItem.setEnabled(true);
			offsItem.setEnabled(true);

			System.out.println("Paralle sensor selected.");
		} else if (s.equals("REFLEX")) {
			sensor = SensorType.kReflex;

			pixels = 1536;
			plotSpectrum.setDomainAxis(0.0001, 1535.9999);
			baudRateComboBox.setSelectedIndex(3);

			edgModItem.setEnabled(true);
			widModItem.setEnabled(true);
			fitsItem.setEnabled(true);
			intTimeItem.setEnabled(true);
			offsItem.setEnabled(true);

			System.out.println("Reflex paralle sensor selected.");
		} else if (s.equals("REFLASH")) {
			comListPanel.removeAll();
			for (SerialComn serial : serials) {
				if (serial.isOpen) {
					try {
						serial.close();
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
			serials.clear();
			@SuppressWarnings("unchecked")
			Enumeration<CommPortIdentifier> portIdentifiers = CommPortIdentifier.getPortIdentifiers(); // 获取串口标识符，返回一个枚举
			while (portIdentifiers.hasMoreElements()) {
				CommPortIdentifier portIdentifier = portIdentifiers.nextElement();
				if (portIdentifier.getPortType() == CommPortIdentifier.PORT_SERIAL) {
					// System.out.println("Found serial port: " +
					// portIdentifier.getName());
					String port = portIdentifier.getName();
					SerialComn serial = new SerialComn(port);
					comListPanel.add(serial);
					serials.add(serial);
				}
			}
			System.out.println("Reflash port done.");
			comListPanel.revalidate();
			comListPanel.repaint();
		} else if (s.equals("DEBUG")) {
			debugHandler();
		} else if (s.equals("MEAS")) {
			measureHandler();
		} else if (s.equals("MODBUS")) {
			modbusHandler();
		} else if (s.equals("EDG")) {
			edgHandler();
		} else if (s.equals("WID")) {
			widHandler();
		} else if (s.equals("SET_ZERO")) {
			setZeroHandler();
		} else if (s.equals("CLR_ZERO")) {
			clrZeroHandler();
		} else if (s.equals("SET_FITS")) {
			setFitsHandler();
		} else if (s.equals("SET_INT_T")) {
			setIntTHandler();
		} else if (s.equals("SET_OFFS")) {
			setOffsHandler();
		} else if (s.equals("CALI")) {
			caliHandler();
		} else if (s.equals("RESET")) {
			resetHandler();
		} else if (s.equals("MATH")) {
			mathHandler();
		} else if (s.equals("LANG")) {
			if (language == LanguageType.kChinese) {
				languageItem.setText("简体中文");
				language = LanguageType.kEnglish;

				fileMenu.setText("File");
				chooseDirMenuItem.setText("Choose working directory");
				exportSpectrumMenuItem.setText("Export spectrum");
				triPosMenuItem.setText("Tri-Pos sensor");
				parallMenuItem.setText("Parallel sensor");
				reflexParallMenuItem.setText("Reflex parallel sensor");
				// 缺少刷新串口
				exitMenuItem.setText("Exit");
				editMenu.setText("Edit");
				debugMenuItem.setText("Turn on debug");
				getMeasResItem.setText("Get measure result");
				modbusGetResItem.setText("Modbus get result");
				edgModItem.setText("Set edge mode");
				widModItem.setText("Set width mode");
				setZeroItem.setText("Set zero");
				clrZeroItem.setText("Clr zero");
				fitsItem.setText("Set fit times");
				intTimeItem.setText("Set integrate time");
				offsItem.setText("Set offset");
				caliItem.setText("Calibrate");
				resetItem.setText("Reset");
				viewMenu.setText("View");
				addMathChItem.setText("Add math channel");
				helpMenu.setText("Help");
				aboutMenuItem.setText("About");

				bpsLabel.setText("Baud rate:");
				dataBitsLabel.setText("Data bits:");
				parityLabel.setText("Parity:");
				stopBitsLabel.setText("Stop bits:");

				browseButton.setText("Working directory");

				cfgTabbedPane.setTitleAt(0, "Serial");
				cfgTabbedPane.setTitleAt(1, "Working Directory");

				mainTabbedPane.setTitleAt(0, "Measure");
				mainTabbedPane.setTitleAt(1, "Spectrums");
				mainTabbedPane.setTitleAt(2, "Serial");
				mainTabbedPane.setTitleAt(3, "Listener");

				for (SerialComn serial : serials) {
					serial.openButton.setText("Open");
				}

				for (int i = 0; i < cmdList.size(); i++) {
					cmdList.get(i).sendButton.setText(ModbusCommand.cmdName[i]);
				}

				setTitle("Pos On-line System");
			} else {
				languageItem.setText("English");
				language = LanguageType.kChinese;

				fileMenu.setText("文件");
				chooseDirMenuItem.setText("选择工作目录");
				exportSpectrumMenuItem.setText("导出波谱图");
				triPosMenuItem.setText("三角测距传感器");
				parallMenuItem.setText("平行激光传感器");
				reflexParallMenuItem.setText("反射式平行激光传感器");
				// 缺少刷新串口
				exitMenuItem.setText("退出");
				editMenu.setText("编缉");
				debugMenuItem.setText("打开调试");
				getMeasResItem.setText("读取测量结果");
				modbusGetResItem.setText("Modbus读取测量结果");
				edgModItem.setText("边缘模式");
				widModItem.setText("宽度模式");
				setZeroItem.setText("设置零点");
				clrZeroItem.setText("清除零点");
				fitsItem.setText("设置拟合次数");
				intTimeItem.setText("设置积分时间");
				offsItem.setText("设置偏移");
				caliItem.setText("校正");
				resetItem.setText("复位");
				viewMenu.setText("视图");
				addMathChItem.setText("增加运算通道");
				helpMenu.setText("帮助");
				aboutMenuItem.setText("关于");

				bpsLabel.setText("波特率：");
				dataBitsLabel.setText("数据位：");
				parityLabel.setText("校验位：");
				stopBitsLabel.setText("停止位：");

				browseButton.setText("工作目录");

				cfgTabbedPane.setTitleAt(0, "串口");
				cfgTabbedPane.setTitleAt(1, "工作目录");

				mainTabbedPane.setTitleAt(0, "测量");
				mainTabbedPane.setTitleAt(1, "波谱");
				mainTabbedPane.setTitleAt(2, "串口");
				mainTabbedPane.setTitleAt(3, "监听");

				for (SerialComn serial : serials) {
					serial.openButton.setText("打开");
				}

				for (int i = 0; i < cmdList.size(); i++) {
					cmdList.get(i).sendButton.setText(ModbusCommand.cmdNameCn[i]);
				}

				setTitle("位移在线测量系统");
			}
		} else if (s.equals("ABOUT")) {
			JOptionPane.showMessageDialog(this, "Contact: zengjian@boyijingke.com", "Abort", JOptionPane.OK_OPTION);
		} else if (s.equals("EXIT")) {
			sysQuit();
		}
	}

	public class CmdClass extends JPanel {
		private static final long serialVersionUID = 1L;

		private JTextField cmdTextField;
		private JButton sendButton;
		// private JTextField orderTextField;
		// private JTextField delayTextField;
		private String cmdStr;
		public ModbusCommand.ModbusCmdType cmdType;

		CmdClass(String cmd, String name, int index) {
			super();
			this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));

			cmdTextField = new JTextField(cmd);
			sendButton = new JButton(name);
			Dimension size = new Dimension(120, 28);
			sendButton.setMaximumSize(size);
			sendButton.setMinimumSize(size);
			sendButton.setPreferredSize(size);
			// orderTextField = new JTextField(String.format("%2d", index));
			// delayTextField = new JTextField("1000");
			JPanel panel = new JPanel(new GridLayout(1, 2));
			// panel.add(orderTextField);
			// panel.add(delayTextField);

			cmdStr = new String(cmd);
			sendButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					// TODO Auto-generated method stub
					cmdQueue.offer(cmdStr);
				}
			});

			cmdType = ModbusCommand.ModbusCmdType.values()[index];

			this.add(cmdTextField);
			this.add(sendButton);
			this.add(panel);
		}

		// update command
		public void updateCommand(String newCommand) {
			cmdTextField.setText(newCommand);
			cmdStr = newCommand; // 同步更新 cmdStr
		}
	}

	private static class WOutput extends OutputStream {
		private JTextPane textPane;
		private Document docs;
		private SimpleAttributeSet simpleAttributeSet;

		public WOutput(JTextPane control) {
			textPane = control;
			textPane.setEditable(false);
			docs = textPane.getDocument();

			simpleAttributeSet = new SimpleAttributeSet();
			StyleConstants.setFontSize(simpleAttributeSet, 12);
		}

		@Override
		public void write(int b) {
			try {
				docs.insertString(docs.getLength(), String.valueOf((char) b), simpleAttributeSet);

				textPane.selectAll();
				textPane.setCaretPosition(textPane.getSelectionEnd());
				textPane.requestFocus();
			} catch (BadLocationException e) {
				e.printStackTrace();
			}
		}
	}

	public static class SerialMeas extends JPanel {
		private static final long serialVersionUID = 1L;

		private JLabel comLabel;
		public JTextField result;
		private JLabel umLabel;

		public SerialMeas(String name) {
			super();

			setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
			comLabel = new JLabel(name);
			Dimension size1 = new Dimension(100, 40);
			comLabel.setMaximumSize(size1);
			comLabel.setMinimumSize(size1);
			comLabel.setPreferredSize(size1);
			comLabel.setFont(new Font("Serif", Font.PLAIN, 20));
			Dimension size3 = new Dimension(50, 40);
			umLabel = new JLabel(" um");
			umLabel.setMaximumSize(size3);
			umLabel.setMinimumSize(size3);
			umLabel.setPreferredSize(size3);
			umLabel.setFont(new Font("Serif", Font.PLAIN, 20));

			Dimension size2 = new Dimension(120, 40);
			result = new JTextField(" ");
			result.setMaximumSize(size2);
			result.setMinimumSize(size2);
			result.setPreferredSize(size2);
			result.setEditable(false);
			result.setFont(new Font("Arial", Font.BOLD, 25));

			add(comLabel);
			add(result);
			add(umLabel);
			setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 4));
		}

		public void setText(String str) {
			result.setText(str);
		}

		public String getText() {
			return result.getText();
		}
	}

	public static class SerialMath extends SerialMeas {
		private static final long serialVersionUID = 1L;

		private JTextField textField0;
		private JTextField textField1;
		private String opStr;

		public SerialMath(String str, JTextField tf0, JTextField tf1, String op) {
			super(str);
			// TODO Auto-generated constructor stub
			textField0 = tf0;
			textField1 = tf1;
			opStr = op;

			textField0.getDocument().addDocumentListener(new DocumentListener() {

				@Override
				public void insertUpdate(DocumentEvent e) {
					try {
						String str0 = textField0.getText();
						String str1 = textField1.getText();
						if ((str0 == "") || (str0 == "")) {
							return;
						}
						int val0 = Integer.valueOf(str0);
						int val1 = Integer.valueOf(str1);
						int res = 0;
						if (opStr.equals("+")) {
							res = val0 + val1;
						} else if (opStr.equals("-")) {
							res = val0 - val1;
						}
						synchronized (result) {
							result.setText("");
							result.setText(String.valueOf(res));
						}
					} catch (NumberFormatException e1) {

					}
				}

				@Override
				public void removeUpdate(DocumentEvent e) {
					// TODO Auto-generated method stub

				}

				@Override
				public void changedUpdate(DocumentEvent e) {
					// TODO Auto-generated method stub

				}

			});

			textField1.getDocument().addDocumentListener(new DocumentListener() {

				@Override
				public void insertUpdate(DocumentEvent e) {
					try {
						String str0 = textField0.getText();
						String str1 = textField1.getText();
						if ((str0 == "") || (str0 == "")) {
							return;
						}
						int val0 = Integer.valueOf(str0);
						int val1 = Integer.valueOf(str1);
						int res = 0;
						if (opStr.equals("+")) {
							res = val0 + val1;
						} else if (opStr.equals("-")) {
							res = val0 - val1;
						}
						synchronized (result) {
							result.setText("");
							result.setText(String.valueOf(res));
						}
					} catch (NumberFormatException e1) {

					}
				}

				@Override
				public void removeUpdate(DocumentEvent e) {
					// TODO Auto-generated method stub

				}

				@Override
				public void changedUpdate(DocumentEvent e) {
					// TODO Auto-generated method stub

				}

			});
		}

	}


	public static class SerialComn extends JPanel {
		private static final long serialVersionUID = 1L;

		public JCheckBox selectCheckBox;
		private JButton openButton;
		private JTextField result;
		private SerialMeas listener;
		public String portName;
		
		// 静态映射表
		public static Map<String, SerialPort> portMap = new HashMap<>();

		//设备列表
		public static List<Device> devices = new ArrayList<Device>();
		
		//串口输入输出
		private SerialPort serialPort;
		private OutputStream output;
		private InputStream input;
		
		
		//开启设置
		private boolean isOpen = false;
		private int bps = 115200;
		private int databits = 8;
		private int paritybits = 0;
		private int stopbits = 1;

		private boolean isNextCmd = true;
		
		
		//功能状态
		private int setZero = -1;
		private int adjust = -1;
		private int setDir = -1;
		private int setMod = -1;
		private int setOfs = -1;
		private int setIntT = -1;
		private int setFits = -1;
		private int reset = -1;

		private static long scrollIndex = 0;
		private int frameCnt = -1;

		private static byte[] debugOnCmd = { 0x02, 0x43, (byte) 0xA1, 0x03, 0x03, (byte) 0xE1 };
		private static byte[] setZeroCmd = { 0x02, 0x43, (byte) 0xa1, 0x00, 0x03, (byte) 0xe2 };
		private static byte[] clrZeroCmd = { 0x02, 0x43, (byte) 0xa1, 0x01, 0x03, (byte) 0xe3 };
		private static byte[] adjustCmd = { 0x02, 0x43, (byte) 0xa1, 0x02, 0x03, (byte) 0xe0 };
		private static byte[] getPosCmd = { 0x02, 0x43, (byte) 0xb0, 0x01, 0x03, (byte) 0xf2 };
		private static byte[] resetCmd = { 0x02, 0x43, 0x40, 0x00, 0x03, 0x03 };
		private static byte[] getDirCmd = { 0x02, 0x52, 0x40, 0x0a, 0x03, 0x18 };
		private static byte[] getModCmd = { 0x02, 0x52, 0x40, 0x10, 0x03, 0x02 };
		private static byte[] getOfsCmd = { 0x02, 0x52, 0x40, 0x0e, 0x03, 0x1c };
		private static byte[] getIntTCmd = { 0x02, 0x52, 0x40, 0x0c, 0x03, 0x1e };
		private static byte[] getFitsCmd = { 0x02, 0x52, 0x40, 0x06, 0x03, 0x14 };
		private static byte[] regClrCmd = { 0x02, 0x57, 0x00, 0x00, 0x03, 0x57 };
		private static byte[] regSetCmd = { 0x02, 0x57, 0x00, 0x01, 0x03, 0x56 };
		private static byte[] modbusGetResCmd = { 0x01, 0x04, 0x00, 0x00, 0x00, 0x02, 0x71, (byte) 0xCB };

		private SerialWriter serialWriter;
		private XYSeries spectrumxySeries;
		//private XYSeries measureSeries;

		
		private JTextArea serialTextArea;
		private JPanel comPanel;
		private JScrollPane scrollpane;
		private JScrollBar scrollBar = null;

		// 串口显示
		public SerialComn(String name) {
			super();
			
			setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
			portName = name;
			selectCheckBox = new JCheckBox(name);
			selectCheckBox.setOpaque(false);
			Dimension size = new Dimension(75, 28);
			selectCheckBox.setMaximumSize(size);
			selectCheckBox.setMinimumSize(size);
			selectCheckBox.setPreferredSize(size);
			openButton = new JButton(language == LanguageType.kEnglish ? "Open" : "打开");
			Dimension size2 = new Dimension(80, 28);
			openButton.setMaximumSize(size2);
			openButton.setMinimumSize(size2);
			openButton.setPreferredSize(size2);
			result = new JTextField("");
			result.setEditable(false);
			Dimension size1 = new Dimension(105, 28);
			result.setMaximumSize(size1);
			result.setMinimumSize(size1);
			result.setPreferredSize(size1);
			add(selectCheckBox);
			add(openButton);
			add(result);
			setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));

			listener = new SerialMeas(portName);

			openButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if ((openButton.getText() == "Open") || (openButton.getText() == "打开")) {
						try {
							open();
							openButton.setText(language == LanguageType.kEnglish ? "Close" : "关闭");
							String[] parityStrs = { "none", "odd", "even", "mark", "space" };
							String[] stopStrs = { "1", "2", "1.5" };
							System.out.println(portName + " open!");
							System.out.println(
									"BaudRate: " + bps + " DataBits: " + databits + ", StopBits: " + stopStrs[stopbits]
											+ ", Parity: " + parityStrs[paritybits] + ". " + sensor.toString());
						} catch (Exception e1) {
							e1.printStackTrace();
							System.out.println(portName + " open failed!");
						}
					} else {
						try {
							close();
							openButton.setText(language == LanguageType.kEnglish ? "Open" : "打开");
							System.out.println(portName + " close!");
						} catch (Exception e1) {
							e1.printStackTrace();
						}
					}
				}
			});

//			selectCheckBox.addItemListener(new ItemListener() {
//				@Override
//				public void itemStateChanged(ItemEvent e) {
//					if (e.getStateChange() == ItemEvent.SELECTED) {
//						synchronized (plotSpectrum.seriesNameStack) {
//							spectrumxySeries = plotSpectrum.getSeries();
//						}
//
//						if (spectrumxySeries != null) {
//							spectrumxySeries.setMaximumItemCount(pixels);
//							spectrumxySeries.clear();
//							for (int index = 0; index < pixels; index++) {
//								spectrumxySeries.add(new XYDataItem(index, 0));
//							}
//							selectCheckBox.setForeground(plotSpectrum.getSeriesColor(spectrumxySeries));
//						}
//
//						synchronized (plotScroll.seriesNameStack) {
//							measureSeries = plotScroll.getSeries();
//							if (measureSeries != null) {
//								plotScroll.setRangeAxisAutoRange();
//							}
//						}
//
//						listenerPanel.add(listener);
//						listenerPanel.revalidate();
//						listenerPanel.repaint();
//					} else if (e.getStateChange() == ItemEvent.DESELECTED) {
//						spectrumxySeries.clear();
//						synchronized (plotSpectrum.seriesNameStack) {
//							plotSpectrum.returnSeries(spectrumxySeries);
//						}
//						spectrumxySeries = null;
//						selectCheckBox.setForeground(Color.BLACK);
//
//						measureSeries.clear();
//						synchronized (plotScroll.seriesNameStack) {
//							plotScroll.returnSeries(measureSeries);
//						}
//						measureSeries = null;
//
//						listenerPanel.remove(listener);
//						listenerPanel.revalidate();
//						listenerPanel.repaint();
//					}
//				}
//			});

			try {
				serialWriter = new SerialWriter(10);
			} catch (IOException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
		}

		
		public void open() throws Exception {
			CommPortIdentifier portIdentifier = CommPortIdentifier.getPortIdentifier(portName);

			if (portIdentifier.isCurrentlyOwned()) {
				System.out.println("Error: Port is currently in use");
			} else {

				CommPort commPort = portIdentifier.open(this.getClass().getName(), 2000);

				if (commPort instanceof SerialPort) {
					serialPort = (SerialPort) commPort;
					bps = Integer.parseInt(baudRateComboBox.getSelectedItem().toString());
					databits = Integer.parseInt(dataBitsComboBox.getSelectedItem().toString());
					stopbits = Integer.parseInt(stopBitsComboBox.getSelectedItem().toString());
					paritybits = parityComboBox.getSelectedIndex();
					serialPort.setSerialPortParams(bps, databits, stopbits, paritybits);
					output = serialPort.getOutputStream();
					input = serialPort.getInputStream();
					isOpen = true;
					selectCheckBox.setSelected(true);
					openButton.setBackground(Color.GREEN);

					// 更新映射表
					portMap.put(portName, serialPort);
					updatePortComboBox();
					(new Thread(new SerialReader())).start();
					serialWriter.start();
					
					//写文件部分已删
					
					comPanel = new JPanel(new BorderLayout());
					comPanel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
					comPanel.setPreferredSize(new Dimension(450, 392));
					serialTextArea = new JTextArea();
					serialTextArea.setLineWrap(true);
					serialTextArea.setWrapStyleWord(true);
					serialTextArea.setCaretPosition(serialTextArea.getText().length());
					scrollpane = new JScrollPane(serialTextArea, 20, 31);
					scrollpane.getVerticalScrollBar().setUnitIncrement(20);
					scrollBar = scrollpane.getVerticalScrollBar();
					comPanel.add(scrollpane);
					comTabbedPane.add(portName, comPanel);
				} else {
					System.out.println("Error: Only serial ports are handled by this example.");
				}
			}
		}

		public void close() throws Exception {
			if (serialPort != null) {
				serialPort.removeEventListener();
				serialPort.close();
			}

			isOpen = false;

			portMap.remove(portName);
			updatePortComboBox();

			setDir = -1;
			setMod = -1;
			setZero = -1;
			setOfs = -1;
			adjust = -1;

			frameCnt = -1;
			serialWriter.stop();
			openButton.setBackground(Color.LIGHT_GRAY);
			comTabbedPane.remove(comPanel);
			if(!devices.isEmpty()){
				for (Device device : devices) {
				  devicePanel.remove(device);
				  device.close();
			    }	
			}
			devices.clear();
			foundAddresses.clear(); 
		}


		/* Get SerailProt by name -------------------------------------------------------------------- */
		public static SerialPort getSerialPortByName(String portName) {
			return portMap.get(portName);
		}

		/* Get Opened  portname -------------------------------------------------------------------- */
		public static List<String> getAllOpenPortNames() {
			return new ArrayList<>(portMap.keySet());
		}

		
		/* Update ProtComboBox -------------------------------------------------------------------- */
		private void updatePortComboBox() {
			portComboBox.removeAllItems();
			// 遍历映射表，更新下拉列表
			for (Map.Entry<String, SerialPort> entry : SerialComn.portMap.entrySet()) {
				String portName = entry.getKey();
				SerialPort port = entry.getValue();

				if (port != null) {
					portComboBox.addItem(portName);
				}
			}
		}

		
		/* Byte to String -------------------------------------------------------------------- */
		public String byte6ToString(byte[] arr) {
			return String.format("%02x %02x %02x %02x %02x %02x", arr[0], arr[1], arr[2], arr[3], arr[4], arr[5]);
		}

		public String byte8ToString(byte[] arr) {
			return String.format("%02x %02x %02x %02x %02x %02x %02x %02x", arr[0], arr[1], arr[2], arr[3], arr[4],
					arr[5], arr[6], arr[7]);
		}

		public String byte7ToString(byte[] arr) {
			return String.format("%02x %02x %02x %02x %02x %02x %02x", arr[0], arr[1], arr[2], arr[3], arr[4], arr[5],
					arr[6]);
		}

		public String byte11ToString(byte[] arr) {
			return String.format("%02x %02x %02x %02x %02x %02x %02x %02x %02x %02x %02x", arr[0], arr[1], arr[2],
					arr[3], arr[4], arr[5], arr[6], arr[7], arr[8], arr[9], arr[10]);
		}

		public static byte[] hexStringToByteArray(String s) {
	        String[] hexParts = s.split(" ");
	        byte[] byteArray = new byte[hexParts.length];
	        
	        for (int i = 0; i < hexParts.length; i++) {
	            byteArray[i] = (byte) Integer.parseInt(hexParts[i], 16);
	        }
	        
	        return byteArray;
	    }
		
		/* Text Append -------------------------------------------------------------------- */
		public void textAreaAppend(String str) {
			serialTextArea.append(str);
			//getDeviceByAddress(devAddress).devTextAreaAppend(str);
			scrollBar.setValue(scrollBar.getMaximum());
		}

		/* Get device by name -------------------------------------------------------------------- */
	    public Device getDeviceByAddress(String address) {
	        for (Device device : devices) {
	            if (device.address.equals(address)) {
	            	//System.out.println("Found\n");
	                return device; 
	            }
	        }
	        return null;
	    }

	    
	    /* Get serial by protname -------------------------------------------------------------------- */
		public static SerialComn getSerialComnByPortName(String portName) {
			for (SerialComn serial : serials) {
				if (serial.portName.equals(portName)) {
					return serial; 
				}
			}
			return null; 
		}
		
		
		/* Update Ctrl cmd -------------------------------------------------------------------- */
		public static byte[] updateCmd(String command, String newAddress) {
			String[] cmdParts = command.split(" ");
			cmdParts[0] = newAddress;
			byte[] commandBytes = new byte[cmdParts.length - 2];
			byte[] commandToSend = new byte[cmdParts.length];
			for (int i = 0; i < commandBytes.length; i++) {
				commandBytes[i] = (byte) Integer.parseInt(cmdParts[i], 16);
				commandToSend[i] = commandBytes[i];
			}
			byte[] crc = ScanDevice.calculateCRC(commandBytes);
			commandToSend[commandToSend.length - 2] = crc[0];
			commandToSend[commandToSend.length - 1] = crc[1];
			return commandToSend;
		}
				
		
		
		private class SerialWriter extends Timer implements ActionListener {
			private static final long serialVersionUID = 1L;

			byte[] setRegCmd = { 0x02, 0x57, (byte) 0xff, (byte) 0xff, 0x03, (byte) 0xff };
			private int noNextCnt = 0;
			private int maxManuGet = 10;
			private int dbgDly = 20;

			SerialWriter(int delay) throws IOException {
				super(delay, null);
				addActionListener(this);
			}

			public void SendData(byte[] buffer) {
				try {
					output.write(buffer);
					output.flush();
				} catch (ArrayIndexOutOfBoundsException e1) {
					System.out.println("Send data ArrayIndexOutOfBoundsException");
				} catch (IOException e) {
					e.printStackTrace();
				} catch (Exception e2) {

				}
			}

			@Override
			public void actionPerformed(ActionEvent e) {
				String cmd = null;

				if (!isOpen) {
					return;
				}

				if (isNextCmd) {
					if (setMod == 4) {
						SendData(getModCmd);
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetMod;
						maxManuGet = 10;
					} else if (setOfs == 4) {
						SendData(getOfsCmd);
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetOfs;
						maxManuGet = 10;
					} else if (setFits == 4) {
						SendData(getFitsCmd);
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetFits;
						maxManuGet = 10;
					} else if (setIntT == 4) {
						SendData(getIntTCmd);
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetIntT;
						maxManuGet = 10;
					} else if (setZero == 1) {
						SendData(setZeroCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(setZeroCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(setZeroCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetZero;
						maxManuGet = 10;
					} else if (setZero == 0) {
						SendData(clrZeroCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(clrZeroCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(clrZeroCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetZero;
						maxManuGet = 10;
					} else if (adjust == 0) {
						SendData(adjustCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(adjustCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(adjustCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kAdjust;
						maxManuGet = 1000;
					} else if (reset == 0) {
						SendData(resetCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(resetCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(resetCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kReset;
						maxManuGet = 10000;
					} else if ((setDir == 0) || (setDir == 1)) {
						SendData(getDirCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(regSetCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(getDirCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetDir;
						maxManuGet = 10;
					} else if (setDir == 2) {
						SendData(regClrCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(regSetCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(regClrCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetDir;
						maxManuGet = 10;
					} else if (setDir == 3) {
						
						//
						SendData(regSetCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(regSetCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(regSetCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetDir;
						maxManuGet = 10;
					} else if ((setMod == 0) || (setMod == 1)) {
						SendData(getModCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(getModCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(getModCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetMod;
						maxManuGet = 10;
					} else if (setMod == 2) {
						SendData(regClrCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(regClrCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(regClrCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetMod;
						maxManuGet = 10;
					} else if (setMod == 3) {
						//
						SendData(regSetCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(regSetCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(regSetCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetMod;
						maxManuGet = 10;
					} else if (setOfs == 0) {
						SendData(getOfsCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(getOfsCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(getOfsCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetOfs;
						maxManuGet = 10;
					} else if (setOfs == 1) {
						setRegCmd[2] = (byte) (offs >> 8);
						setRegCmd[3] = (byte) (offs & 0xff);
						setRegCmd[5] = (byte) (setRegCmd[1] ^ setRegCmd[2] ^ setRegCmd[3]);
						SendData(setRegCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(setRegCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(setRegCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetOfs;
						maxManuGet = 10;
					} else if (setFits == 0) {
						SendData(getFitsCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(getFitsCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(getFitsCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetFits;
						maxManuGet = 10;
					} else if (setFits == 1) {
						setRegCmd[2] = (byte) (fits >> 8);
						setRegCmd[3] = (byte) (fits & 0xff);
						setRegCmd[5] = (byte) (setRegCmd[1] ^ setRegCmd[2] ^ setRegCmd[3]);
						SendData(setRegCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(setRegCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(setRegCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetFits;
						maxManuGet = 10;
					} else if (setIntT == 0) {
						SendData(getIntTCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(getIntTCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(getIntTCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetIntT;
						maxManuGet = 10;
					} else if (setIntT == 1) {
						setRegCmd[2] = (byte) (intT >> 8);
						setRegCmd[3] = (byte) (intT & 0xff);
						setRegCmd[5] = (byte) (setRegCmd[1] ^ setRegCmd[2] ^ setRegCmd[3]);
						SendData(setRegCmd);
						getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(setRegCmd) + "\n");
						textAreaAppend("Tx -> " + byte6ToString(setRegCmd) + "\n");
						ModbusCommand.cmdType = ModbusCommand.CmdType.kSetIntT;
						maxManuGet = 10;
					} else if ((cmd = cmdQueue.poll()) != null) {
						String[] strs = cmd.split(" ");
						byte[] cmd8 = new byte[16];
						try {
							for (int i = 0; i < strs.length; i++) {
								cmd8[i] = (byte) Integer.parseInt(strs[i], 16);
							}
							String commandToSend = byte8ToString(cmd8);
							//System.out.println("Command to send: " + commandToSend);
							SendData(cmd8);
							getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(cmd8) + "\n");
							textAreaAppend("Tx -> " + byte8ToString(cmd8) + "\n");
							modbusCmdType = ModbusCommand.ModbusCmdType.values()[cmd8[3]];
						} catch (NumberFormatException e1) {
							if (language == LanguageType.kEnglish) {
								JOptionPane.showMessageDialog(null, "Command error", "Error",
										JOptionPane.ERROR_MESSAGE);
							} else {
								JOptionPane.showMessageDialog(null, "指令错误", "错误", JOptionPane.ERROR_MESSAGE);
							}
						}
					} 
					else if (isModbusGetRes) {
						if (!devices.isEmpty()) {
							
							//for(Device device:devices){
								
								byte[] getDistanceCmd= updateCmd(ModbusCommand.modbusCmd[0],devAddress);
							SendData(getDistanceCmd);
							getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(getDistanceCmd) + "\n");
							textAreaAppend("Tx -> " + byte6ToString(getDistanceCmd) + "\n");
								
							//}
							
							modbusCmdType = ModbusCommand.ModbusCmdType.kGetDist;
							maxManuGet = 10;
						}else{isModbusGetRes=false;}
					} else if (isDebug) {
						if (dbgDly++ > 20) {
							dbgDly = 0;
							SendData(debugOnCmd);
							getDeviceByAddress(devAddress).devTextAreaAppend("Tx -> " + byte6ToString(debugOnCmd) + "\n");
							textAreaAppend("Tx -> " + byte6ToString(debugOnCmd) + "\n");
						}
						maxManuGet = 1;
					}
				}  else {
					if (++noNextCnt > maxManuGet) {
						noNextCnt = 0;
						isNextCmd = true;
						frameCnt = -1;

						setDir = -1;
						setMod = -1;
						setZero = -1;
						setOfs = -1;
						adjust = -1;
					}
				}
			}
		}
		


		// 串口数据的读取和解析
		private class SerialReader implements Runnable, SerialPortEventListener {
			private byte[] frame = new byte[2 * pixels + 2];

			SerialReader() throws TooManyListenersException, IOException {
				serialPort.addEventListener((SerialPortEventListener) this);
				serialPort.notifyOnDataAvailable(true);
			}

			@Override
			public void serialEvent(SerialPortEvent event) {
				if (event.getEventType() == SerialPortEvent.DATA_AVAILABLE) {
					try {
						int recvCnt = input.available();
						if ((frameCnt == -1) && (recvCnt < 6)) {
							return;
						}
						byte[] recv = new byte[recvCnt];
						input.read(recv);

						// 判断命令类型，包含数据解析、界面更新、数据存储的操作
						if (frameCnt == -1) {
							isNextCmd = true;

							if ((recv[0] == (byte) 0xA5) && (recv[1] == (byte) 0x5A)) {
								frameCnt = 0;
							} else if ((recv[0] == (byte) 0x02) && (recv[5] == (byte) (recv[1] ^ recv[2] ^ recv[3]))&&(recvCnt<7)) {
								if (recv[1] == (byte) 0x06) {
									if (ModbusCommand.cmdType == ModbusCommand.CmdType.kGetPos) {
										short res = ByteBuffer.wrap(recv, 2, 2).getShort();
//										if (measureSeries != null) {
//											measureSeries.add(new XYDataItem(scrollIndex++, res));
//										}
//										if (measWriter != null) {
//											measWriter.write(String.valueOf(res));
//											measWriter.newLine();
//										}
										//result.setText(String.valueOf(res) + " um");
										//listener.setText(String.valueOf(res));
										//textAreaAppend(String.format("Rx <- result: %d\n", res));
									} else if (ModbusCommand.cmdType == ModbusCommand.CmdType.kSetZero) {
										setZero = -1;
									} else if (ModbusCommand.cmdType == ModbusCommand.CmdType.kAdjust) {
										adjust = -1;
									} else if (ModbusCommand.cmdType == ModbusCommand.CmdType.kSetDir) {
										if (setDir < 2) {
											setDir += 2;
										} else {
											setDir = -1;
										}
									} else if (ModbusCommand.cmdType == ModbusCommand.CmdType.kSetMod) {
										if (setMod == 4) {
											mode = ByteBuffer.wrap(recv, 2, 2).getShort();
											if (mode == 0) {
												plotScroll.setRangeAxis(-4999.999, 4999.9999);
											} else {
												plotScroll.setRangeAxis(0.0001, 10999.9999);
											}
											setMod = -1;
										} else if (setMod < 2) {
											setMod += 2;
										} else {
											setMod = -1;
										}
									} else if (ModbusCommand.cmdType == ModbusCommand.CmdType.kSetOfs) {
										if (setOfs == 4) {
											offs = ByteBuffer.wrap(recv, 2, 2).getShort();
											setOfs = -1;
										} else if (setOfs < 1) {
											// offs = ByteBuffer.wrap(recv, 2, 2).getShort();
											// String str = JOptionPane.showInputDialog("Input = fit times", offs);
											// offs = Short.parseShort(str);
											setOfs++;
										} else {
											setOfs = -1;
										}
									} else if (ModbusCommand.cmdType == ModbusCommand.CmdType.kSetIntT) {
										if (setIntT == 4) {
											intT = ByteBuffer.wrap(recv, 2, 2).getShort();
											setIntT = -1;
										} else if (setIntT < 1) {
											// intT = ByteBuffer.wrap(recv, 2, 2).getShort();
											// String str = JOptionPane.showInputDialog("Input fit times", intT);
											// intT = Short.parseShort(str);
											setIntT++;
										} else {
											setIntT = -1;
										}
									} else if (ModbusCommand.cmdType == ModbusCommand.CmdType.kSetFits) {
										if (setFits == 4) {
											fits = ByteBuffer.wrap(recv, 2, 2).getShort();
											setFits = -1;
										} else if (setFits < 1) {
											// fits = ByteBuffer.wrap(recv, 2, 2).getShort();
											// String str = JOptionPane.showInputDialog("Input fit times", fits);
											// fits = Short.parseShort(str);
											setFits++;
										} else {
											setFits = -1;
										}
									}
								}
							} else if (0 == ModbusCommand.modbusCrc16(recv, 5 + recv[2])) {
								if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetDist) {
									int res = ByteBuffer.wrap(recv, 3, 4).getInt();
									String getaddress = String.format("%02X", recv[0]);
									if(isModbusGetRes){
										if (getDeviceByAddress(getaddress).measureSeries != null) {
										getDeviceByAddress(getaddress).measureSeries.add(new XYDataItem(scrollIndex++, res));
									  }
										
									}
									
									getDeviceByAddress(getaddress).resultField.setText(String.valueOf(res) + " um");
									getDeviceByAddress(getaddress).listener.setText(String.valueOf(res));
									getDeviceByAddress(getaddress).devTextAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : result: %d\n", res));
									//textAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : result: %d\n", res));
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetMode) {
									short res = ByteBuffer.wrap(recv, 3, 2).getShort();
									textAreaAppend("Rx <- " + byte7ToString(recv));
									switch (res) {
									case 0: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Standar\n");
										textAreaAppend(" : Standar\n");
										
									}
										break;

									case 1: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Hi-Speed\n");
										textAreaAppend(" : Hi-Speed\n");
									}
										break;

									case 2: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Hi-Precision\n");
										textAreaAppend(" : Hi-Precision\n");
									}
										break;
									}
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetNPN) {
									short res = ByteBuffer.wrap(recv, 3, 2).getShort();
									getDeviceByAddress(devAddress).devTextAreaAppend("Rx <- " + byte7ToString(recv));
									textAreaAppend("Rx <- " + byte7ToString(recv));
									switch (res) {
									case 0: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : NPN\n");
										textAreaAppend(" : NPN\n");
									}
										break;

									case 1: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : PNP\n");
										textAreaAppend(" : PNP\n");
									}
										break;
									}
								}else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetNONC) {
									short res = ByteBuffer.wrap(recv, 3, 2).getShort();
									getDeviceByAddress(devAddress).devTextAreaAppend("Rx <- " + byte7ToString(recv));
									textAreaAppend("Rx <- " + byte7ToString(recv));
									switch (res) {
									case 0: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : NO\n");
										textAreaAppend(" : NO\n");
									}
										break;

									case 1: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : NC\n");
										textAreaAppend(" : NC\n");
									}
										break;
									}
								}else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetNONC2) {
									short res = ByteBuffer.wrap(recv, 3, 2).getShort();
									getDeviceByAddress(devAddress).devTextAreaAppend("Rx <- " + byte7ToString(recv));
									textAreaAppend("Rx <- " + byte7ToString(recv));
									switch (res) {
									case 0: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : NO\n");
										textAreaAppend(" : NO\n");
									}
										break;

									case 1: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : NC\n");
										textAreaAppend(" : NC\n");
									}
										break;
									}
								}else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetOutput) {
									short res = ByteBuffer.wrap(recv, 3, 2).getShort();
									getDeviceByAddress(devAddress).devTextAreaAppend("Rx <- " + byte7ToString(recv));
									textAreaAppend("Rx <- " + byte7ToString(recv));
									switch (res) {
									case 0: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Gen-Mode\n");
										textAreaAppend(" : Gen-Mode\n");
									}
										break;

									case 1: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : 1PTeach\n");
										textAreaAppend(" : 1PTeach\n");
									}
										break;
										
									case 2: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : 2PTeach\n");
										textAreaAppend(" : 2PTeach\n");
									}
										break;
										
									case 3: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : 3PTeache\n");
										textAreaAppend(" : 3PTeache\n");
									}
										break;
								
									}
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetDiff) {
									int res = ByteBuffer.wrap(recv, 3, 4).getInt();
									getDeviceByAddress(devAddress).devTextAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : diff: %d\n", res));
									textAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : diff: %d\n", res));
									
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetInput) {
									short res = ByteBuffer.wrap(recv, 3, 2).getShort();
									getDeviceByAddress(devAddress).devTextAreaAppend("Rx <- " + byte7ToString(recv));
									textAreaAppend("Rx <- " + byte7ToString(recv));
									switch (res) {
									case 0: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Set-Offs\n");
										textAreaAppend(" : Set-Offs\n");
									}
										break;

									case 1: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Teach\n");
										textAreaAppend(" : Teach\n");
									}
										break;

									case 2: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Turn off LD\n");
										textAreaAppend(" : Turn off LD\n");
									}
										break;
									}
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetDelay) {
									short res = ByteBuffer.wrap(recv, 3, 2).getShort();
									getDeviceByAddress(devAddress).devTextAreaAppend("Rx <- " + byte7ToString(recv));
									textAreaAppend("Rx <- " + byte7ToString(recv));
									switch (res) {
									case 0: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : No-Delay\n");
										textAreaAppend(" : No-Delay\n");
									}
										break;

									case 1: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : On-Delay\n");
										textAreaAppend(" : On-Delay\n");
									}
										break;

									case 2: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Off-Delay\n");
										textAreaAppend(" : Off-Delay\n");
									}
										break;

									case 3: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : On-Off-Delay\n");
										textAreaAppend(" : On-Off-Delay\n");
									}
										break;

									case 4: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : One-Pulse\n");
										textAreaAppend(" : One-Pulse\n");
									}
										break;
									}
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetDelayT) {
									short res = ByteBuffer.wrap(recv, 3, 2).getShort();
									getDeviceByAddress(devAddress).devTextAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : delay-time: %d\n", res));
									textAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : delay-time: %d\n", res));
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetDisp) {
									short res = ByteBuffer.wrap(recv, 3, 2).getShort();
									getDeviceByAddress(devAddress).devTextAreaAppend("Rx <- " + byte7ToString(recv));
									textAreaAppend("Rx <- " + byte7ToString(recv));
									switch (res) {
									case 0: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Standard\n");
										textAreaAppend(" : Standard\n");
									}
										break;

									case 1: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Reverse\n");
										textAreaAppend(" : Reverse\n");
									}
										break;

									case 2: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Offset\n");
										textAreaAppend(" : Offset\n");
									}
										break;
									}
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetKeep) {
									short res = ByteBuffer.wrap(recv, 3, 2).getShort();
									getDeviceByAddress(devAddress).devTextAreaAppend("Rx <- " + byte7ToString(recv));
									textAreaAppend("Rx <- " + byte7ToString(recv));
									switch (res) {
									case 0: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Keep-On\n");
										textAreaAppend(" : Keep-On\n");
									}
										break;

									case 1: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Kep-Off\n");
										textAreaAppend(" : Kep-Off\n");
									}
										break;
									}
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetScreen) {
									short res = ByteBuffer.wrap(recv, 3, 2).getShort();
									getDeviceByAddress(devAddress).devTextAreaAppend("Rx <- " + byte7ToString(recv));
									textAreaAppend("Rx <- " + byte7ToString(recv));
									switch (res) {
									case 0: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Always On\n");
										textAreaAppend(" : Always On\n");
									}
										break;

									case 1: {
										getDeviceByAddress(devAddress).devTextAreaAppend(" : Timer-Off\n");
										textAreaAppend(" : Timer-Off\n");
									}
										break;
									}
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetOffs) {
									int res = ByteBuffer.wrap(recv, 3, 4).getInt();
									getDeviceByAddress(devAddress).devTextAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : offset: %d\n", res));
									textAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : offset: %d\n", res));
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetThres1) {
									int res = ByteBuffer.wrap(recv, 3, 4).getInt();
									getDeviceByAddress(devAddress).devTextAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : Q1threshold1: %d\n", res));
									textAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : Q1threshold1: %d\n", res));
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetThres2) {
									int res = ByteBuffer.wrap(recv, 3, 4).getInt();
									getDeviceByAddress(devAddress).devTextAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : Q1threshold2: %d\n", res));
									textAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : Q1threshold2: %d\n", res));
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetQ2Thres1) {
									int res = ByteBuffer.wrap(recv, 3, 4).getInt();
									getDeviceByAddress(devAddress).devTextAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : Q2threshold1: %d\n", res));
									textAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : Q2threshold1: %d\n", res));
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetQ2Thres2) {
									int res = ByteBuffer.wrap(recv, 3, 4).getInt();
									getDeviceByAddress(devAddress).devTextAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : Q2threshold2: %d\n", res));
									textAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : Q2threshold2: %d\n", res));
								} else if (modbusCmdType == ModbusCommand.ModbusCmdType.kGetBps) {
									int res = ByteBuffer.wrap(recv, 3, 4).getInt();
									getDeviceByAddress(devAddress).devTextAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : Bps = %d\n", res));
									textAreaAppend(String.format("Rx <- " + byte7ToString(recv) + " : Bps = %d\n", res));
								} else {
									getDeviceByAddress(devAddress).devTextAreaAppend("Rx <- " + byte7ToString(recv) + "\n");
									textAreaAppend("Rx <- " + byte7ToString(recv) + "\n");
								}
							} else if (0 == ModbusCommand.modbusCrc16(recv, 8)) {
								getDeviceByAddress(devAddress).devTextAreaAppend("Rx <- " + byte8ToString(recv) + "\n");
								textAreaAppend("Rx <- " + byte8ToString(recv) + "\n");
							}
						}

						// 解析波谱数据帧
						if (frameCnt != -1) {
							for (byte b : recv) {
								// 0. store recv byte in frame
								frame[frameCnt++] = b;

								if (frameCnt >= 2 * pixels + 2) {
									// 1. prepare txt file writer for spectrum
									FileWriter specFile = null;
									BufferedWriter specWriter = null;
									if (portName.equals(exportQueue.peek())) {
										String pathName = directoryTextField.getText();
										File directory = new File(pathName);
										if (directory.exists() && directory.isDirectory()) {
											Date now = new Date();
											SimpleDateFormat sdf = new SimpleDateFormat("yy-MM-dd-HH-mm-ss");
											String currentTime = sdf.format(now);
											specFile = new FileWriter(
													pathName + "\\" + portName + "-spec-" + currentTime + ".txt");
											specWriter = new BufferedWriter(specFile);
										}
									}
									// 2. get pixels from frame
									serialTextArea.append("Rx <- pixels frame:\n");
									for (int i = 0; i < pixels; i++) {
										short res = (short) ByteBuffer.wrap(frame, (i + 1) * 2, 2).getShort();
										// 2.1 update spectrums plot
										if (spectrumxySeries != null) {
											spectrumxySeries.updateByIndex(i, res);
										}
										// 2.2 update txt file
										if (portName.equals(exportQueue.peek())) {
											specWriter.write(String.valueOf(res));
											specWriter.newLine();
										}
										// 2.3 update serialTextPane
										serialTextArea.append(String.valueOf(res) + " ");
									}
									textAreaAppend("end of pixels frame.\n");
									// 3. close txt writer
									if (specWriter != null) {
										specWriter.close();
										specFile.close();
									}
									// 4. export done for this serial
									if (portName.equals(exportQueue.peek())) {
										exportQueue.poll();
									}
									// 5. reset flag
									frameCnt = -1;
									isNextCmd = true;
									break;
								}
							}
						}
					} catch (ArrayIndexOutOfBoundsException e1) {
						e1.printStackTrace();
					} catch (IOException e) {
						e.printStackTrace();
					} catch (BufferUnderflowException e3) {
						e3.printStackTrace();
					} catch (Exception e2) {
						e2.printStackTrace();
					}
				}
			}

			@Override
			public void run() {
				try {
					Thread.sleep(10);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
		
		/* Device Class -------------------------------------------------------------------- */
		public class Device extends JPanel {
			// 挂载的串口
			private SerialComn parentSerial;
			private String address;
			private String deviceName;
			private JCheckBox devSelectBox;
			private JButton devOpenBtn;
			private JTextField resultField;
			private SerialMeas listener;

			private boolean isOpen = false;
			private JTextArea devTextArea;
			private JPanel devPanel;
			private JScrollPane devscrollpane;
			private JScrollBar devscrollBar = null;
			private XYSeries spectrumxySeries;
			private XYSeries measureSeries;
			private BufferedWriter measWriter = null;
			
			
			
			public Device(SerialComn serial, String address) {
				this.parentSerial = serial;
				this.address = address;
				deviceName = "Device " + address;

				devSelectBox = new JCheckBox(deviceName);
				devSelectBox.setOpaque(false);
				Dimension checkBoxSize = new Dimension(90, 28);
				devSelectBox.setMaximumSize(checkBoxSize);
				devSelectBox.setMinimumSize(checkBoxSize);
				devSelectBox.setPreferredSize(checkBoxSize);
				devOpenBtn = new JButton(language == LanguageType.kEnglish ? "Open" : "打开");
				Dimension size2 = new Dimension(80, 28);
				devOpenBtn.setMaximumSize(size2);
				devOpenBtn.setMinimumSize(size2);
				devOpenBtn.setPreferredSize(size2);
				resultField = new JTextField("");
				resultField.setEditable(false);
				Dimension textFieldSize = new Dimension(110, 28);
				resultField.setMaximumSize(textFieldSize);
				resultField.setMinimumSize(textFieldSize);
				resultField.setPreferredSize(textFieldSize);
				// 使用 BoxLayout 设置为水平排列
				setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
				// 添加组件到面板
				add(devSelectBox);
				add(devOpenBtn);
				add(resultField);
				setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
				listener = new SerialMeas(deviceName);

				devOpenBtn.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						if (devOpenBtn.getText() == "打开") {
							try {
								open();
								devOpenBtn.setText("关闭");
								System.out.println(deviceName + " open!");
							} catch (Exception e1) {
								e1.printStackTrace();
								System.out.println(deviceName + " open failed!");
							}
						} else {
							try {
								close();
								devOpenBtn.setText("打开");
								System.out.println(deviceName + " close!");
							} catch (Exception e1) {
								e1.printStackTrace();
							}
						}
					}
				});

				devSelectBox.addItemListener(new ItemListener() {
					@Override
					public void itemStateChanged(ItemEvent e) {
						if (e.getStateChange() == ItemEvent.SELECTED) {
							synchronized (plotSpectrum.seriesNameStack) {
								spectrumxySeries = plotSpectrum.getSeries();
							}
							if (spectrumxySeries != null) {
								spectrumxySeries.setMaximumItemCount(pixels);
								spectrumxySeries.clear();
								for (int index = 0; index < pixels; index++) {
									spectrumxySeries.add(new XYDataItem(index, 0));
								}
								devSelectBox.setForeground(plotSpectrum.getSeriesColor(spectrumxySeries));
							}

							synchronized (plotScroll.seriesNameStack) {
								measureSeries = plotScroll.getSeries();
								if (measureSeries != null) {
									plotScroll.setRangeAxisAutoRange();
								}
							}

							listenerPanel.add(listener);
							listenerPanel.revalidate();
							listenerPanel.repaint();
						} else if (e.getStateChange() == ItemEvent.DESELECTED) {
							spectrumxySeries.clear();
							synchronized (plotSpectrum.seriesNameStack) {
								plotSpectrum.returnSeries(spectrumxySeries);
							}
							spectrumxySeries = null;
							devSelectBox.setForeground(Color.BLACK);
							measureSeries.clear();
							synchronized (plotScroll.seriesNameStack) {
								plotScroll.returnSeries(measureSeries);
							}
							measureSeries = null;

							listenerPanel.remove(listener);
							listenerPanel.revalidate();
							listenerPanel.repaint();
						}
					}
				});
			}

			// open方法
			public void open() throws Exception {

				if (parentSerial.isOpen) {

					try {
						if (isOpen) {
							System.out.println("Error: Device is already open");
							return;
						}
						// 更新设备状态
						isOpen = true;
						devSelectBox.setSelected(true);
						devOpenBtn.setBackground(Color.GREEN);
						
						devPanel = new JPanel(new BorderLayout());
						devPanel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
						devPanel.setPreferredSize(new Dimension(450, 392));
						devTextArea = new JTextArea();
						devTextArea.setLineWrap(true);
						devTextArea.setWrapStyleWord(true);
						devTextArea.setCaretPosition(devTextArea.getText().length());
						devscrollpane = new JScrollPane(devTextArea, 20, 31);
						devscrollpane.getVerticalScrollBar().setUnitIncrement(20);
						devscrollBar = devscrollpane.getVerticalScrollBar();
						devPanel.add(devscrollpane);
						comTabbedPane.add(deviceName, devPanel);
						mainTabbedPane.setSelectedIndex(2);
						//System.out.println("ParentSerial is Opened!");
						
					} catch (Exception ex) {
						System.out.println("Error!");
						ex.printStackTrace();
					}

				} else {
					System.out.println("Status: Serial Port Not Open!");
				}
			}

			// close方法
			public void close() throws Exception {
				isOpen = false;
				devSelectBox.setSelected(false);
				devOpenBtn.setBackground(Color.LIGHT_GRAY);
				comTabbedPane.remove(devPanel);
			}

			public void devTextAreaAppend(String str) {
				// serialTextArea.append(str);
				devTextArea.append(str);
				devscrollBar.setValue(devscrollBar.getMaximum());
			}
		}
		
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				try {
					UIManager.setLookAndFeel("com.sun.java.swing.plaf.nimbus.NimbusLookAndFeel");
				} catch (Exception exception) {
					try {
						UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
					} catch (Exception exception1) {
						exception1.printStackTrace();
					}
				}

				ChartFactory.setChartTheme(new StandardChartTheme("JFree/Shadow", true));

				PosMain pos = new PosMain(language == LanguageType.kEnglish ? "Pos On-line System" : "位移在线测量系统");
				pos.pack();
				RefineryUtilities.centerFrameOnScreen(pos);
				pos.setVisible(true);
			}
		});
	}
}
