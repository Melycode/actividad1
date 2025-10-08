public class Main {
    public static void main(String [] args){ // Datos ejercicio 1
        // Datos de libro, videojuego, película y álbum de música.
        String ejercicio1 = "EJERCICIO 1";
        String libro = "Cien años de soledad";
        int fechalibro = 1967;
        double preciolibro = 1.5;

        String pelicula = "Inception";
        int fechapelicula = 2017;
        double preciopelicula = 2.0;

        String videojuego = "The Legend of Zelda";
        int fechavideojuego = 2017;
        double preciovideojuego = 2.5;

        String musica = "Thriller";
        int fechamusica = 1982;
        double preciomusica = 1.0;

        // Vamos a mostrar el tìtulo , año y precio de los libros, videos, musicas, pelìculas
        System.out.println( "----------------------------------" );
        System.out.println(  ejercicio1);
        System.out.println( libro + " ("+ fechalibro + ")" + " " + preciolibro + " €/dìa");
        System.out.println( pelicula + " ("+ fechapelicula + ")" + " " + preciopelicula + " €/dìa");
        System.out.println( videojuego +  " ("+ fechavideojuego + ")" +      " " + preciovideojuego + "  €/dìa");
        System.out.println( musica +  " ("+ fechamusica + ")" +       " " + preciomusica + " €/dìa");


        // Datos ejercicio 2: calcular los ingresos totales de un dìa
        String ejercicio2 = "EJERCICIO 2";
        int cantidadlibrocomprado = 6;
        int cantidadpeliculacomprado = 4;
        int cantidadvideojuegocomprado = 2;
        int cantidadmusicacomprado = 5;

        double ingresosdeldìa = (double) (preciolibro + preciopelicula + preciovideojuego + preciomusica);
        double ingresostotalesdìa = (double) (preciolibro * cantidadlibrocomprado) + ( preciomusica * cantidadmusicacomprado) + ( preciopelicula * cantidadpeliculacomprado) + (preciovideojuego * cantidadvideojuegocomprado);

        // Mostrar ingresos totales
        System.out.println( "----------------------------------" );
        System.out.println(  ejercicio2);
        System.out.println( "Ingresos totales " + ingresostotalesdìa + " €");

        // Datos ejercicio 3: aplicar descuento a algùn producto
        String ejercicio3 = "EJERCICIO 3";
        String articulo = "The Legend of Zelda";
        int unidades = 5;
        double subtotal = (preciovideojuego * unidades) ;
        int descuento= 10;
        double descuentoproducto = (double) (subtotal * 10)/100 ;
        double totaldescuento = subtotal - descuentoproducto;

        // Mostrar artículo,unidades, subtotal, descuento y total
        System.out.println( "----------------------------------" );
        System.out.println(  ejercicio3);
        System.out.println( "Unidades: " + unidades);
        System.out.println( "Subtotal: " + subtotal + " €");
        System.out.println( "Descuento " + descuento + " %");
        System.out.println( "Total " + totaldescuento + " €");


        // Datos ejercicio 4: calcular precio medio de los artìculos disponibles
        System.out.println( "----------------------------------" );
        String ejercicio4 = "EJERCICIO 4";
        double preciomedio = (double) (preciovideojuego + preciolibro+ preciomusica+ preciopelicula) / 4;

        // Mostrar el precio medio de los artìculos disponibles
        System.out.println( ejercicio4 );
        System.out.println( "Precio medio: " +  preciomedio + " €");


        // Datos ejercicio 5: calcular el % de artículos alquilados de cada tipo
        String ejercicio5 = "EJERCICIO 5";
        int totalunidades = (cantidadlibrocomprado + cantidadmusicacomprado + cantidadpeliculacomprado + cantidadvideojuegocomprado);
        double porcentajelibros = (cantidadlibrocomprado * 100) / totalunidades;
        double porcentamusica= (cantidadmusicacomprado * 100) / totalunidades;
        double porcentajepelicula = (cantidadpeliculacomprado * 100) / totalunidades;
        double porcentajevideojuego = (cantidadvideojuegocomprado* 100) / totalunidades;

        // Mostrar total artículos, Libros, películas, videojuegos, música
        System.out.println( "----------------------------------" );
        System.out.println( ejercicio5 );
        System.out.println( "Libros: " +  porcentajelibros + " %");
        System.out.println( "Pelìculas: " +  porcentajepelicula+ " %");
        System.out.println( "Videojuegos: " +  porcentajevideojuego+ " %");
        System.out.println( "Mùsica: " +  porcentamusica + " %");
    }
}