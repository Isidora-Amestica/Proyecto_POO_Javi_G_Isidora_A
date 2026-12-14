package cl.rutapet.rutapet.dao;

import cl.rutapet.rutapet.model.Traslado;
import cl.rutapet.rutapet.model.TrasladoAereo;
import cl.rutapet.rutapet.model.TrasladoTerrestre;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class TrasladoDAO {

    public void insertar(Traslado traslado) throws SQLException {
        String sql = "INSERT INTO traslado (codigo, rut_cliente, nombre_mascota, especie, peso_kg, ciudad_destino, tipo_traslado, distancia_km, tipo_vehiculo, horas_vuelo, tamano_jaula, costo_total, estado) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, traslado.getCodigo());
            ps.setString(2, traslado.getRutCliente());
            ps.setString(3, traslado.getNombreMascota());
            ps.setString(4, traslado.getEspecie());
            ps.setDouble(5, traslado.getPesoKg());
            ps.setString(6, traslado.getCiudadDestino());
            ps.setString(7, traslado.getTipoTraslado());

            if (traslado instanceof TrasladoTerrestre tt) {
                ps.setInt(8, tt.getDistanciaKm());
                ps.setString(9, tt.getTipoVehiculo());
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.VARCHAR);
            } else if (traslado instanceof TrasladoAereo ta) {
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.VARCHAR);
                ps.setInt(10, ta.getHorasVuelo());
                ps.setString(11, ta.getTamanoJaula());
            }

            ps.setInt(12, traslado.getCostoTotal());
            ps.setString(13, traslado.getEstado());
            ps.executeUpdate();
        }
    }

    public List<Traslado> listarTodos() throws SQLException {
        List<Traslado> lista = new ArrayList<>();
        String sql = "SELECT t.*, c.nombre_completo FROM traslado t LEFT JOIN cliente c ON t.rut_cliente = c.rut ORDER BY t.codigo";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String tipo = rs.getString("tipo_traslado");
                Traslado traslado;
                if ("Aereo".equalsIgnoreCase(tipo) || "Aéreo".equalsIgnoreCase(tipo)) {
                    traslado = new TrasladoAereo(
                            rs.getString("codigo"),
                            rs.getString("rut_cliente"),
                            rs.getString("nombre_mascota"),
                            rs.getString("especie"),
                            rs.getDouble("peso_kg"),
                            rs.getString("ciudad_destino"),
                            rs.getString("estado"),
                            rs.getInt("horas_vuelo"),
                            rs.getString("tamano_jaula")
                    );
                } else {
                    traslado = new TrasladoTerrestre(
                            rs.getString("codigo"),
                            rs.getString("rut_cliente"),
                            rs.getString("nombre_mascota"),
                            rs.getString("especie"),
                            rs.getDouble("peso_kg"),
                            rs.getString("ciudad_destino"),
                            rs.getString("estado"),
                            rs.getInt("distancia_km"),
                            rs.getString("tipo_vehiculo")
                    );
                }
                traslado.setCostoTotal(rs.getInt("costo_total"));
                traslado.setNombreCliente(rs.getString("nombre_completo"));
                lista.add(traslado);
            }
        }
        return lista;
    }

    public void actualizarEstado(String codigo, String nuevoEstado) throws SQLException {
        String sql = "UPDATE traslado SET estado = ? WHERE codigo = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setString(2, codigo);
            ps.executeUpdate();
        }
    }

    public void eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM traslado WHERE codigo = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        }
    }

    public boolean existeCodigo(String codigo) throws SQLException {
        String sql = "SELECT 1 FROM traslado WHERE codigo = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}