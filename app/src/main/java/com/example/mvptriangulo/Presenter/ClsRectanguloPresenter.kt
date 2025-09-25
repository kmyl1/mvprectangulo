package com.example.mvptriangulo.Presenter
import com.example.mvptriangulo.Contract.RectanguloContract;
import com.example.mvptriangulo.Model.RectanguloModel;

class ClsRectanguloPresenter(private val vista: RectanguloContract.rectanguloVista):
    RectanguloContract.rectanguloPresenter {
        private val modelo: RectanguloContract.rectanguloModell=RectanguloModel();

    override fun calcularArea(lado1:Float, lado2:Float){
        if(modelo.verificarRectangulo(lado1,lado2)){
            val a=modelo.calcularArea(lado1,lado2);
            vista.showArea(a);
        }
        else{
            vista.showError();
        }
    }

    override fun calcularPerimetro(lado1:Float,lado2:Float){
        if(modelo.verificarRectangulo(lado1,lado2))
        {
            val per=modelo.calcularPerimetro(lado1,lado2);
            vista.showPerimetro(per);
        }
        else{
            vista.showError();
        }
    }

}