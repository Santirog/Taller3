package uniandes.dpoo.aerolinea.persistencia;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import uniandes.dpoo.aerolinea.exceptions.AeropuertoDuplicadoException;
import uniandes.dpoo.aerolinea.exceptions.InformacionInconsistenteException;
import uniandes.dpoo.aerolinea.modelo.Aerolinea;
import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Avion;
import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.cliente.ClienteCorporativo;
import uniandes.dpoo.aerolinea.modelo.cliente.ClienteNatural;

/**
 * Esta clase se encarga de la persistencia de la aerolínea, guardando y cargando su información en archivos JSON.
 */
public class PersistenciaAerolineaJson implements IPersistenciaAerolinea
{
    /**
     * Guarda la información de la aerolínea en un archivo JSON.
     * @param archivo El nombre del archivo en el que se guardará la información.
     * @param aerolinea La instancia de la aerolínea que se quiere almacenar.
     * @throws IOException Se lanza esta excepción si hay problemas escribiendo en el archivo.
     */
    public void salvarAerolinea(String archivo, Aerolinea aerolinea) throws IOException
    {
        JSONObject jobject = new JSONObject();

        // Salvar aviones
        JSONArray jAviones = new JSONArray();
        Collection<Avion> aviones = aerolinea.getAviones();
        for (Avion avion : aviones)
        {
            JSONObject jAvion = new JSONObject();
            jAvion.put("nombre", avion.getNombre());
            jAvion.put("capacidad", avion.getCapacidad());
            jAviones.put(jAvion);
        }
        jobject.put("aviones", jAviones);

        // Salvar rutas
        JSONArray jRutas = new JSONArray();
        Collection<Ruta> rutas = aerolinea.getRutas();
        for (Ruta ruta : rutas)
        {
            JSONObject jRuta = new JSONObject();
            jRuta.put("origen", ruta.getOrigen().getCodigo());
            jRuta.put("destino", ruta.getDestino().getCodigo());
            jRuta.put("horaSalida", ruta.getHoraSalida());
            jRuta.put("horaLlegada", ruta.getHoraLlegada());
            jRuta.put("codigoRuta", ruta.getCodigoRuta());
            jRutas.put(jRuta);
        }
        jobject.put("rutas", jRutas);

        // Salvar vuelos
        JSONArray jVuelos = new JSONArray();
        Collection<Vuelo> vuelos = aerolinea.getVuelos();
        for (Vuelo vuelo : vuelos)
        {
            JSONObject jVuelo = new JSONObject();
            jVuelo.put("fecha", vuelo.getFecha());
            jVuelo.put("avion", vuelo.getAvion().getNombre());
            jVuelo.put("ruta", vuelo.getRuta().getCodigoRuta());
            jVuelos.put(jVuelo);
        }
        jobject.put("vuelos", jVuelos);

        // Guardar el archivo JSON
        PrintWriter pw = new PrintWriter(new FileWriter(archivo));
        jobject.write(pw, 2, 0);
        pw.close();
    }

    /**
     * Carga la información de la aerolínea desde un archivo JSON.
     * @param archivo El nombre del archivo que contiene la información.
     * @param aerolinea La instancia de la aerolínea en la que se cargará la información.
     * @throws IOException Se lanza esta excepción si hay problemas leyendo el archivo.
     * @throws InformacionInconsistenteException Se lanza si hay inconsistencias en los datos.
     * @throws  
     */
    public void cargarAerolinea(String archivo, Aerolinea aerolinea) throws IOException, InformacionInconsistenteException
    {
        // Limpiar la información actual de la aerolínea
        aerolinea.getAviones().clear();
        aerolinea.getRutas().clear();
        aerolinea.getVuelos().clear();
        aerolinea.getClientes().clear();

        // Leer el archivo y crear un JSONObject
        String json = leerArchivo(archivo);
        JSONObject raiz = new JSONObject(json);

        // Cargar aviones
        JSONArray jAviones = raiz.getJSONArray("aviones");
        for (int i = 0; i < jAviones.length(); i++)
        {
            JSONObject jAvion = jAviones.getJSONObject(i);
            String nombre = jAvion.getString("nombre");
            int capacidad = jAvion.getInt("capacidad");
            Avion avion = new Avion(nombre, capacidad);
            aerolinea.agregarAvion(avion);
        }

        // Cargar aeropuertos (necesarios para las rutas)
        // Se asume que los aeropuertos se definen en las rutas y no tienen un archivo propio
        Map<String, Aeropuerto> aeropuertos = new HashMap<>();

        // Cargar rutas
        JSONArray jRutas = raiz.getJSONArray("rutas");
        for (int i = 0; i < jRutas.length(); i++)
        {
            JSONObject jRuta = jRutas.getJSONObject(i);
            String codigoOrigen = jRuta.getString("origen");
            String codigoDestino = jRuta.getString("destino");

            // Cargar aeropuertos
            JSONObject jOrigen = jRuta.getJSONObject("origen");
            String nombreOrigen = jOrigen.getString("nombre");
            String ciudadOrigen = jOrigen.getString("ciudad");
            double latOrigen = jOrigen.getDouble("latitud");
            double lonOrigen = jOrigen.getDouble("longitud");
            Aeropuerto origen = null;
			try {
				origen = new Aeropuerto(nombreOrigen, codigoOrigen, ciudadOrigen, latOrigen, lonOrigen);
			} catch (AeropuertoDuplicadoException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            aeropuertos.put(codigoOrigen, origen);

            JSONObject jDestino = jRuta.getJSONObject("destino");
            String nombreDestino = jDestino.getString("nombre");
            String ciudadDestino = jDestino.getString("ciudad");
            double latDestino = jDestino.getDouble("latitud");
            double lonDestino = jDestino.getDouble("longitud");
            Aeropuerto destino = null;
			try {
				destino = new Aeropuerto(nombreDestino, codigoDestino, ciudadDestino, latDestino, lonDestino);
			} catch (AeropuertoDuplicadoException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            aeropuertos.put(codigoDestino, destino);

            String horaSalida = jRuta.getString("horaSalida");
            String horaLlegada = jRuta.getString("horaLlegada");
            String codigoRuta = jRuta.getString("codigoRuta");

            Ruta ruta = new Ruta(origen, destino, horaSalida, horaLlegada, codigoRuta);
            aerolinea.agregarRuta(ruta);
        }

        // Cargar vuelos
        JSONArray jVuelos = raiz.getJSONArray("vuelos");
        for (int i = 0; i < jVuelos.length(); i++)
        {
            JSONObject jVuelo = jVuelos.getJSONObject(i);
            String fecha = jVuelo.getString("fecha");
            String nombreAvion = jVuelo.getString("avion");
            String codigoRuta = jVuelo.getString("ruta");

            Avion avion = null;
            for (Avion a : aerolinea.getAviones()) {
                if (a.getNombre().equals(nombreAvion)) {
                    avion = a;
                    break;
                }
            }

            Ruta ruta = aerolinea.getRuta(codigoRuta);

            if (avion == null || ruta == null) {
                throw new InformacionInconsistenteException("Avión o ruta no encontrados para el vuelo.");
            }

            Vuelo vuelo = new Vuelo(ruta, fecha, avion);
            aerolinea.getVuelos().add(vuelo);
        }
    }

    /**
     * Lee todo el contenido de un archivo de texto y lo retorna en un único String.
     * @param nombreArchivo El nombre del archivo que se va a leer.
     * @return Una cadena con todo el contenido del archivo.
     * @throws IOException Se lanza esta excepción si hay problemas de lectura en el archivo.
     */
    private String leerArchivo(String nombreArchivo) throws IOException
    {
        BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
        String linea = br.readLine();
        String json = "";
        while (linea != null) {
            json += linea;
            linea = br.readLine();
        }
        br.close();
        return json;
    }
}
