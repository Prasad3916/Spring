package mysql.dao;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import mysql.entity.Employee;
@Component
public class DaoImpl implements Dao{
	@Autowired
	JdbcTemplate template;
//	RowMapper<Employee> rm= (ResultSet rs, int rowNum)->{
//		Employee emp=new Employee();
//		String  name=rs.getString(2);
//		int age=rs.getInt(3);
//		String location=rs.getString(4);
//		emp.setName(name);
//		emp.setAge(age);
//		emp.setLocation(location);
//		return emp;
//	};
	RowMapper<Employee> rm=new BeanPropertyRowMapper<Employee>(Employee.class);
	@Override
	public void collectInfoForInsert(Employee emp) {
		try {
			int insert = template.update("insert  into studentinfo (name,age,location) values(?,?,?)",
					emp.getName(),emp.getAge(),emp.getLocation());
			System.out.println(insert>0?"Data Inserted Successfully":"Error Occured");
		}
		catch(Exception e) {
				System.err.println(e.getMessage());
		}
	}
	@Override
	public void collectInfoForUpdate(Employee emp,int id,String field) {
		try {
			String query="update studentinfo set "+field+"= ? where id=?";
			int row=0;
			if(field.equals("name")) {
				row = template.update(query,emp.getName(),id);
			}
			else if(field.equals("age")) {
				row=template.update(query,emp.getAge(),id);
			}
			else if(field.equals("location")) {
				row=template.update(query,emp.getLocation(),id);
			}
			System.out.println(row>0?"Updated Successfully":"!No User Found");
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	@Override
	public void collectInfoForDelete(Employee emp) {
		try {
			int row=template.update("delete from studentinfo where id=?",emp.getId());
			System.out.println(row>0?"Deleted Successfully":"!No User Found");
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	@Override
	public void collectInfoForEmpById(Employee emp) {
		try {
			Employee queryForObject = template.queryForObject("select * from studentinfo where id=?", rm,emp.getId());
			System.out.println(queryForObject);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	@Override
	public void collectInfoForEmp(Employee emp) {
		List<Employee> query = template.query("select * from studentinfo",rm);
		query.forEach(ele->{
			System.out.println(ele);
		});
	}
}