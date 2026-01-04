package mysql.dao;

import mysql.entity.Employee;

public interface Dao {
	void collectInfoForInsert(Employee emp);
	void collectInfoForUpdate(Employee emp,int id,String field);
	void collectInfoForDelete(Employee emp);
	void collectInfoForEmpById(Employee emp);
	void collectInfoForEmp(Employee emp);
	 
}
