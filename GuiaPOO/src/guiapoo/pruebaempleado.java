
package guiapoo;
import javax.swing.JOptionPane;

public class pruebaempleado {
    public static void main(String[] args){
        Empleado emp = new Empleado();
        Profesor pro = new Profesor();
        
        JOptionPane.showMessageDialog(null,"Ejecutandose la clase empleado");
        emp.ingresodatos();
        emp.mostrardatos();
        
        JOptionPane.showMessageDialog(null,"Ejecutando la clase profesor");
        pro.ingreso2();
        pro.mostrar2();
    }
}
