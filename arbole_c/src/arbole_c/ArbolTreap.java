package arbole_c;

//======================================
//IMPLEMENTACIÓN DE ÁRBOL TREAP EN JAVA
//COMENTADO Y EXPLICADO
//======================================

import java.util.Random;

public class ArbolTreap {

 // Objeto Random para generar
 // prioridades aleatorias
 Random random = new Random();

 // ==============================
 // CLASE NODO
 // ==============================
 /*
  * Un Treap combina:
  *
  * 1. BST (Binary Search Tree)
  *    → dato ordenado
  *
  * 2. Heap (Montículo)
  *    → prioridad
  *
  * Cada nodo tiene:
  * - dato
  * - prioridad aleatoria
  * - hijos izquierdo y derecho
  */
 class Nodo {

     int dato;
     int prioridad;

     Nodo izquierda;
     Nodo derecha;

     // Constructor
     public Nodo(int dato) {

         this.dato = dato;

         // Prioridad aleatoria
         this.prioridad =
                 random.nextInt(100);

         izquierda = null;
         derecha = null;
     }
 }

 // Nodo raíz
 Nodo raiz;

 // ==============================
 // ROTACIÓN DERECHA
 // ==============================
 /*
  * Se usa cuando el hijo izquierdo
  * tiene mayor prioridad.
  *
  * Antes:
  *
  *        y
  *       /
  *      x
  *
  * Después:
  *
  *        x
  *         \
  *          y
  */
 Nodo rotacionDerecha(Nodo y) {

     Nodo x = y.izquierda;

     Nodo T2 = x.derecha;

     // Rotación
     x.derecha = y;
     y.izquierda = T2;

     return x;
 }

 // ==============================
 // ROTACIÓN IZQUIERDA
 // ==============================
 /*
  * Se usa cuando el hijo derecho
  * tiene mayor prioridad.
  *
  * Antes:
  *
  *      x
  *       \
  *        y
  *
  * Después:
  *
  *        y
  *       /
  *      x
  */
 Nodo rotacionIzquierda(Nodo x) {

     Nodo y = x.derecha;

     Nodo T2 = y.izquierda;

     // Rotación
     y.izquierda = x;
     x.derecha = T2;

     return y;
 }

 // ==============================
 // INSERTAR
 // ==============================
 /*
  * Inserta como BST normal
  * usando el dato.
  *
  * Luego balancea usando
  * prioridades del Heap.
  */
 Nodo insertar(Nodo raiz, int dato) {

     // Crear nodo si está vacío
     if (raiz == null) {

         Nodo nuevo =
                 new Nodo(dato);

         System.out.println(
                 "Insertado: "
                         + dato
                         + " | Prioridad: "
                         + nuevo.prioridad);

         return nuevo;
     }

     // ======================
     // INSERTAR BST
     // ======================

     // Izquierda
     if (dato < raiz.dato) {

         raiz.izquierda =
                 insertar(
                         raiz.izquierda,
                         dato);

         // Verificar prioridad
         if (raiz.izquierda.prioridad >
                 raiz.prioridad) {

             raiz =
                     rotacionDerecha(
                             raiz);
         }
     }

     // Derecha
     else if (dato > raiz.dato) {

         raiz.derecha =
                 insertar(
                         raiz.derecha,
                         dato);

         // Verificar prioridad
         if (raiz.derecha.prioridad >
                 raiz.prioridad) {

             raiz =
                     rotacionIzquierda(
                             raiz);
         }
     }

     return raiz;
 }

 // ==============================
 // BUSCAR
 // ==============================
 /*
  * Busca igual que un BST.
  */
 boolean buscar(
         Nodo nodo,
         int dato) {

     // No encontrado
     if (nodo == null) {
         return false;
     }

     // Encontrado
     if (dato == nodo.dato) {
         return true;
     }

     // Buscar izquierda
     if (dato < nodo.dato) {

         return buscar(
                 nodo.izquierda,
                 dato);
     }

     // Buscar derecha
     return buscar(
             nodo.derecha,
             dato);
 }

 // ==============================
 // ELIMINAR
 // ==============================
 /*
  * Para eliminar:
  *
  * 1. Buscar nodo
  * 2. Rotarlo hacia abajo
  * 3. Eliminar hoja
  */
 Nodo eliminar(
         Nodo raiz,
         int dato) {

     // Árbol vacío
     if (raiz == null) {
         return null;
     }

     // Buscar nodo
     if (dato < raiz.dato) {

         raiz.izquierda =
                 eliminar(
                         raiz.izquierda,
                         dato);
     }

     else if (dato > raiz.dato) {

         raiz.derecha =
                 eliminar(
                         raiz.derecha,
                         dato);
     }

     // Nodo encontrado
     else {

         // Sin hijo izquierdo
         if (raiz.izquierda == null) {

             return raiz.derecha;
         }

         // Sin hijo derecho
         else if (
                 raiz.derecha == null) {

             return raiz.izquierda;
         }

         // Ambos hijos
         else {

             // Comparar prioridades
             if (raiz.izquierda.prioridad >
                     raiz.derecha.prioridad) {

                 raiz =
                         rotacionDerecha(
                                 raiz);

                 raiz.derecha =
                         eliminar(
                                 raiz.derecha,
                                 dato);
             }

             else {

                 raiz =
                         rotacionIzquierda(
                                 raiz);

                 raiz.izquierda =
                         eliminar(
                                 raiz.izquierda,
                                 dato);
             }
         }
     }

     return raiz;
 }

 // ==============================
 // RECORRIDO INORDEN
 // ==============================
 /*
  * Muestra datos ordenados.
  */
 void inOrden(Nodo nodo) {

     if (nodo != null) {

         inOrden(
                 nodo.izquierda);

         System.out.println(
                 "Dato: "
                         + nodo.dato
                         + " | Prioridad: "
                         + nodo.prioridad);

         inOrden(
                 nodo.derecha);
     }
 }

 // ==============================
 // MAIN
 // ==============================
 public static void main(
         String[] args) {

     // Crear árbol
     ArbolTreap arbol =
             new ArbolTreap();

     // Insertar nodos
     arbol.raiz =
             arbol.insertar(
                     arbol.raiz, 50);

     arbol.raiz =
             arbol.insertar(
                     arbol.raiz, 30);

     arbol.raiz =
             arbol.insertar(
                     arbol.raiz, 70);

     arbol.raiz =
             arbol.insertar(
                     arbol.raiz, 20);

     arbol.raiz =
             arbol.insertar(
                     arbol.raiz, 40);

     arbol.raiz =
             arbol.insertar(
                     arbol.raiz, 60);

     arbol.raiz =
             arbol.insertar(
                     arbol.raiz, 80);

     // Mostrar árbol
     System.out.println(
             "\nRecorrido InOrden:");

     arbol.inOrden(
             arbol.raiz);

     // Buscar elemento
     int buscar = 40;

     if (arbol.buscar(
             arbol.raiz,
             buscar)) {

         System.out.println(
                 "\nEl número "
                         + buscar
                         + " existe.");
     }

     else {

         System.out.println(
                 "\nEl número "
                         + buscar
                         + " NO existe.");
     }

     // Eliminar nodo
     System.out.println(
             "\nEliminando 30...");

     arbol.raiz =
             arbol.eliminar(
                     arbol.raiz,
                     30);

     // Mostrar resultado
     System.out.println(
             "\nÁrbol después de eliminar:");

     arbol.inOrden(
             arbol.raiz);
 }
}