package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Timer;

import gnu.io.CommPortIdentifier;
import gnu.io.SerialPort;
import ui.PosMain.SerialComn;


public class ScanDevice {
	// private List<String> foundAddresses;

	// 从机地址选择操作
	public static void addressSelection() {
		String selectedAddress = (String) PosMain.addressComboBox.getSelectedItem();
		System.out.println("address has updated: " + selectedAddress);
		System.out.println("cmd has updated!");
		// updateModbusCommands(selectedAddress); // 更新命令数组
		updateModbusCmd(selectedAddress);
		
		
	}
	


	public static void refreshDevices() {
	    PosMain.devicePanel.removeAll(); 
	    if(!PosMain.serials.isEmpty()){
	    	 for (String address : PosMain.foundAddresses) {
	 	    	//String portName = (String)PosMain.portComboBox.getSelectedItem();
	 	    	//SerialComn.Device device = new SerialComn.Device(address);
	 	    	//PosMain.devicePanel.add(device);
	 	    	PosMain.devicePanel.add(Box.createRigidArea(new Dimension(0, 5))); 
	 	    }
	    }else{
	    	PosMain.devicePanel.removeAll(); 
	    }
	   
	    PosMain.devicePanel.revalidate(); 
	    PosMain.devicePanel.repaint(); 
	}
	

	/* update modbuscommand */
	public static void updateModbusCmd(String newAddress) {
		for (int i = 0; i < ModbusCommand.modbusCmd.length; i++) {
			String[] cmdParts = ModbusCommand.modbusCmd[i].split(" ");
			cmdParts[0] = newAddress;
			if (i == 34 || i == 43 || i == 52 || i == 53|| i == 54|| i == 55) {
				ModbusCommand.modbusCmd[i] = String.join(" ", cmdParts);
				continue;
			}
			byte[] commandBytes = new byte[cmdParts.length - 2];
			for (int j = 0; j < commandBytes.length; j++) {
				commandBytes[j] = (byte) Integer.parseInt(cmdParts[j], 16); 
			}
			byte[] crc = calculateCRC(commandBytes);

			// 更新 CRC 校验位
			cmdParts[cmdParts.length - 2] = String.format("%02X", crc[0]); 
			cmdParts[cmdParts.length - 1] = String.format("%02X", crc[1]); 
			ModbusCommand.modbusCmd[i] = String.join(" ", cmdParts); 
		}
		updateCommandLabels(); 
	}

	public static void updateCommandLabels() {
		// 更新每个 CmdClass
		for (int i = 0; i < PosMain.cmdList.size(); i++) {
			PosMain.cmdList.get(i).updateCommand(ModbusCommand.modbusCmd[i]); // 更新命令内容
		}
	}

	
	
	/* add Device */
	public static void addDevice(SerialPort serialPort) {
		String inputValue = PosMain.addressTextField.getText().trim();
		if (inputValue.isEmpty()) {
			showError("输入不能为空，请输入一个有效的地址！");
			return;
		}
		if (inputValue.startsWith("0x")) {
			inputValue = inputValue.substring(2);
		}
		int address = Integer.parseInt(inputValue, 16);
		SerialPort port = serialPort;
		getDevice(address, port);
		refreshAddressList(port);
		addressSelection();
	}

	/* get devices based on the address */
	private static void getDevice(int address, SerialPort serialPort) {
		try {
			if (serialPort == null) {
				showError("未找到串口，请先选择串口!");
				return;
			}
			//获取serial对象
			String portName = (String) PosMain.portComboBox.getSelectedItem();
			SerialComn serial=PosMain.SerialComn.getSerialComnByPortName(portName);
			
			OutputStream output = serialPort.getOutputStream();
			InputStream input = serialPort.getInputStream();
			byte[] request = createModbusRequest(address);
			output.write(request);
			output.flush();
			byte[] response = new byte[20];
			int bytesRead = readResponse(input, response);
			printResponse(response, bytesRead);
			if (isValidResponse(response, bytesRead, address)) {
				String addressStr = String.format("%02X", address);
				// 检查地址是否已存在
				if (!PosMain.foundAddresses.contains(addressStr)) {
					PosMain.foundAddresses.add(addressStr);
					//添加设备
					PosMain.SerialComn.Device device =serial.new Device(serial,addressStr);
					serial.devices.add(device);
					PosMain.devicePanel.add(device);
					PosMain.addressComboBox.addItem(addressStr);
					showMessage("添加设备地址成功");
					PosMain.cfgTabbedPane.setSelectedIndex(1);
					// addressSelection();
				} else {
					showMessage("地址已存在，无需再添加");
					PosMain.cfgTabbedPane.setSelectedIndex(1);
				}

			} else {
				showError("没有找到该地址下的设备");
			}
			refreshAddressList(serialPort);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/* auto get devices address */
	public static void autoScanDevices(SerialPort serialPort) {
		
		PosMain.SerialComn.devices.clear();
		PosMain.foundAddresses.clear();
		//获取serial对象
		 String portName = (String) PosMain.portComboBox.getSelectedItem();
		 SerialComn serial=PosMain.SerialComn.getSerialComnByPortName(portName);
		// 重置进度条
		PosMain.progressBar.setValue(0); // 重置进度条
		// 使用 Timer 定时更新进度条
		Timer timer = new Timer(1, null); // 每1毫秒更新一次
		timer.start();

		new Thread(() -> {
			try {
				if (serialPort == null) {
					showError("未找到串口，请先选择串口!");
					PosMain.comSelectButton.setText("自动获取设备地址");
					return;
				}
				PosMain.addressComboBox.removeAllItems();
				OutputStream output = serialPort.getOutputStream();
				InputStream input = serialPort.getInputStream();
				
				for (int address = 1; address <= 10; address++) {
					byte[] request = createModbusRequest(address);
					output.write(request);
					output.flush();
					byte[] response = new byte[20];
					int bytesRead = readResponse(input, response);
					if (isValidResponse(response, bytesRead, address)) {
						String addressStr = String.format("%02X", address);
						if (!PosMain.foundAddresses.contains(addressStr)) {
							PosMain.foundAddresses.add(addressStr);
							//添加设备
							PosMain.SerialComn.Device device =serial.new Device(serial,addressStr);
							serial.devices.add(device);
							PosMain.devicePanel.add(device);
							PosMain.addressComboBox.addItem(addressStr);
							// addressSelection();
						}
					}

					// 更新进度条
					PosMain.progressBar.setValue(address);
					//Thread.sleep(5); // 模拟延迟
				}
				showMessage("设备扫描完成");
				PosMain.cfgTabbedPane.setSelectedIndex(1);
				PosMain.comSelectButton.setText("自动获取设备地址");
				PosMain.progressBar.setString(" ");
				PosMain.progressBar.setValue(0); 
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
	            timer.stop(); 
	        }
		}).start(); 
	}

	/* refresh addressList */
	// 刷新地址列表
	public static void refreshAddressList(SerialPort serialPort) {
		List<String> currentAddresses = getCurrentAddresses();
		for (String addressStr : currentAddresses) {
			int address = Integer.parseInt(addressStr, 16);
			if (!scanDevice(address, serialPort)) {
				PosMain.addressComboBox.removeItem(addressStr); // 从下拉列表中移除未响应的地址
				PosMain.foundAddresses.remove(addressStr); // 从已找到的地址列表中移除
				System.out.println("Device address: " + addressStr + " not found, removed.");
			}
		}
	}

	private static List<String> getCurrentAddresses() {
		List<String> currentAddresses = new ArrayList<String>();
		for (int i = 0; i < PosMain.foundAddresses.size(); i++) {
			// System.out.println("Device:" + PosMain.foundAddresses.get(i));
			currentAddresses.add(PosMain.foundAddresses.get(i));
		}
		return currentAddresses;
	}

	/* scan devices */
	// 刷新地址列表时进行设备扫描
	private static boolean scanDevice(int address, SerialPort serialPort) {
		try {
			if (serialPort == null) {
				System.out.println("Error: Failed to connect to COM14.");
				return false; 
			}
			OutputStream output = serialPort.getOutputStream();
			InputStream input = serialPort.getInputStream();
			byte[] request = createModbusRequest(address);
			output.write(request);
			output.flush();
			byte[] response = new byte[20];
			int bytesRead = readResponse(input, response);
			return isValidResponse(response, bytesRead, address);

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	/* printf response for check */
	private static void printResponse(byte[] response, int bytesRead) {
		System.out.print("rx: ");
		for (int i = 0; i < bytesRead; i++) {
			System.out.printf("%02X ", response[i]);
		}
		System.out.println(); 
	}

	private static boolean isValidResponse(byte[] response, int bytesRead, int address) {
		/* response[4] is the device address */
		return bytesRead > 0 && response[4] == address;
	}

	/* create modbusrequest based on the address */
	private static byte[] createModbusRequest(int address) {
		byte[] request = new byte[] { (byte) address, 0x04, 0x00, 0x02, 0x00, 0x01 };
		byte[] crc = calculateCRC(request);
		byte[] modbusRequest = new byte[request.length + 2];
		System.arraycopy(request, 0, modbusRequest, 0, request.length);
		System.arraycopy(crc, 0, modbusRequest, request.length, crc.length);
		/*
		 * 打印 modbusRequest System.out.print("Modbus Request: "); for (byte b :
		 * modbusRequest) { // modbusRequest System.out.printf("%02X ", b); 
		 * } System.out.println(); 
		 */
		return modbusRequest;
	}

	/* read response */
	private static int readResponse(InputStream input, byte[] response) throws Exception {
		int bytesRead = input.read(response);
		long startTime = System.currentTimeMillis();
		long timeout = 1; // 1毫秒超时

		while (bytesRead < response.length) {
			int count = input.read(response, bytesRead, response.length - bytesRead);
			if (count == -1)
				break;
			bytesRead += count;
			if (System.currentTimeMillis() - startTime > timeout) {
				// System.out.println("超时，停止读取");
				break;
			}
		}
		return bytesRead;
	}

	/* info */
	private static void showMessage(String message) {
		JOptionPane.showMessageDialog(null, message, "信息", JOptionPane.INFORMATION_MESSAGE);
	}

	private static void showError(String message) {
		JOptionPane.showMessageDialog(null, message, "错误", JOptionPane.ERROR_MESSAGE);
	}

	/* CRC code calculation */
	public static byte[] calculateCRC(byte[] data) {
		int crc = 0xFFFF; // 初始值

		for (byte b : data) {
			crc ^= (b & 0xFF); // 与当前字节异或
			for (int i = 0; i < 8; i++) { 
				if ((crc & 0x0001) != 0) {
					crc = (crc >> 1) ^ 0xA001; // CRC 多项式
				} else {
					crc >>= 1;
				}
			}
		}
		return new byte[] { (byte) (crc & 0xFF), (byte) ((crc >> 8) & 0xFF) };
	}

}
