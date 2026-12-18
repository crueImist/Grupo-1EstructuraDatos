/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package avance1;

/**
 *
 * @author Manny
 */
public class Cinta {
    
    
    public ColaMaterial materiaAleatorio(int max, int fabrica) {
        ColaMaterial material = new ColaMaterial();
        int contador = 0;
        
        while (contador != max) {
            int numeroAleatorio;
            
            if (fabrica == 1) {
                numeroAleatorio = (int) (Math.random() * 10) + 1;
            }else {
                 numeroAleatorio = (int) (Math.random() * 6) + 1;
            }
                
            switch (numeroAleatorio) {
                case 1:
                case 7:
                case 8:
                    material.encolar("Motor de Lujo", 500);
                    break;
                case 2:
                    material.encolar("Motor Deportivo", 2000);
                    break;
                case 3:
                case 9:
                case 10:
                    material.encolar("Carroceria", 500);
                    break;
                case 4:
                    material.encolar("Carroceria especial", 800);
                    break;
                case 5:
                    material.encolar("Llantas deportivas", 2000);
                    break;
                case 6:
                    material.encolar("Llantas de Trabajo", 800);
                    break;    

                default:
                    throw new AssertionError();
            }
            ++contador;
        }
        return material;

    }
}
