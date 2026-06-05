import javax.swing.JOptionPane;
public class
Canavar {
    public int mesafe;
    public int saglikpuani;
    public int atakpuani;

    Canavar(int i, int i1){
        this.mesafe=0;
        this.atakpuani=1;
        this.saglikpuani=10;
    }

    Canavar(int mesafe,int atak,int saglik){
        this.mesafe=mesafe;
        this.saglikpuani=saglik;
        this.atakpuani=atak;
    }


    //Override
    public int getMesafe(){
        return mesafe;
    }
    //Override
    public int getSaglikpuani(){
        return saglikpuani;
    }
    //Override
    public int getAtakpuani(){
        return atakpuani;
    }

    public void olum() { if (saglikpuani <= 0) { System.out.println("Canavar öldü!");
        JOptionPane.showMessageDialog(null, "💀 Canavar öldü!"); }
    }

    public boolean olduMu() { return saglikpuani <= 0; }

}
