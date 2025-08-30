package com.guerra.dtoactividad4;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Martín_Guerra
 */
public class DTOactividad4 {

    public static void main(String[] args) {
        Producto prod1 = new Producto("8393", "Monitor", "Samsung", 300000);
        Producto prod2 = new Producto("4545", "Teclado", "Noga", 103000);
        Producto prod3 = new Producto("4444", "Mouse", "Logitech", 76000);
        
        ProductoRecord record1 = new ProductoRecord(prod1);
        ProductoRecord record2 = new ProductoRecord(prod2);
        ProductoRecord record3 = new ProductoRecord(prod3);
        
        List<ProductoRecord> listaRecord = new ArrayList<>();
        listaRecord.add(record1);
        listaRecord.add(record2);
        listaRecord.add(record3);
        
        System.out.println("Lista de ProductoRecord");
        for(ProductoRecord prodRec: listaRecord){
            System.out.println(prodRec);
        }
    }
}
