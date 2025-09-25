package com.example.mvptriangulo;
import com.example.mvptriangulo.View.ClsRectanguloView;
import com.example.mvptriangulo.Presenter.ClsRectanguloPresenter;

fun main() {
    print("Calculadora de Rectangulos");
    val vista=ClsRectanguloView();
    val presenter= ClsRectanguloPresenter(vista);
    vista.setPresenter(presenter);
    vista.inicio();
}