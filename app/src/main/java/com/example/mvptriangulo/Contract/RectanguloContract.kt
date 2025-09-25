package com.example.mvptriangulo.Contract

class RectanguloContract {
    interface rectanguloModell{
        fun calcularArea(lado1:Float,lado2:Float):Float;
        fun calcularPerimetro(lado1:Float,lado2:Float):Float;
        fun verificarRectangulo(lado1:Float,lado2:Float):Boolean;

    }
    interface rectanguloPresenter{
        fun calcularArea(lado1:Float,lado2:Float);
        fun calcularPerimetro(lado1:Float,lado2:Float);
    }
    interface rectanguloVista{
        fun showArea(area:Float);
        fun showPerimetro(perimetro:Float);
        fun showError();
    }
}