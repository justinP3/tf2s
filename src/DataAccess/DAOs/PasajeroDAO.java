package DataAccess.DAOs;

import DataAccess.DTOs.PasajeroDTO;
import DataAccess.Helpers.DataHelperSQLiteDAO;
import Infrastructure.AppException;

public class PasajeroDAO extends DataHelperSQLiteDAO<PasajeroDTO> {
    public PasajeroDAO() throws AppException {
        super(PasajeroDTO.class, "Pasajero", "IdPasajero");
    }

    public PasajeroDTO readByUidRfid(String uidRfid) throws AppException {
        String sql = "SELECT * FROM Pasajero WHERE UidRfid = ? AND Estado = 'A'";
        try (java.sql.PreparedStatement stmt = openConnection().prepareStatement(sql)) {
            stmt.setString(1, uidRfid);
            try (java.sql.ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapResultSetToEntity(rs) : null;
            }
        } catch (java.sql.SQLException e) {
            throw new AppException(null, e, getClass(), "readByUidRfid");
        }
    }

    public PasajeroDTO readByCedula(String cedula) throws AppException {
        String sql = "SELECT * FROM Pasajero WHERE Cedula = ? AND Estado = 'A'";
        try (java.sql.PreparedStatement stmt = openConnection().prepareStatement(sql)) {
            stmt.setString(1, cedula);
            try (java.sql.ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapResultSetToEntity(rs) : null;
            }
        } catch (java.sql.SQLException e) {
            throw new AppException(null, e, getClass(), "readByCedula");
        }
    }
}