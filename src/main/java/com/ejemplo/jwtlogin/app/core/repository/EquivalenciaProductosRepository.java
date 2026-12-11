package com.ejemplo.jwtlogin.app.core.repository;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import com.ejemplo.jwtlogin.dto.model.equivalenciaProductos.EquivalenciaProductosResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ejemplo.jwtlogin.dto.model.equivalenciaProductos.EquivalenciaProductosRequest;

@Repository
public class EquivalenciaProductosRepository {

    @Autowired
    @Qualifier("lolfarJdbcTemplate")
    private JdbcTemplate jdbcTemplate;


	public String save(EquivalenciaProductosRequest t) {
		String sql = "EXEC sp_bart_catalogo_precio_equivalencia_save ?,?,?";
		try {
			return jdbcTemplate.queryForObject(sql,
					new Object[] { t.getCodpro(), t.getProductosId(), t.getPresentacionesId() }, String.class);
		} catch (Exception e) {
			// puedes loguear y devolver un JSON vacío o relanzar una excepción custom
			return "{}";
		}
	}

    public String deleteproducto(String codigo) {
        String sql = "EXEC sp_bart_catalogo_precio_equivalencia_delete_codpro ?";
        try {
            return jdbcTemplate.queryForObject(sql, new Object[] { codigo }, String.class);
        } catch (Exception e) {
            // puedes loguear y devolver un JSON vacío o relanzar una excepción custom
            return "{}";
        }
    }

	public String delete(UUID equivalenciaProductosId) {
		String sql = "EXEC sp_bart_catalogo_precio_equivalencia_delete ?";
		try {
			return jdbcTemplate.queryForObject(sql, new Object[] { equivalenciaProductosId }, String.class);
		} catch (Exception e) {
			// puedes loguear y devolver un JSON vacío o relanzar una excepción custom
			return "{}";
		}
	}

	/*public String load() {
		String sql = "EXEC sp_bart_catalogo_precio_equivalencia_listar";
		List<String> result = jdbcTemplate.queryForList(sql, String.class);
		// Une todas las filas en un solo JSON
		List<String> cleaned = result.stream()
				.map(r -> r.startsWith("[") && r.endsWith("]") ? r.substring(1, r.length() - 1) : r).collect(Collectors.toList());

		return "{\"productos_equivalencia\":[" + String.join(",", cleaned) + "]}";
	}*/

    public List<EquivalenciaProductosResponse> loadEquivalencias() {

        String sql = "EXEC sp_bart_catalogo_precio_equivalencia_listar";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            EquivalenciaProductosResponse r = new EquivalenciaProductosResponse();

            r.setEquivalenciaProductosId(UUID.fromString(rs.getString("equivalencia_productos_id")));
            r.setCodpro(rs.getString("codpro"));
            r.setStkfra(rs.getInt("stkfra"));
            r.setDespro(rs.getString("lolfar_producto"));
            r.setDeslab(rs.getString("lolfar_laboratorio"));
            r.setDesgen(rs.getString("lolfar_generico"));
            r.setPrecioLolfar(rs.getDouble("precio_lolfar"));
            r.setProductosId(rs.getString("productos_id"));
            r.setPresentacionesId(rs.getString("presentaciones_id"));
            r.setPresentacion(rs.getString("presentacion"));
            r.setKairosProducto(rs.getString("kairos_producto"));
            r.setKairosLaboratorio(rs.getString("kairos_laboratorio"));
            r.setKairosGenerico(rs.getString("kairos_generico"));
            r.setPrecioKairosPVF(rs.getDouble("precio_kairos_pvf"));
            r.setPrecioKairosPPS(rs.getDouble("precio_kairos_pps"));
            r.setEstaequi(rs.getString("estaequi"));

            return r;
        });
    }



    public String loadKairos() {
		String sql = "EXEC sp_bart_catalogo_precio_equivalencia_listar_productos_kairos";
		List<String> result = jdbcTemplate.queryForList(sql, String.class);
		// Une todas las filas en un solo JSON
		List<String> cleaned = result.stream()
				.map(r -> r.startsWith("[") && r.endsWith("]") ? r.substring(1, r.length() - 1) : r).collect(Collectors.toList());

		return "{\"productos\":[" + String.join(",", cleaned) + "]}";
	}
	
	public String loadLolfar() {
		String sql = "EXEC sp_bart_catalogo_precio_equivalencia_listar_productos_lolfar";
		List<String> result = jdbcTemplate.queryForList(sql, String.class);
		// Une todas las filas en un solo JSON
		List<String> cleaned = result.stream()
				.map(r -> r.startsWith("[") && r.endsWith("]") ? r.substring(1, r.length() - 1) : r).collect(Collectors.toList());

		return "{\"productos\":[" + String.join(",", cleaned) + "]}";
	}
	
	public String loadPrecios() {
		String sql = "EXEC sp_bart_catalogo_precio_equivalencia_precios_listar";
		List<String> result = jdbcTemplate.queryForList(sql, String.class);
		// Une todas las filas en un solo JSON
		List<String> cleaned = result.stream()
				.map(r -> r.startsWith("[") && r.endsWith("]") ? r.substring(1, r.length() - 1) : r).collect(Collectors.toList());

		return "{\"productos\":[" + String.join(",", cleaned) + "]}";
	}
	

}
