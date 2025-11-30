package es.upm.aled.lab2.kinematics;

import java.util.*;

//TODO: Implemente la clase
public class Segment {

	private double length;
	private double angle;
	private List<Segment> children;
	
	public Segment(double length, double angle) {  //C0nstrUcThor
		
		this.length=length;
		this.angle=angle;
		this.children=new ArrayList<Segment>();
		
	}

	public double getLength() {
		return length;
	}

	public double getAngle() {			
		return angle;
	}

	public List<Segment> getChildren() {
		return children;
	}
	
	public void setAngle(double angle) {
		this.angle=angle;
	}
	
	public void addChild(Segment child) {
		
		if(children.contains(child)) {
			
			System.out.println("No puedes añadir un segmento que ya se encuentra en la lista de hijos");		
		}
		
		else {
		children.add(child);
		}
	}
	
}
