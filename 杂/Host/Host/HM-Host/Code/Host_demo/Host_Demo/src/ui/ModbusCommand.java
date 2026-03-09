package ui;

import ui.ModbusCommand.CmdType;
public class ModbusCommand {
	
	
      public static String[] modbusCmd = {
			
			//04H
			"01 04 00 00 00 02 71 CB",//1
			"01 04 00 02 00 01 90 0A",//2
			"01 04 00 03 00 01 C1 CA",//3
			"01 04 00 04 00 01 70 0B",//4
			"01 04 00 05 00 01 21 CB",//5
			"01 04 00 06 00 01 D1 CB",//6
			"01 04 00 07 00 02 C0 0A",//7
			"01 04 00 09 00 01 E1 C8",//8
			"01 04 00 0A 00 01 11 C8",//9
			"01 04 00 0B 00 01 40 08",//10
			"01 04 00 0C 00 01 F1 C9",//11
			"01 04 00 0D 00 01 A0 09",//12
			"01 04 00 0E 00 01 50 09",//13
			"01 04 00 0F 00 02 41 C8",//14
			"01 04 00 11 00 02 21 CE",//15
			"01 04 00 13 00 02 80 0E",//16
			"01 04 00 15 00 02 60 0F",//17
			"01 04 00 17 00 02 C1 CF",//18
			"01 04 00 19 00 02 A0 0C",//19
			
		    "01 10 00 00 00 01 02 00 00 A6 50",//20
		    "01 10 00 00 00 01 02 00 01 67 90",//21
			"01 10 00 02 00 01 02 00 00 A7 B2",//22
			"01 10 00 02 00 01 02 00 01 66 72",//23
			"01 10 00 02 00 01 02 00 02 26 73",//24
			"01 10 00 03 00 01 02 00 00 A6 63",//25
			"01 10 00 03 00 01 02 00 01 67 A3",//26
			"01 10 00 04 00 01 02 00 00 A7 D4",//27
			"01 10 00 04 00 01 02 00 01 66 14",//28
			"01 10 00 05 00 01 02 00 00 A6 05",//29
			"01 10 00 05 00 01 02 00 01 67 C5",//30
			"01 10 00 06 00 01 02 00 00 A6 36",//31
			"01 10 00 06 00 01 02 00 01 67 F6",//32
			"01 10 00 06 00 01 02 00 02 27 F7",//33
			"01 10 00 06 00 01 02 00 03 E6 37",//34
			"01 10 00 07 00 02 04 xx xx xx xx xx xx",       //35
			"01 10 00 09 00 01 02 00 01 67 09",//36
			"01 10 00 09 00 01 02 00 02 27 08",//37
			"01 10 00 09 00 01 02 00 03 E6 C8",//38
			"01 10 00 0A 00 01 02 00 00 A6 FA",//39
			"01 10 00 0A 00 01 02 00 01 67 3A",//40
			"01 10 00 0A 00 01 02 00 02 27 3B",//41
			"01 10 00 0A 00 01 02 00 03 E6 FB",//42
			"01 10 00 0A 00 01 02 00 04 A7 39",//43
			"01 10 00 0B 00 01 02 xx xx xx xx",             //44
			"01 10 00 0C 00 01 02 00 00 A6 9C",//45
			"01 10 00 0C 00 01 02 00 01 67 5C",//46
			"01 10 00 0C 00 01 02 00 02 27 5D",//47
			"01 10 00 0D 00 01 02 00 00 A7 4D",//48
			"01 10 00 0D 00 01 02 00 01 66 8D",//49
			"01 10 00 0E 00 01 02 00 01 66 BE",//50
			"01 10 00 0E 00 01 02 00 00 A7 7E",//51
			"01 10 00 0F 00 02 04 00 00 46 EA",//52
			"01 10 00 11 00 02 04 xx xx xx xx xx xx",       //53
			"01 10 00 13 00 02 04 xx xx xx xx xx xx",       //54
			"01 10 00 15 00 02 04 xx xx xx xx xx xx",       //55
			"01 10 00 17 00 02 04 xx xx xx xx xx xx",       //56
			"01 10 00 19 00 02 04 25 80 00 00 38 2D",//57
			"01 10 00 19 00 02 04 4B 00 00 00 25 2D",//58
			"01 10 00 19 00 02 04 96 00 00 00 1F 41",//59
			"01 10 00 19 00 02 04 E1 00 00 00 04 F5",//60
			"01 10 00 19 00 02 04 C2 00 00 01 CE B1",//61
			"01 10 00 19 00 02 04 E8 00 00 03 47 68",//62
			"01 10 00 19 00 02 04 A1 20 00 07 51 3D",//63
			"01 10 00 01 00 01 02 00 00 A7 81", //64
		};
		
		
	  public  static String[] cmdName = {
			"GetDist",
			"GetMode",
			"GetNPN",  //add
			"GetNONC1",
			"GetNONC2",//add
			"GetOutput",
			"GetDiff",
			"GetInput",
			"GetDelay",
			"GetDelayT",
			"GetDisp",
			"GetKeep",
			"GetScreen",
			"GetOffs",
			"GetQ1Thres1",
			"GetQ1Thres2",
			"GetQ2Thres1",//add
			"GetQ2Thres2",//add
			"GetBps",
			
			
			//10H
			"non-contiune output",//add
			"contiune output",//add
			"Standar",
			"Hi-Speed",
			"Hi-Precision",
			"NPN-Output",//add
			"PNP-Output",//add
			"NO1",
			"NC1",
			"NO2",//add
			"NC2",//add
			"Gen-Out",
			//"Limit-Out",
			"1PTeach",//add
			"2PTeach",//add
			"3PTeach",//add
			"Diff",
			"SetZero-In",
			"Cali-In",
			"StopLaser-In",
			"NoDelay",
			"OnDelay",
			"OffDelay",
			"OnOffDelay",
			"OnePulse",
			"DelayTime",
			"Normal-Disp",
			"Reverse-Disp",
			"Offset-Disp",
			"KeepOn",
			"KeepOff",
			"TimerOff",
			"AlwaysOn",
			"SetZero",
			"Q1Threshold1",
			"Q1Threshold2",
			"Q2Threshold1",//add
			"Q2Threshold2",//add
			"9600-BPS",
			"19200-BPS",//add
			"38400-BPS",
			"57600-BPS",//add
			"115200-BPS",
			"256000-BPS",
			"500000-BPS",
			"Reset"
		};
		
		public static String[] cmdNameCn = {
	        "获取-距离",
	        "获取-工作模式",
	        "获取-输出模式",//add
	        "获取-常开常闭1",
	        "获取-常开常闭2",//add
	        "获取-检测输出",
	        "获取-应差",
	        "获取-外部输入",
	        "获取-输出定时",
	        "获取-定时时间",
	        "获取-显示模式",
	        "获取-保持",
	        "获取-息屏选择",
	        "获取-调零值",
	        "获取-Q1阈值1",
	        "获取-Q1阈值2",
	        "获取-Q2阈值1",//add
	        "获取-Q2阈值2",//add
	        "获取-波特率",
	        
	        
	        
	        
	        
	        "不连续输出",//add
	        "连续输出", //add
	        "标准模式",
	        "高速模式",
	        "高精度模式",
	        "NPN输出",//add
	        "PNP输出",//add
	        "常开1",
	        "常闭1",
	        "常开2",//add
	        "常闭2",//add
	        "通常检测-输出",
	        "一点教导",//add
	        "二点教导",//add
	        "三点教导",//add
	        "应差",
	        "调零-输入",
	        "教导-输入",
	        "停止激光-输入",
	        "无延时",
	        "开延时",
	        "闭延时",
	        "开闭延时",
	        "单脉冲",
	        "延时时间",
	        "常规显示",
	        "反转显示",
	        "偏移显示",
	        "保持开",
	        "保持关",
	        "定时熄屏",
	        "常亮",
	        "调零",
	        "Q1阈值1", 
	        "Q1阈值2",
	        "Q2阈值1",//add
	        "Q2阈值2",//add
	        "9600-波特率",
	        "19200-波特率",//add
	        "38400-波特率",
	        "57600-波特率",//add
	        "115200-波特率",
	        "256000-波特率",
	        "500000-波特率",
	        "复位"
	    };
		
		
		public enum CmdType {
			kGetPos,
			kSetZero,
			kSetDir,
			kSetMod,
			kSetOfs,
			kSetIntT,
			kSetFits,
			kAdjust,
			kReset
		};
		public static CmdType cmdType = CmdType.kGetPos;

		
		public enum ModbusCmdType {
			kGetDist,
			kGetMode,
			kGetNPN,//add
			kGetNONC,
			kGetNONC2,//add
			kGetOutput,
			kGetDiff,
			kGetInput,
			kGetDelay,
			kGetDelayT,
			kGetDisp,
			kGetKeep,
			kGetScreen,
			kGetOffs,
			kGetThres1,
			kGetThres2,
			kGetQ2Thres1,//add
			kGetQ2Thres2,//add
			kGetBps,
			
			kSetNonContiuneOutput,//add
			kSetContiuneOutput,//add
			kSetStandar,
			kSetHiSpeed,
			kSetHiPrecision,
			kSetNPN,//add
			kSetPNP,//add
			kSetNO1,
			kSetNC1,
			kSetNO2,//add
			kSetNC2,//add
			kSetGenOut,
			//kSetLimitOut,
			k1PTeach,//add
			k2PTeach,//add
			k3PTeach,//add
			kSetDiff,
			kSetSetZeroIn,
			kSetCaliIn,
			kSetStopLaserIn,
			kSetNoDelay,
			kSetOnDelay,
			kSetOffDelay,
			kSetOnOffDelay,
			kSetOnePulse,
			kSetDelayTime,
			kSetNormalDisp,
			kSetReverseDisp,
			kSetOffsetDisp,
			kSetKeepOn,
			kSetKeepOff,
			kSetTimerOff,
			kSetAlwaysOn,
			kSetSetZero,
			kSetQ1Threshold1,
			kSetQ1Threshold2,
			kSetQ2Threshold1,//add
			kSetQ2Threshold2,//add
			kSet9600BPS,
			kSet19200BPS,//add
			kSet38400BPS,
			kSet57600BPS,//add
			kSet115200BPS,
			kSet256000BPS,
			kSet500000BPS,
			kSetReset
		};
		
		// 循环检验计算表
		// uchCRCHi 数组用于 CRC 计算的高位部分
		public static byte[] auchCRCHi = { (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0,
				(byte) 0x80, (byte) 0x41, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1,
				(byte) 0x81, (byte) 0x40 };

		// auchCRCLo 数组用于 CRC 计算的低位部分
		public static byte[] auchCRCLo = { (byte) 0x00, (byte) 0xC0, (byte) 0xC1, (byte) 0x01, (byte) 0xC3, (byte) 0x03,
				(byte) 0x02, (byte) 0xC2, (byte) 0xC6, (byte) 0x06, (byte) 0x07, (byte) 0xC7, (byte) 0x05, (byte) 0xC5,
				(byte) 0xC4, (byte) 0x04, (byte) 0xCC, (byte) 0x0C, (byte) 0x0D, (byte) 0xCD, (byte) 0x0F, (byte) 0xCF,
				(byte) 0xCE, (byte) 0x0E, (byte) 0x0A, (byte) 0xCA, (byte) 0xCB, (byte) 0x0B, (byte) 0xC9, (byte) 0x09,
				(byte) 0x08, (byte) 0xC8, (byte) 0xD8, (byte) 0x18, (byte) 0x19, (byte) 0xD9, (byte) 0x1B, (byte) 0xDB,
				(byte) 0xDA, (byte) 0x1A, (byte) 0x1E, (byte) 0xDE, (byte) 0xDF, (byte) 0x1F, (byte) 0xDD, (byte) 0x1D,
				(byte) 0x1C, (byte) 0xDC, (byte) 0x14, (byte) 0xD4, (byte) 0xD5, (byte) 0x15, (byte) 0xD7, (byte) 0x17,
				(byte) 0x16, (byte) 0xD6, (byte) 0xD2, (byte) 0x12, (byte) 0x13, (byte) 0xD3, (byte) 0x11, (byte) 0xD1,
				(byte) 0xD0, (byte) 0x10, (byte) 0xF0, (byte) 0x30, (byte) 0x31, (byte) 0xF1, (byte) 0x33, (byte) 0xF3,
				(byte) 0xF2, (byte) 0x32, (byte) 0x36, (byte) 0xF6, (byte) 0xF7, (byte) 0x37, (byte) 0xF5, (byte) 0x35,
				(byte) 0x34, (byte) 0xF4, (byte) 0x3C, (byte) 0xFC, (byte) 0xFD, (byte) 0x3D, (byte) 0xFF, (byte) 0x3F,
				(byte) 0x3E, (byte) 0xFE, (byte) 0xFA, (byte) 0x3A, (byte) 0x3B, (byte) 0xFB, (byte) 0x39, (byte) 0xF9,
				(byte) 0xF8, (byte) 0x38, (byte) 0x28, (byte) 0xE8, (byte) 0xE9, (byte) 0x29, (byte) 0xEB, (byte) 0x2B,
				(byte) 0x2A, (byte) 0xEA, (byte) 0xEE, (byte) 0x2E, (byte) 0x2F, (byte) 0xEF, (byte) 0x2D, (byte) 0xED,
				(byte) 0xEC, (byte) 0x2C, (byte) 0xE4, (byte) 0x24, (byte) 0x25, (byte) 0xE5, (byte) 0x27, (byte) 0xE7,
				(byte) 0xE6, (byte) 0x26, (byte) 0x22, (byte) 0xE2, (byte) 0xE3, (byte) 0x23, (byte) 0xE1, (byte) 0x21,
				(byte) 0x20, (byte) 0xE0, (byte) 0xA0, (byte) 0x60, (byte) 0x61, (byte) 0xA1, (byte) 0x63, (byte) 0xA3,
				(byte) 0xA2, (byte) 0x62, (byte) 0x66, (byte) 0xA6, (byte) 0xA7, (byte) 0x67, (byte) 0xA5, (byte) 0x65,
				(byte) 0x64, (byte) 0xA4, (byte) 0x6C, (byte) 0xAC, (byte) 0xAD, (byte) 0x6D, (byte) 0xAF, (byte) 0x6F,
				(byte) 0x6E, (byte) 0xAE, (byte) 0xAA, (byte) 0x6A, (byte) 0x6B, (byte) 0xAB, (byte) 0x69, (byte) 0xA9,
				(byte) 0xA8, (byte) 0x68, (byte) 0x78, (byte) 0xB8, (byte) 0xB9, (byte) 0x79, (byte) 0xBB, (byte) 0x7B,
				(byte) 0x7A, (byte) 0xBA, (byte) 0xBE, (byte) 0x7E, (byte) 0x7F, (byte) 0xBF, (byte) 0x7D, (byte) 0xBD,
				(byte) 0xBC, (byte) 0x7C, (byte) 0xB4, (byte) 0x74, (byte) 0x75, (byte) 0xB5, (byte) 0x77, (byte) 0xB7,
				(byte) 0xB6, (byte) 0x76, (byte) 0x72, (byte) 0xB2, (byte) 0xB3, (byte) 0x73, (byte) 0xB1, (byte) 0x71,
				(byte) 0x70, (byte) 0xB0, (byte) 0x50, (byte) 0x90, (byte) 0x91, (byte) 0x51, (byte) 0x93, (byte) 0x53,
				(byte) 0x52, (byte) 0x92, (byte) 0x96, (byte) 0x56, (byte) 0x57, (byte) 0x97, (byte) 0x55, (byte) 0x95,
				(byte) 0x94, (byte) 0x54, (byte) 0x9C, (byte) 0x5C, (byte) 0x5D, (byte) 0x9D, (byte) 0x5F, (byte) 0x9F,
				(byte) 0x9E, (byte) 0x5E, (byte) 0x5A, (byte) 0x9A, (byte) 0x9B, (byte) 0x5B, (byte) 0x99, (byte) 0x59,
				(byte) 0x58, (byte) 0x98, (byte) 0x88, (byte) 0x48, (byte) 0x49, (byte) 0x89, (byte) 0x4B, (byte) 0x8B,
				(byte) 0x8A, (byte) 0x4A, (byte) 0x4E, (byte) 0x8E, (byte) 0x8F, (byte) 0x4F, (byte) 0x8D, (byte) 0x4D,
				(byte) 0x4C, (byte) 0x8C, (byte) 0x44, (byte) 0x84, (byte) 0x85, (byte) 0x45, (byte) 0x87, (byte) 0x47,
				(byte) 0x46, (byte) 0x86, (byte) 0x82, (byte) 0x42, (byte) 0x43, (byte) 0x83, (byte) 0x41, (byte) 0x81,
				(byte) 0x80, (byte) 0x40 };

		public static short modbusCrc16(byte[] msg, int length) {
			byte uchCRCHi = (byte) 0xFF;
			byte uchCRCLo = (byte) 0xFF;
			int msgIdx = 0;

			if (msg.length < length) {
				return -1;
			}
			if (length > 50) {
				return -1;
			}

			while (length-- > 0) {
				int uIndex = ((uchCRCLo ^ msg[msgIdx++]) & 0xff);
				uchCRCLo = (byte) (uchCRCHi ^ auchCRCHi[uIndex]);
				uchCRCHi = auchCRCLo[uIndex];
			}
			return (short) (uchCRCHi << 8 | uchCRCLo);
		}
			    

}
