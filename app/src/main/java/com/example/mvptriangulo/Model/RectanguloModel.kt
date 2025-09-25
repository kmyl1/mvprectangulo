package com.example.mvptriangulo.Model
import com.example.mvptriangulo.Contract.RectanguloContract;

class RectanguloModel:RectanguloContract.rectanguloModell{
    override fun calcularArea(lado1:Float,lado2:Float): Float {
        val area:Float=lado1*lado2;
        return area;
    }

    override fun calcularPerimetro(lado1: Float, lado2: Float): Float {
        val per:Float=2*(lado1+lado2);
        return per;
    }

    override fun verificarRectangulo(lado1: Float, lado2: Float):Boolean {
        if (lado1!=lado2){
            return true;
        }
        else{
            return false;
        }
    }
}