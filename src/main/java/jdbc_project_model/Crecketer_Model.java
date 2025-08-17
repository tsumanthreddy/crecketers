package jdbc_project_model;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import jdbc_project.App;
import jdbc_project_utils.ConnectionUtils;
import jdbc_project_utils.Crecketer;

public class Crecketer_Model {
	private Connection con;
	static int con_cnt = 2;
	private PreparedStatement pstmt;
	private Statement createStatement;
	private ResultSet executeQuery;
	private CallableStatement call;

	public Crecketer_Model() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(ConnectionUtils.url, ConnectionUtils.user, ConnectionUtils.password);
			if (con != null) {
				System.out.println("Connection Established");
				System.out.println("============================================================================");
			} else {
				System.out.println("Connection Failed");
				App ap = new App();
				if (con_cnt != 0)
					ap.main(null);
				else
					System.exit(0);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public boolean insertData(Crecketer c) {
		try {
			String sql = "Insert into CRICK (name, country, age, matches, runs, wickets, catches, mom, average) values (?,?,?,?,?,?,?,?,?)";
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, c.getName());
			pstmt.setString(2, c.getCountry());
			pstmt.setInt(3, c.getAge());
			pstmt.setInt(4, c.getMatches());
			pstmt.setInt(5, c.getRuns());
			pstmt.setInt(6, c.getWickets());
			pstmt.setInt(7, c.getCatches());
			pstmt.setInt(8, c.getMom());
			pstmt.setFloat(9, c.getAverage());
			int x = pstmt.executeUpdate();
			if (x > 0)
				return true;
			else
				return false;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public int updateName(int id, String name) {
		try {
			String query = "update crick set name = ? where id = ?";
			pstmt = con.prepareStatement(query);
			pstmt.setString(1, name);
			pstmt.setInt(2, id);
			boolean createStatement = pstmt.execute();
			if (createStatement == false) {
				return pstmt.getUpdateCount();
			} else {
				return 0;
			}

		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}

	}

	public void fetchAllData() {
		try {
			String query = "Select * from crick";
			createStatement = con.createStatement();
			executeQuery = createStatement.executeQuery(query);
			while (executeQuery.next() == true) {
				System.out.println("Id: " + executeQuery.getInt("id"));
				System.out.println("Name: " + executeQuery.getString("name"));
				System.out.println("Country: " + executeQuery.getString("country"));
				System.out.println("Age: " + executeQuery.getInt("age"));
				System.out.println("Matches: " + executeQuery.getInt("matches"));
				System.out.println("Runs: " + executeQuery.getInt("runs"));
				System.out.println("Wickets: " + executeQuery.getInt("wickets"));
				System.out.println("catches: " + executeQuery.getInt("catches"));
				System.out.println("Man of the Matchs: " + executeQuery.getInt("mom"));
				System.out.println("Average: " + executeQuery.getFloat("average"));
				System.out.println("---------------------------------");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void fetchAllDataReverse() {
		try {
			String query = "Select * from crick";
			createStatement = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			executeQuery = createStatement.executeQuery(query);
			executeQuery.afterLast();
			while (executeQuery.previous() == true) {
				System.out.println("Id: " + executeQuery.getInt("id"));
				System.out.println("Name: " + executeQuery.getString("name"));
				System.out.println("Country: " + executeQuery.getString("country"));
				System.out.println("Age: " + executeQuery.getInt("age"));
				System.out.println("Matches: " + executeQuery.getInt("matches"));
				System.out.println("Runs: " + executeQuery.getInt("runs"));
				System.out.println("Wickets: " + executeQuery.getInt("wickets"));
				System.out.println("catches: " + executeQuery.getInt("catches"));
				System.out.println("Man of the Matchs: " + executeQuery.getInt("mom"));
				System.out.println("Average: " + executeQuery.getFloat("average"));
				System.out.println("---------------------------------");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void fetchById(int id) {
		try {
			String query = "Select * from crick where id=?";
			pstmt = con.prepareStatement(query);
			pstmt.setInt(1, id);
			boolean res1 = pstmt.execute();
			if (res1 == true) {
				executeQuery = pstmt.getResultSet();
				while (executeQuery.next() == true) {
					System.out.println("Id: " + executeQuery.getInt("id"));
					System.out.println("Name: " + executeQuery.getString("name"));
					System.out.println("Country: " + executeQuery.getString("country"));
					System.out.println("Age: " + executeQuery.getInt("age"));
					System.out.println("Matches: " + executeQuery.getInt("matches"));
					System.out.println("Runs: " + executeQuery.getInt("runs"));
					System.out.println("Wickets: " + executeQuery.getInt("wickets"));
					System.out.println("catches: " + executeQuery.getInt("catches"));
					System.out.println("Man of the Matchs: " + executeQuery.getInt("mom"));
					System.out.println("Average: " + executeQuery.getFloat("average"));
					System.out.println("---------------------------------");
				}
			} else {
				System.out.println("Data not Found");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void fetchDataByProc() {
		try {
			String query = "{call fetchdata()}";
			call = con.prepareCall(query);
			boolean r = call.execute();
			if (r == true) {
				executeQuery = call.getResultSet();
				while (executeQuery.next() == true) {
					System.out.println("Id: " + executeQuery.getInt("id"));
					System.out.println("Name: " + executeQuery.getString("name"));
					System.out.println("Country: " + executeQuery.getString("country"));
					System.out.println("Age: " + executeQuery.getInt("age"));
					System.out.println("Matches: " + executeQuery.getInt("matches"));
					System.out.println("Runs: " + executeQuery.getInt("runs"));
					System.out.println("Wickets: " + executeQuery.getInt("wickets"));
					System.out.println("catches: " + executeQuery.getInt("catches"));
					System.out.println("Man of the Matchs: " + executeQuery.getInt("mom"));
					System.out.println("Average: " + executeQuery.getFloat("average"));
					System.out.println("---------------------------------");
				}
			} else {
				System.out.println("Data not Found");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void fetchSpecificDataByProc(int id) {
		try {
			String query = "{call fetchById(?)}";
			call = con.prepareCall(query);
			call.setInt(1, id);
			boolean r = call.execute();
			if (r == true) {
				executeQuery = call.getResultSet();
				while (executeQuery.next() == true) {
					System.out.println("Id: " + executeQuery.getInt("id"));
					System.out.println("Name: " + executeQuery.getString("name"));
					System.out.println("Country: " + executeQuery.getString("country"));
					System.out.println("Age: " + executeQuery.getInt("age"));
					System.out.println("Matches: " + executeQuery.getInt("matches"));
					System.out.println("Runs: " + executeQuery.getInt("runs"));
					System.out.println("Wickets: " + executeQuery.getInt("wickets"));
					System.out.println("catches: " + executeQuery.getInt("catches"));
					System.out.println("Man of the Matchs: " + executeQuery.getInt("mom"));
					System.out.println("Average: " + executeQuery.getFloat("average"));
					System.out.println("---------------------------------");
				}
			} else {
				System.out.println("Data not Found");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public int updateByProcName(int id, String name) {
		try {
			String query = "{call updateByName(?,?)}";
			call = con.prepareCall(query);
			call.setInt(2, id);
			call.setString(1, name);
			boolean res = call.execute();
			if (res == false) {
				System.out.println("Data Updated");
			} else {
				System.out.println("Data not Updated");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}

	public void deleteByIdProc(int id) {
		try {
			String query = "{call deleteById(?)}";
			call = con.prepareCall(query);
			call.setInt(1, id);
			boolean res = call.execute();
			if (res == false) {
				System.out.println("Data deleted");
			} else {
				System.out.println("Data not deleted");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
