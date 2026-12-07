package com.hachimakidev.envioya.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.hachimakidev.envioya.database.ConexionDB;
import com.hachimakidev.envioya.model.Envio;
import com.hachimakidev.envioya.model.EnvioInternacional;
import com.hachimakidev.envioya.model.EnvioNacional;

public class EnvioDAO {
    
    public ArrayList<Envio> obtenerTodo(){
        ArrayList<Envio> listaEnvios = new ArrayList<>();

        String sql = "SELECT * FROM envios";

        try (Connection c = ConexionDB.tenerConexion();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String tipo = rs.getString("tipo");
                    String destinatario = rs.getString("destinatario");
                    int tarifa_base = rs.getInt("tarifa_base");
                    int peso_kg = rs.getInt("peso_kg");

                    if(tipo.equals("NACIONAL")){
                        int distancia_km = rs.getInt("distancia_km");
                        boolean es_fragil = rs.getInt("es_fragil") == 1;
                        listaEnvios.add(new EnvioNacional(id, destinatario, tarifa_base, peso_kg, distancia_km, es_fragil));
                    }else if (tipo.equals("INTERNACIONAL")){
                        int dias_estimados = rs.getInt("dias_estimados");
                        int impuesto_aduana = rs.getInt("impuesto_aduana");
                        listaEnvios.add(new EnvioInternacional(id, destinatario, tarifa_base, peso_kg, dias_estimados, impuesto_aduana));
                    }
                }
        } catch (Exception e) {
            System.out.println("error al cargar los datos" + e.getMessage());
        }
        return listaEnvios;
    }
    
    public void actualizar(Envio envio){
        String sql = "UPDATE envios SET tipo = ?, destinatario = ?, tarifa_base = ?, peso_kg = ?, distancia_km = ?, es_fragil =  ?, dias_estimados = ?, impuesto_aduana = ? WHERE id = ?";

        try (Connection c = ConexionDB.tenerConexion();
            PreparedStatement ps = c.prepareStatement(sql)){

                ps.setString(1, envio.getTipo());
                ps.setString(2, envio.getDestinatario());
                ps.setInt(3, envio.getTarifaBase());
                ps.setInt(4, envio.getPesoKg());

                if(envio instanceof EnvioNacional en){
                    ps.setInt(5, en.getDistanciaKm());
                    ps.setInt(6, en.isEsFragil() ? 1 :0);
                    ps.setNull(7, java.sql.Types.INTEGER);
                    ps.setNull(8, java.sql.Types.INTEGER);
                }else if (envio instanceof EnvioInternacional ei){
                    ps.setNull(5, java.sql.Types.INTEGER);
                    ps.setNull(6, java.sql.Types.INTEGER);
                    ps.setInt(7, ei.getDiasEstimados());
                    ps.setInt(8, ei.getImpuestoAduana());
                }
                ps.setInt(8, envio.getId());
                ps.executeUpdate();
            
        } catch (Exception e) {
            System.out.println("error al actualizar la tabla");
        }
    }

    public void insertarDatos(Envio envios){
        String sql = "INSERT INTO envios (tipo, destinatario, tarifa_base, peso_kg, distancia_km, es_fragil, dias_estimados, impuesto_aduana)";

        try (Connection c = ConexionDB.tenerConexion();
            PreparedStatement ps = c.prepareStatement(sql)){
            
                ps.setString(1, envios.getTipo());
                ps.setString(2, envios.getDestinatario());
                ps.setInt(3, envios.getTarifaBase());
                ps.setInt(4, envios.getPesoKg());
                if (envios instanceof EnvioNacional en){
                    ps.setInt(5, en.getDistanciaKm());
                    ps.setInt(6, en.isEsFragil() ? 1 : 0);
                    ps.setNull(7, java.sql.Types.INTEGER);
                    ps.setNull(8, java.sql.Types.INTEGER);
                }else if(envios instanceof EnvioInternacional ei){
                    ps.setInt(5, java.sql.Types.INTEGER);
                    ps.setInt(6, java.sql.Types.INTEGER);
                    ps.setInt(7, ei.getDiasEstimados());
                    ps.setInt(8, ei.getImpuestoAduana());
                }

        } catch (Exception e) {
            System.out.println("error al registar el envio");
        }
    }

    public void eliminar(int id){
        String sql = "DELETE FROM envios WHERE id = ?";

        try (Connection c = ConexionDB.tenerConexion();
            PreparedStatement ps = c.prepareStatement(sql)){
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println( "error al eliminar el envio");
        }
    }

}

