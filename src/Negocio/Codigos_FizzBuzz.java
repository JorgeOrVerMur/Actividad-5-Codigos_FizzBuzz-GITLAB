/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Negocio;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Font;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Plantilla inicial códigos de FizzBuzz
 * @author madarme
 */
public class Codigos_FizzBuzz {
    

    
    int a ;
    int b ;
    int c ;
    //private char [][]matrizFizzBuzz;

    /*
    public Codigos_FizzBuzz() {
    }
    */

    /**
     * Constructor para códigos
     * @param i límite inicial 
     * @param n límite final
     * @param m particiones
     */

    

    public Codigos_FizzBuzz(int a, int b, int c) {
        
        this.a= a;
        this.b = b;
        this.c = c;
        //this.matrizFizzBuzz = matrizFizzBuzz;
    }

    public char[][] consolaFizzBuzz() throws FileNotFoundException, DocumentException {
        int x = 0 ;
        int aux=0;
        
        int contadorCadena= 0; //COTADOR DE LARGO DE COLA DE STRINGS
        int h = 0; //CONTADOR CANTIDAD DE COLUMNAS
        int maxColu=0;
        //int auxliarMatriz= 0;
        
        //int encoladas=0;
        String nuevaCadena = "";
	    
        //NUEVA COLA
        Queue<String> queue2 = new LinkedList<String>();
        String nuevaCadena2 = "";
        
        if (b<=0)
            throw new RuntimeException("Invalid data");
        for (int j = a; j <= b; j++)   //for PARA RECORRER DE i A n
        {
            int m;
            m=c;
            LinkedList<String> queue = new LinkedList<String>();
            
            //int number1 = 12345;
            int number1=j;
            
            String number = String.valueOf(number1);//VOLVER EL NUMERO UNA CADENA
            char[] digits1 = number.toCharArray();//CREAR UN ARRAY DE CARACTERES CON LA CADENA
            //System.out.println("EL ARRAY DE CHAR TIENE "+digits1);
            
            //CONTAR CIFRAS    
            int nn=number1;
            int cifras= 0;    //esta variable es el contador de cifras
            while(nn!=0){             //mientras a nn le queden cifras
                nn = nn/10;         //le quitamos el último dígito
                cifras++;          //sumamos 1 al contador de cifras
            }
            
            int i=0;
            while(i<digits1.length){    //SEPARANDO EN GRUPOS DE m
                
                //SEPARANDO DE A UNO
                if(m==1){
                    
                    char myCharA = digits1[i];
                    String charToStringA = Character.toString(myCharA);
                    
                    queue.add(charToStringA);  
                    i=i+1;
                }
                
                //SEPARANDO DE A DOS
                if(m==2){
                    char myCharA2 = digits1[i];                         //System.out.println("i myCharA2 "+myCharA2);
                    String charToStringA2 = Character.toString(myCharA2);
                    char myCharB2 = digits1[i+1];                       //System.out.println("i myCharB2 "+myCharB2);
                    String charToStringB2 = Character.toString(myCharB2);
                    
                    queue.add(charToStringA2+charToStringB2);   //AGREGANDO A LA COLA
                    i=i+2;
                    //System.out.println("EL ARREGLO VA EN "+i);
                    if(i==(digits1.length-1)){
                        char myCharA21 = digits1[i];               //System.out.println("i "+myCharA21);
                        String charToStringA21 = Character.toString(myCharA21);
                        queue.add(charToStringA21);
                        i=i+1;
                    }
                }
                
                //SEPARANDO EN GRUPOS DE 3 O MAS
                if(m>=3){
                    nuevaCadena="";
                    aux=0;
                    while(aux<m){
                        aux=aux+1;
                        char myCharA3 = digits1[i];
                        String charToStringA3 = Character.toString(myCharA3);       //System.out.println("myCharA3 "+myCharA3);
                        nuevaCadena = nuevaCadena + charToStringA3;                 //System.out.println("nuevaCadena "+nuevaCadena);
                        i=i+1;
                        
                        cifras=cifras-1;                                            //System.out.println("FIN DE BUCLE");
                    }
                    queue.add(nuevaCadena);
                    //encoladas= encoladas+1;
                    
                    nuevaCadena="";
                    if( (cifras-m) < 0 ){
                        
                        while(cifras!=0){
                            char myCharA31 = digits1[i];
                            String charToStringA31 = Character.toString(myCharA31);
                            nuevaCadena = nuevaCadena + charToStringA31;
                            i=i+1;
                            //aux=aux+1;
                            cifras=cifras-1;
                        }
                        queue.add(nuevaCadena);
                        //encoladas= encoladas+1;
                    }
                    
                }
                
            }//FIN DEL WHILE QUE SEPARA EN GRUPOS DE m
            
            
            
            //System.out.println(" ");
            while ((!queue.isEmpty())){
                
                // System.out.println(queue.peek());
                //while(ayuda)
////////////////////////////////////////////////////////////////////////////
String strTest = queue.peek();
int iTest = Integer.parseInt(strTest);
x=iTest;
if (x % 3 == 0 && x % 5 == 0 && x!=0)
{
    //System.out.println(x+"=fizzbuzz ");
    System.out.print("fizzbuzz ");
}else{
    if (x % 3 == 0 && x!=0){
        //System.out.println(x+"=fizz ");
        //System.out.print("fizz ");
        nuevaCadena2=nuevaCadena2+"fizz";
    }else
        if (x % 5 == 0 && x!=0){
            //System.out.println(x+"=buzz ");
            //System.out.print("buzz ");
            nuevaCadena2=nuevaCadena2+"buzz";
        }else{
            //System.out.println(x + " ");
            //System.out.print(x+ " ");
            nuevaCadena2=nuevaCadena2+x;
            
        }
}
queue.remove();
////////////////////////////////////////////////////////////////////////////
//System.out.println("-");
            }
            //System.out.println("-");
            queue2.add(nuevaCadena2); //GUARDANDO CADENAS
            //contadorCadena= contadorCadena + 1;
            nuevaCadena2="";
            
        }//FIN DEL FOR
        
        contadorCadena= (b-a)+1;
        
//CREANDO LA MATRIZ DE n FILAS SIN DEFINIR COLUMNAS
char [][] matriz = new char[contadorCadena][];



//IMPRIMIENDO LA COLA FINAL
while ((!queue2.isEmpty())){  
    
    
    //RECORRIENDO LA COLA
    String cola2=queue2.element();
    queue2.poll();
    //System.out.println(cola2);
    
    /*
    //CREANDO LA MATRIZ DE n FILAS SIN DEFINIR COLUMNAS
    int [][] m = new int[3][];
    */
    //System.out.println("cola2 "+cola2);
    String cadenaFinal = cola2;//Auxiliar de las Cadenas de la cola
    char[] listaChar = cadenaFinal.toCharArray();//CREAR UN ARRAY DE CARACTERES CON LA CADENA
    
    //System.out.println("EL ARRAY DE CHAR TIENE= "+listaChar);
    //System.out.println(listaChar);
    //String cadena="hola";
    //char[] l =cadena.toCharArray();
    
    matriz[h] = new char[listaChar.length];
    
    int masAuxiliar=0;
    while(masAuxiliar!=listaChar.length){
        //System.out.println("listaChar[masAuxiliar] "+h+ " "+masAuxiliar+ " "+ listaChar[masAuxiliar]);
        
        matriz[h][masAuxiliar] = listaChar[masAuxiliar];
        masAuxiliar=masAuxiliar+1;
        
        if(masAuxiliar > maxColu){
            maxColu=masAuxiliar;
        }
        
    }
    
    h= h+1;
}
//System.out.println("Maximo filas "+ contadorCadena+ " Maximo Columnas "+maxColu);



//Mostrar por pantalla los valores que contiene la matriz
System.out.println("valores introducidos:");
for (int i = 0; i < matriz.length; i++) {
    for (int j = 0; j < matriz[i].length; j++) {
        System.out.print(matriz[i][j] + " ");
    }
    System.out.println();
}//FINAL FOR DE LA MATRIZ
        return matriz;
    }

    /*
    public char[][] getMatrizFizzBuzz() {
        return matrizFizzBuzz;
    }
    */
    
    public void imprimirPDF() throws FileNotFoundException, DocumentException {
        int x = 0 ;
        int aux=0;        
        int contadorCadena= 0; //COTADOR DE LARGO DE COLA DE STRINGS
        int h = 0; //CONTADOR CANTIDAD DE COLUMNAS
        int maxColu=0;
        String nuevaCadena = "";
        Queue<String> queue2 = new LinkedList<String>();
        String nuevaCadena2 = "";
	if (b<=0)
	        throw new RuntimeException("Invalid data");
	 for (int j = a; j <= b; j++)   //for PARA RECORRER DE i A n
        {
        int m;
        m=c;
        LinkedList<String> queue = new LinkedList<String>();
        int number1=j;      
        String number = String.valueOf(number1);//VOLVER EL NUMERO UNA CADENA
        char[] digits1 = number.toCharArray();//CREAR UN ARRAY DE CARACTERES CON LA CADENA
        //CONTAR CIFRAS    
            int nn=number1;
            int cifras= 0;    //esta variable es el contador de cifras
            while(nn!=0){             //mientras a nn le queden cifras
                    nn = nn/10;         //le quitamos el último dígito
                   cifras++;          //sumamos 1 al contador de cifras
            } 
        int i=0;
        while(i<digits1.length){    //SEPARANDO EN GRUPOS DE m           
        //SEPARANDO DE A UNO
        if(m==1){                
            char myCharA = digits1[i];               
            String charToStringA = Character.toString(myCharA);

            queue.add(charToStringA);
            i=i+1;
        }        
        //SEPARANDO DE A DOS          
        if(m==2){                                
            char myCharA2 = digits1[i];                         //System.out.println("i myCharA2 "+myCharA2);
            String charToStringA2 = Character.toString(myCharA2);
            char myCharB2 = digits1[i+1];                       //System.out.println("i myCharB2 "+myCharB2);
            String charToStringB2 = Character.toString(myCharB2);              
            queue.add(charToStringA2+charToStringB2);   //AGREGANDO A LA COLA
            i=i+2;    
            if(i==(digits1.length-1)){                                                            
                char myCharA21 = digits1[i];               //System.out.println("i "+myCharA21);
                String charToStringA21 = Character.toString(myCharA21);
                queue.add(charToStringA21);  
                i=i+1;
            }                                                
        }        
        //SEPARANDO EN GRUPOS DE 3 O MAS
        if(m>=3){                       
            nuevaCadena=""; 
            aux=0;
            while(aux<m){
                aux=aux+1;
                char myCharA3 = digits1[i];  
                String charToStringA3 = Character.toString(myCharA3);       //System.out.println("myCharA3 "+myCharA3);
                nuevaCadena = nuevaCadena + charToStringA3;                 //System.out.println("nuevaCadena "+nuevaCadena);
                i=i+1;
                cifras=cifras-1;                                            //System.out.println("FIN DE BUCLE");
            }
            queue.add(nuevaCadena);
            nuevaCadena=""; 
            if( (cifras-m) < 0 ){                    
                while(cifras!=0){
                    char myCharA31 = digits1[i];  
                    String charToStringA31 = Character.toString(myCharA31);
                    nuevaCadena = nuevaCadena + charToStringA31;
                    i=i+1;
                    cifras=cifras-1;
                }
            queue.add(nuevaCadena); //encoladas= encoladas+1;
            }                        
        }
    }//FIN DEL WHILE QUE SEPARA EN GRUPOS DE m
        while ((!queue.isEmpty())){
            String strTest = queue.peek();   
            int iTest = Integer.parseInt(strTest);              
            x=iTest;                        
                if (x % 3 == 0 && x % 5 == 0 && x!=0)
               {
                   //System.out.print("fizzbuzz ");
               }else{
                       if (x % 3 == 0 && x!=0){
                            nuevaCadena2=nuevaCadena2+"fizz";
                       }else 
                            if (x % 5 == 0 && x!=0){ 
                                nuevaCadena2=nuevaCadena2+"buzz";
                            }else{
                                   nuevaCadena2=nuevaCadena2+x;
                            }
                }
            queue.remove();
        }               
    queue2.add(nuevaCadena2); //GUARDANDO CADENAS
    nuevaCadena2="";
        }//FIN DEL FOR
    contadorCadena= (b-a)+1;
    char [][] matriz = new char[contadorCadena][];          
    while ((!queue2.isEmpty())){
        String cola2=queue2.element();
        queue2.poll();
        String cadenaFinal = cola2;
        char[] listaChar = cadenaFinal.toCharArray();            
        matriz[h] = new char[listaChar.length];      
        int masAuxiliar=0;
            while(masAuxiliar!=listaChar.length){
                matriz[h][masAuxiliar] = listaChar[masAuxiliar];
                masAuxiliar=masAuxiliar+1;
                if(masAuxiliar > maxColu){
                    maxColu=masAuxiliar;
                }
            } 
        h= h+1;
    }
        Document documento = new Document();
        FileOutputStream ficheroPdf = new FileOutputStream("respuestas.pdf");
        PdfWriter.getInstance(documento,ficheroPdf);
        documento.open();
        Paragraph titulo = new Paragraph(" Matriz de Char de los numeros_FizzBuzz \n\n",
                FontFactory.getFont("arial",
                        22,
                        Font.BOLD,
                        BaseColor.YELLOW
                        )
        );
         documento.add(titulo);
         titulo.setAlignment(Element.ALIGN_JUSTIFIED);
         int vari=0;
          int auxB=0;          
        // Creamos una tabla
        PdfPTable tabla = new PdfPTable(maxColu);
        vari=maxColu*contadorCadena;  
        
        for (int i = 0; i < matriz.length; i++) { 
            for (int j = 0; j < matriz[i].length; j++) {
                tabla.addCell(matriz[i][j]+"");
                vari=j+1;
                while(vari< maxColu && vari>=matriz[i].length){
                    tabla.addCell(" ");
                    vari++;
                }
            }
        }      
        // Añadimos la tabla al documento
        documento.add(tabla);        
        // Se cierra el documento
        documento.close();
    }
    
    

}
