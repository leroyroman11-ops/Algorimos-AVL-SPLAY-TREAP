package arbole_c;

//Clase Nodo: representa cada nodo del árbol Splay
class Nodo {

 // Valor almacenado en el nodo
 int dato;

 // Referencias al hijo izquierdo, derecho y padre
 Nodo izquierda, derecha, padre;

 // Constructor del nodo
 public Nodo(int dato) {
     this.dato = dato;

     // Inicialmente no tiene hijos ni padre
     izquierda = derecha = padre = null;
 }
}

//Clase principal del Árbol Splay
public class ArbolSplay {

 // Nodo raíz del árbol
 private Nodo raiz;

 // ============================
 // ROTACIÓN IZQUIERDA
 // ============================
 /*
  * Se utiliza cuando un nodo debe moverse
  * hacia arriba desde el lado derecho.
  */
 private void rotarIzquierda(Nodo x) {

     // y será el hijo derecho de x
     Nodo y = x.derecha;

     if (y != null) {

         // El hijo izquierdo de y pasa a ser
         // hijo derecho de x
         x.derecha = y.izquierda;

         // Si existe hijo izquierdo en y,
         // actualizamos su padre
         if (y.izquierda != null) {
             y.izquierda.padre = x;
         }

         // y toma el padre de x
         y.padre = x.padre;
     }

     // Si x era raíz, y se vuelve raíz
     if (x.padre == null) {
         raiz = y;
     }

     // Si x era hijo izquierdo
     else if (x == x.padre.izquierda) {
         x.padre.izquierda = y;
     }

     // Si x era hijo derecho
     else {
         x.padre.derecha = y;
     }

     // x pasa a ser hijo izquierdo de y
     if (y != null) {
         y.izquierda = x;
     }

     // Se actualiza el padre de x
     x.padre = y;
 }

 // ============================
 // ROTACIÓN DERECHA
 // ============================
 /*
  * Similar a la izquierda,
  * pero en sentido contrario.
  */
 private void rotarDerecha(Nodo x) {

     // y será el hijo izquierdo
     Nodo y = x.izquierda;

     if (y != null) {

         // El hijo derecho de y
         // pasa a ser hijo izquierdo de x
         x.izquierda = y.derecha;

         if (y.derecha != null) {
             y.derecha.padre = x;
         }

         y.padre = x.padre;
     }

     // Si x era raíz
     if (x.padre == null) {
         raiz = y;
     }

     // Si x era hijo izquierdo
     else if (x == x.padre.izquierda) {
         x.padre.izquierda = y;
     }

     // Si era hijo derecho
     else {
         x.padre.derecha = y;
     }

     // x pasa a ser hijo derecho de y
     if (y != null) {
         y.derecha = x;
     }

     // Actualizar padre
     x.padre = y;
 }

 // ============================
 // MÉTODO SPLAY
 // ============================
 /*
  * Hace que el nodo accedido
  * suba hasta convertirse en raíz.
  */
 private void splay(Nodo x) {

     // Mientras no sea raíz
     while (x.padre != null) {

         // ======================
         // CASO ZIG
         // ======================
         /*
          * Ocurre cuando el nodo
          * tiene solo padre.
          */

         if (x.padre.padre == null) {

             // Si es hijo izquierdo
             if (x.padre.izquierda == x) {
                 rotarDerecha(x.padre);
             }

             // Si es hijo derecho
             else {
                 rotarIzquierda(x.padre);
             }
         }

         // ======================
         // CASO ZIG-ZIG IZQUIERDA
         // ======================
         /*
          * Nodo e hijo son izquierdos.
          */

         else if (x.padre.izquierda == x &&
                 x.padre.padre.izquierda == x.padre) {

             rotarDerecha(x.padre.padre);
             rotarDerecha(x.padre);
         }

         // ======================
         // CASO ZIG-ZIG DERECHA
         // ======================
         /*
          * Nodo e hijo son derechos.
          */

         else if (x.padre.derecha == x &&
                 x.padre.padre.derecha == x.padre) {

             rotarIzquierda(x.padre.padre);
             rotarIzquierda(x.padre);
         }

         // ======================
         // CASO ZIG-ZAG
         // ======================
         /*
          * Nodo izquierdo y padre derecho.
          */

         else if (x.padre.izquierda == x &&
                 x.padre.padre.derecha == x.padre) {

             rotarDerecha(x.padre);
             rotarIzquierda(x.padre);
         }

         /*
          * Nodo derecho y padre izquierdo.
          */
         else {

             rotarIzquierda(x.padre);
             rotarDerecha(x.padre);
         }
     }
 }

 // ============================
 // INSERTAR
 // ============================
 /*
  * Inserta un nodo como en un BST,
  * luego aplica Splay.
  */
 public void insertar(int dato) {

     // Crear nodo nuevo
     Nodo nuevo = new Nodo(dato);

     Nodo y = null;
     Nodo x = raiz;

     // Buscar posición
     while (x != null) {

         y = x;

         if (dato < x.dato) {
             x = x.izquierda;
         } else {
             x = x.derecha;
         }
     }

     // Asignar padre
     nuevo.padre = y;

     // Si árbol vacío
     if (y == null) {
         raiz = nuevo;
     }

     // Insertar izquierda
     else if (dato < y.dato) {
         y.izquierda = nuevo;
     }

     // Insertar derecha
     else {
         y.derecha = nuevo;
     }

     // Llevar nodo insertado a raíz
     splay(nuevo);
 }

 // ============================
 // BUSCAR
 // ============================
 /*
  * Busca un valor.
  * Si existe, sube a la raíz.
  */
 public Nodo buscar(int dato) {

     Nodo actual = raiz;

     while (actual != null) {

         // Si encontró el dato
         if (dato == actual.dato) {

             // Llevar a raíz
             splay(actual);

             return actual;
         }

         // Buscar izquierda
         if (dato < actual.dato) {
             actual = actual.izquierda;
         }

         // Buscar derecha
         else {
             actual = actual.derecha;
         }
     }

     // No encontrado
     return null;
 }

 // ============================
 // RECORRIDO INORDEN
 // ============================
 /*
  * Muestra valores ordenados.
  */
 public void inOrden(Nodo nodo) {

     if (nodo != null) {

         inOrden(nodo.izquierda);

         System.out.print(nodo.dato + " ");

         inOrden(nodo.derecha);
     }
 }

 // Mostrar árbol
 public void mostrar() {

     System.out.print("InOrden: ");

     inOrden(raiz);

     System.out.println();
 }

 // ============================
 // MAIN
 // ============================
 public static void main(String[] args) {

     // Crear árbol
     ArbolSplay arbol = new ArbolSplay();

     // Insertar nodos
     arbol.insertar(50);
     arbol.insertar(30);
     arbol.insertar(70);
     arbol.insertar(20);
     arbol.insertar(40);
     arbol.insertar(60);
     arbol.insertar(80);

     System.out.println("Árbol inicial:");
     arbol.mostrar();

     // Buscar nodo
     System.out.println("\nBuscando 40...");

     Nodo encontrado = arbol.buscar(40);

     if (encontrado != null) {
         System.out.println("Nodo encontrado: "
                 + encontrado.dato);
     } else {
         System.out.println("Nodo no encontrado");
     }

     System.out.println("\nÁrbol después del Splay:");
     arbol.mostrar();
 }
}
