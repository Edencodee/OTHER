package ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;

import org.jfree.chart.ChartColor;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.data.xy.XYDataset;
import org.jfree.data.xy.XYSeriesCollection;
import org.jfree.ui.ApplicationFrame;
import org.jfree.ui.RectangleInsets;
import org.jfree.ui.RefineryUtilities;

public class PlotSuper extends ApplicationFrame {
	private static final long serialVersionUID = 1L;

	protected ChartPanel chartPanel;           //Chart panel
	protected boolean mouseDragged = false;    //Mouse events

	
	//Defines the initial value of the axis range of the chart 定义图表的坐标轴范围的初始值
    protected double domainLower = 0.0001;             // X 轴的下限
    protected double domainUpper = 2495.9999;          // X 轴的上限
    protected double rangeLower = 0.0001;              // Y 轴的下限     
    protected double rangeUpper = 999.999;             // Y 轴的上限
	
	public PlotSuper(String title) {
		super(title);
		// TODO Auto-generated constructor stub		
	}
	
	public JPanel getPanel() {
		return chartPanel;
	}
	
	// Sets the visibility of the domain and range axes 设置域轴和范围轴的可见性
	public void setDomainAxisVisible(boolean val) {
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		NumberAxis domainAxis = (NumberAxis) plot.getDomainAxis();
		domainAxis.setVisible(val);
	}
	
	public void setRangeAxisVisible(boolean val) {
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
		rangeAxis.setVisible(val);
	}
	
	// Sets the offset of the axes relative to the chart boundary 设置坐标轴相对于图表边界的偏移量
	public void setAxisOffset(double top, double left, double bottom, double right) {
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		plot.setAxisOffset(new RectangleInsets(top, left, bottom, right));
	}
	
	public double getDomainAxisLower() {
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		NumberAxis domainAxis = (NumberAxis) plot.getDomainAxis();
		return domainAxis.getLowerBound();
	}

	//Gets axis boundaries 获取坐标轴界限
	public double getDomainAxisUpper() {
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		NumberAxis domainAxis = (NumberAxis) plot.getDomainAxis();
		return domainAxis.getUpperBound();
	}
	
	public double getRangeAxisUpper() {
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
		return rangeAxis.getUpperBound();
	}
	
	public double getRangeAxisLower() {
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
		return rangeAxis.getLowerBound();
	}
	
	
	//Sets the axis bounds 设置坐标轴界限
	public void setDomainAxisLower(double val) {
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		NumberAxis domainAxis = (NumberAxis) plot.getDomainAxis();
		domainAxis.setLowerBound(val);
	}

	public void setDomainAxisUpper(double val) {
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		NumberAxis domainAxis = (NumberAxis) plot.getDomainAxis();
		domainAxis.setUpperBound(val);
	}
	
	public void setRangeAxisLower(double val) {
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
		rangeAxis.setLowerBound(val);
	}

	public void setRangeAxisUpper(double val) {
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
		NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
		rangeAxis.setUpperBound(val);
	}
	
	
	//Sets the axis range 设置坐标轴范围
	public void setRangeAxis(double low, double up) 
    {
        XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
        NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
        rangeAxis.setRange(low, up);
        
        rangeLower = low;
        rangeUpper = up;
    }
	
	public void setDomainAxis(double low, double up) 
    {
        XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();
        NumberAxis domainAxis = (NumberAxis) plot.getDomainAxis();
        domainAxis.setRange(low, up);
        
        domainLower = low;
        domainUpper = up;
    }
	

	public JPanel createPanel() {
		JFreeChart localJFreeChart = createChart(createDataset());
		chartPanel = new ChartPanel(localJFreeChart);

		// Add popup menu "Reset"
		JPopupMenu popupMenu = chartPanel.getPopupMenu();
		popupMenu.addSeparator();
		JMenuItem resetMenuItem = new JMenuItem("Reset");
		resetMenuItem.setActionCommand("RESET");
		resetMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetMenuItem_actionPerformed(e);
			}
		});
		popupMenu.add(resetMenuItem);
		chartPanel.setPopupMenu(popupMenu);
		
		chartPanel.addMouseMotionListener(new MouseMotionListener() {

			@Override
			public void mouseDragged(MouseEvent e) {
				// TODO Auto-generated method stub
				mouseDragged = true;
//				System.out.println("mouseDragged");
			}

			@Override
			public void mouseMoved(MouseEvent e) {
				// TODO Auto-generated method stub
			}
		});

		return chartPanel;
	}
	
	
	protected void resetMenuItem_actionPerformed(ActionEvent e) {
	}
	
	protected XYDataset createDataset() {
		XYSeriesCollection seriesCollection = new XYSeriesCollection();
		return seriesCollection;
	}
	
	
	protected JFreeChart createChart(XYDataset dataset) {
		JFreeChart chart = ChartFactory.createXYLineChart(null, null, null, dataset, PlotOrientation.VERTICAL, false, true, false);

		XYPlot plot = (XYPlot) chart.getPlot();

		plot.setAxisOffset(new RectangleInsets(20D, 10D, 20D, 10D));

		plot.setBackgroundPaint(ChartColor.WHITE);
		plot.setRangeGridlinePaint(ChartColor.GRAY);
		plot.setDomainGridlinePaint(ChartColor.GRAY);

		return chart;
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PlotSuper plotSuper = new PlotSuper("Super");
		RefineryUtilities.centerFrameOnScreen(plotSuper);
	}

}
