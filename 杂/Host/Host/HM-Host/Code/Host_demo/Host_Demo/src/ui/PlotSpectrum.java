package ui;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.util.Stack;

import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYDataset;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;
import org.jfree.ui.RefineryUtilities;

public class PlotSpectrum extends PlotSuper 
{
	private static final long serialVersionUID = 1L;	
	
	private XYSeriesCollection seriesCollection;
	public Stack<String> seriesNameStack = new Stack<String>();

	public PlotSpectrum(String str) 
	{
		super(str);
		setContentPane(createPanel());
		pack();
	}
	
	public XYSeries getSeries()
	{
	    if (seriesNameStack.isEmpty()) {
	        return null;
	    }
	    String name = seriesNameStack.pop();
	    return seriesCollection.getSeries(name);
	}
	
	public void returnSeries(XYSeries series)
	{
	    String name = (String) series.getKey();
	    //if (!seriesNameStack.contains(name)) {
	        seriesNameStack.push(name);
	    //}
	}
	
	public Color getSeriesColor(XYSeries series)
	{
	    String name = (String) series.getKey();
	    if (name.equals("Series0")) {
	        return Color.RED.brighter();
	    } else if (name.equals("Series1")) {
	        return Color.BLUE.brighter();
        } else if (name.equals("Series2")) {
            return Color.YELLOW.brighter();
        } else if (name.equals("Series3")) {
            return Color.GREEN.brighter();
        } else if (name.equals("Series4")) {
            return Color.CYAN.brighter();
        } else if (name.equals("Series5")) {
            return Color.ORANGE.brighter();
        } else if (name.equals("Series6")) {
            return Color.MAGENTA.brighter();
        }
	    return null;
	}

	@Override
	protected JFreeChart createChart(XYDataset dataset) 
	{
		JFreeChart chart = super.createChart(dataset);
		XYPlot plot = (XYPlot) chart.getPlot();

		NumberAxis domainAxis = (NumberAxis) plot.getDomainAxis();
		domainAxis.setRange(domainLower, domainUpper);
		domainAxis.setLabel("PixelsIndex(n)");

		NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
		rangeAxis.setRange(rangeLower, rangeUpper);
		rangeAxis.setLabel("Intensity(counts)");

		XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer(true, false);
		plot.setRenderer(renderer);
		
		renderer.setSeriesPaint(0, Color.RED.brighter());
		renderer.setSeriesPaint(1, Color.BLUE.brighter());
		renderer.setSeriesPaint(2, Color.YELLOW.brighter());
		renderer.setSeriesPaint(3, Color.GREEN.brighter());
		renderer.setSeriesPaint(4, Color.CYAN.brighter());
		renderer.setSeriesPaint(5, Color.ORANGE.brighter());
		renderer.setSeriesPaint(6, Color.MAGENTA.brighter());	

		return chart;
	}

	@Override
	protected XYDataset createDataset() 
	{
		seriesCollection = (XYSeriesCollection) super.createDataset();
		
		XYSeries series0 = new XYSeries("Series0");
		XYSeries series1 = new XYSeries("Series1");
		XYSeries series2 = new XYSeries("Series2");
		XYSeries series3 = new XYSeries("Series3");
		XYSeries series4 = new XYSeries("Series4");
		XYSeries series5 = new XYSeries("Series5");
		XYSeries series6 = new XYSeries("Series6");
		
		seriesCollection.addSeries(series0);
		seriesCollection.addSeries(series1);
		seriesCollection.addSeries(series2);
		seriesCollection.addSeries(series3);
		seriesCollection.addSeries(series4);
		seriesCollection.addSeries(series5);
		seriesCollection.addSeries(series6);
		
		seriesNameStack.push("Series6");
		seriesNameStack.push("Series5");
		seriesNameStack.push("Series4");
		seriesNameStack.push("Series3");
		seriesNameStack.push("Series2");
		seriesNameStack.push("Series1");
		seriesNameStack.push("Series0");
		
		return seriesCollection;
	}

	@Override
	protected void resetMenuItem_actionPerformed(ActionEvent e) 
	{
		XYPlot plot = (XYPlot) chartPanel.getChart().getPlot();

		NumberAxis domainAxis = (NumberAxis) plot.getDomainAxis();
		domainAxis.setRange(domainLower, domainUpper);

		NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
		rangeAxis.setRange(rangeLower, rangeUpper);
	}

	public static void main(String[] paramArrayOfString) 
	{
		PlotSpectrum plotSprctrum = new PlotSpectrum("Spectrum");
		RefineryUtilities.centerFrameOnScreen(plotSprctrum);
	}
}
