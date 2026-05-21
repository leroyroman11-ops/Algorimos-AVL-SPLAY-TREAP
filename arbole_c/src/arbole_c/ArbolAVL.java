package arbole_c;

//======================================
//IMPLEMENTACIÓN DE ÁRBOL AVL EN JAVA
//COMENTADO Y EXPLICADO
//======================================

public class ArbolAVL {

 // ==============================
 // CLASE NODO
 // ==============================
 /*
  * Representa cada nodo del árbol.
  * Guarda:
  * - dato
  * - hijos izquierdo y derecho
  * - altura del nodo
  */
 class Nodo {

     int dato;
     int altura;

     Nodo izquierda;
     Nodo derecha;

     // Constructor
     public Nodo(int dato) {
         this.dato = dato;

         // Todo nodo nuevo empieza
         // con altura 1
         altura = 1;

         izquierda = null;
         derecha = null;
     }
 }

 // Nodo raíz del árbol
 Nodo raiz;

 // ==============================
 // OBTENER ALTURA
 // ==============================
 /*
  * Retorna la altura del nodo.
  * Si es null, retorna 0.
  */
 int altura(Nodo nodo) {

     if (nodo == null) {
         return 0;
     }

     return nodo.altura;
 }

 // ==============================
 // OBTENER BALANCE
 // ==============================
 /*
  * Balance = altura izquierda
  *         - altura derecha
  *
  * Si:
  * 0  -> balanceado
  * 1  -> aceptable
  * -1 -> aceptable
  * >1 o <-1 -> desbalanceado
  */
 int obtenerBalance(Nodo nodo) {

     if (nodo == null) {
         return 0;
     }

     return altura(nodo.izquierda)
             - altura(nodo.derecha);
 }

 // ==============================
 // ROTACIÓN DERECHA
 // ==============================
 /*
  * Caso LL (Izquierda-Izquierda)
  *
  *        y
  *       /
  *      x
  *     /
  *    T1
  *
  * Después:
  *
  *        x
  *         \
  *          y
  */
 Nodo rotacionDerecha(Nodo y) {

     // x será el hijo izquierdo
     Nodo x = y.izquierda;

     // Subárbol temporal
     Nodo T2 = x.derecha;

     // Rotación
     x.derecha = y;
     y.izquierda = T2;

     // Actualizar alturas
     y.altura = Math.max(
             altura(y.izquierda),
             altura(y.derecha)) + 1;

     x.altura = Math.max(
             altura(x.izquierda),
             altura(x.derecha)) + 1;

     // Nueva raíz
     return x;
 }

 // ==============================
 // ROTACIÓN IZQUIERDA
 // ==============================
 /*
  * Caso RR (Derecha-Derecha)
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

     // Actualizar alturas
     x.altura = Math.max(
             altura(x.izquierda),
             altura(x.derecha)) + 1;

     y.altura = Math.max(
             altura(y.izquierda),
             altura(y.derecha)) + 1;

     return y;
 }

 // ==============================
 // INSERTAR
 // ==============================
 /*
  * Inserta un nodo en AVL.
  * Primero como BST normal,
  * luego balancea.
  */
 Nodo insertar(Nodo nodo, int dato) {

     // Árbol vacío
     if (nodo == null) {
         return new Nodo(dato);
     }

     // Insertar izquierda
     if (dato < nodo.dato) {

         nodo.izquierda =
                 insertar(nodo.izquierda, dato);
     }

     // Insertar derecha
     else if (dato > nodo.dato) {

         nodo.derecha =
                 insertar(nodo.derecha, dato);
     }

     // No duplicados
     else {
         return nodo;
     }

     // Actualizar altura
     nodo.altura = 1 + Math.max(
             altura(nodo.izquierda),
             altura(nodo.derecha));

     // Obtener balance
     int balance =
             obtenerBalance(nodo);

     // ==========================
     // CASO LL
     // ==========================
     if (balance > 1 &&
             dato < nodo.izquierda.dato) {

         return rotacionDerecha(nodo);
     }

     // ==========================
     // CASO RR
     // ==========================
     if (balance < -1 &&
             dato > nodo.derecha.dato) {

         return rotacionIzquierda(nodo);
     }

     // ==========================
     // CASO LR
     // ==========================
     if (balance > 1 &&
             dato > nodo.izquierda.dato) {

         nodo.izquierda =
                 rotacionIzquierda(
                         nodo.izquierda);

         return rotacionDerecha(nodo);
     }

     // ==========================
     // CASO RL
     // ==========================
     if (balance < -1 &&
             dato < nodo.derecha.dato) {

         nodo.derecha =
                 rotacionDerecha(
                         nodo.derecha);

         return rotacionIzquierda(nodo);
     }

     return nodo;
 }

 // ==============================
 // BUSCAR
 // ==============================
 /*
  * Busca un elemento en el árbol.
  */
 boolean buscar(Nodo nodo, int dato) {

     // Si llegó al final
     if (nodo == null) {
         return false;
     }

     // Si encontró
     if (nodo.dato == dato) {
         return true;
     }

     // Buscar izquierda
     if (dato < nodo.dato) {
         return buscar(
                 nodo.izquierda, dato);
     }

     // Buscar derecha
     return buscar(
             nodo.derecha, dato);
 }

 // ==============================
 // RECORRIDO INORDEN
 // ==============================
 /*
  * Muestra datos ordenados.
  */
 void inOrden(Nodo nodo) {

     if (nodo != null) {

         inOrden(nodo.izquierda);

         System.out.print(
                 nodo.dato + " ");

         inOrden(nodo.derecha);
     }
 }

 // ==============================
 // MAIN
 // ==============================
 public static void main(String[] args) {

     // Crear árbol
     ArbolAVL arbol =
             new ArbolAVL();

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

     // Mostrar recorrido
     System.out.println(
             "Recorrido InOrden:");

     arbol.inOrden(arbol.raiz);

     // Buscar elemento
     int buscar = 40;

     if (arbol.buscar(
             arbol.raiz, buscar)) {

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
 }
}
