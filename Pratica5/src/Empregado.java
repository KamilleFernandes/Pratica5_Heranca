/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fatec
 */
public class Empregado {
    
    protected String nome;
    protected String endereco;
    protected double salario;
    
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public double getSalario() {
        return salario;
    }
 
    public Empregado (String nome, String endereco, double salario){
        this.nome = nome;
        this.endereco = endereco;
        this.salario = salario;
    }
    
    public void cal_impRenda(){
        if (salario<1800){
            double impRenda = (salario/100)*10; 
        }else{
            double impRenda = (salario/100)*27;
        }
    }
}
