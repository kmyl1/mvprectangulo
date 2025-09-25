package com.example.mvptriangulo.View
import com.example.mvptriangulo.Contract.RectanguloContract;

class ClsRectanguloView: RectanguloContract.rectanguloVista {
    private lateinit var presenter:RectanguloContract.rectanguloPresenter;

    fun setPresenter(presentador: RectanguloContract.rectanguloPresenter){
        presenter=presentador;
    }
    fun inicio(){
        var op: Int;
        do{
            println("Menu de opciones:");
            println("0. Salir")
            println("1. Calcular area");
            println("2. Calcular perimetro:");
            op=readln().toInt();
            if(op in 1..2){
                println("-Menu--");
                println("Introduzca el lado 1 del rectangulo:");
                val lado1=readln().toFloat();
                println("Introduzca el lado 2 del rectangulo:");
                val lado2=readln().toFloat();

                when (op){
                    1->presenter.calcularArea(lado1,lado2);
                    2->presenter.calcularPerimetro(lado1, lado2);
                }
            }
            else if(op!=0){
                println("Invalido")
            }
        }while(op!=0)
        println("Saliendo...");


    }
    override fun showArea(area: Float){
        println("El area del rectangulo es: $area m2");
    }
    override fun showPerimetro(perimetro:Float){
        println("El perimetro del rectangulo es: $perimetro");
    }
    override fun showError(){
        println("El rectangulo no es valido segun sus lados");
    }
}