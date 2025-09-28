/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package szincserelo;

/**
 *
 * @author Diak
 */
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
        

public class Controller implements ActionListener {
    private MainFrame mainFrm;
    
    public Controller(){
        start();
    }
    
    private void start() {
            
        
        mainFrm = new MainFrame();
        mainFrm.setVisible(true);
        
        mainFrm.getRedBtn().addActionListener(this);
        mainFrm.getYellowBtn().addActionListener(this);
        mainFrm.getBlueBtn().addActionListener(this);
        mainFrm.getGreenBtn().addActionListener(this);
        mainFrm.getDefaultBtn().addActionListener (this);
        mainFrm.getExitBtn().addActionListener (this);
    }
    
    public void actionPerformed (ActionEvent event) {
    
        if(event.getSource() == mainFrm.getRedBtn() ) {
        
            mainFrm.getCenterPnl().setBackground (Color.red);
        }
        
        
    
        if(event.getSource() == mainFrm.getYellowBtn() ) {
        
            mainFrm.getCenterPnl().setBackground (Color.yellow);
        }
        if(event.getSource() == mainFrm.getBlueBtn() ) {
        
            mainFrm.getCenterPnl().setBackground (Color.blue);
        }
        if(event.getSource() == mainFrm.getGreenBtn() ) {
        
            mainFrm.getCenterPnl().setBackground (Color.green);
        }
        if(event.getSource() == mainFrm.getDefaultBtn() ) {
        
            mainFrm.getCenterPnl().setBackground (Color.white);
        }
      
        
        else if( event.getSource() == mainFrm.getExitBtn() ) {
    
        System.exit(0);
        }
    }
}
