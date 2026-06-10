package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import entidad.Colegio;
import util.MySqlDBConexion;

public class ColegioModel {

	public int insertaColegio(Colegio obj) {

		int salida = -1;

		Connection conn = null;
		PreparedStatement pstm = null;

		try {

			conn = MySqlDBConexion.getConexion();

			String sql = "INSERT INTO colegio(nombre,ruc,direccion,fechaCreacion,distrito,cantidadAlumnos,estado) VALUES (?,?,?,?,?,?,?)";

			pstm = conn.prepareStatement(sql);

			pstm.setString(1, obj.getNombre());
			pstm.setString(2, obj.getRuc());
			pstm.setString(3, obj.getDireccion());
			pstm.setDate(4, java.sql.Date.valueOf(obj.getFechaCreacion()));
			pstm.setString(5, obj.getDistrito());
			pstm.setInt(6, obj.getCantidadAlumnos());
			pstm.setInt(7, obj.getEstado());

			salida = pstm.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

			try {

				if (pstm != null)
					pstm.close();

				if (conn != null)
					conn.close();

			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}

		return salida;
	}

	public List<Colegio> listaColegio(String nombre, String ruc, String distrito, LocalDate desde, LocalDate hasta) {

		ArrayList<Colegio> lista = new ArrayList<Colegio>();

		Connection conn = null;
		PreparedStatement pstm = null;
		ResultSet rs = null;

		try {

			conn = MySqlDBConexion.getConexion();

			String sql = "SELECT * FROM colegio WHERE "
					+ " nombre LIKE ? AND "
					+ " ( ? = '' OR ruc = ? ) AND "
					+ " ( ? = '' OR distrito = ? ) AND "
					+ " ( ? = '9999-01-01' OR fecha_creacion >= ? ) AND "
					+ " ( ? = '9999-01-01' OR fecha_creacion <= ? ) ";

			pstm = conn.prepareStatement(sql);

			pstm.setString(1, "%" + nombre + "%");

			pstm.setString(2, ruc);
			pstm.setString(3, ruc);

			pstm.setString(4, distrito);
			pstm.setString(5, distrito);

			pstm.setDate(6, java.sql.Date.valueOf(desde));
			pstm.setDate(7, java.sql.Date.valueOf(desde));

			pstm.setDate(8, java.sql.Date.valueOf(hasta));
			pstm.setDate(9, java.sql.Date.valueOf(hasta));

			System.out.println("=================================");
			System.out.println("SQL => " + pstm);
			System.out.println("=================================");

			rs = pstm.executeQuery();

			while (rs.next()) {

				Colegio c = new Colegio();

				c.setIdColegio(rs.getInt("idColegio"));
				c.setNombre(rs.getString("nombre"));
				c.setRuc(rs.getString("ruc"));
				c.setDireccion(rs.getString("direccion"));
				c.setFechaCreacion(rs.getDate("fecha_creacion").toLocalDate());
				c.setDistrito(rs.getString("distrito"));
				c.setCantidadAlumnos(rs.getInt("cantidad_Alumnos"));
				c.setEstado(rs.getInt("estado"));

				lista.add(c);
			}

			System.out.println("Cantidad encontrada: " + lista.size());

		} catch (Exception e) {
			e.printStackTrace();

		} finally {

			try {

				if (rs != null)
					rs.close();

				if (pstm != null)
					pstm.close();

				if (conn != null)
					conn.close();

			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}

		return lista;
	}}