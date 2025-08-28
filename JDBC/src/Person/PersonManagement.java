package Person;

import java.sql.SQLException;

public interface PersonManagement {
public void insertion() throws SQLException;
public void printbasedonid() throws SQLException;
public void printall() throws SQLException;
public void delete() throws SQLException;
public void update() throws SQLException;
public void maxsal() throws SQLException;
public void minsal() throws SQLException;
public void sortsal() throws SQLException;
}
