package edu.rit.croatia.kxmzgr_company.business;

import companydata.Department;
import companydata.Employee;
import jakarta.ws.rs.*;
import java.util.List;

/**
 * DepartmentBusiness class handles the business logic for managing departments.
 * It provides methods to perform CRUD (Create, Read, Update, Delete) operations
 * on department data. This class extends {@link BusinessEntity} to utilize
 * database access and JSON serialization.
 *
 * The class includes validation logic to ensure that operations like fetching,
 * updating, and deleting departments are correctly managed and that data
 * integrity is maintained.
 *
 * @see BusinessEntity
 * @see Department
 * @see companydata.DataLayer
 *
 * @author Kristina Marasovic [kristina.marasovic@croatia.rit.edu]
 */
public class DepartmentBusiness extends BusinessEntity {

    /**
     * Default constructor for DepartmentBusiness.
     */
    public DepartmentBusiness() {
    }

    /**
     * Retrieves all departments for the specified company.
     *
     * @param companyName The name of the company whose departments are to be
     * retrieved.
     * @return A list of {@link Department} objects representing the company's
     * departments.
     * @throws NotFoundException if the company name is not provided or no
     * departments are found for the company.
     */
    public List<Department> getAll(String companyName) {
        if (companyName.isBlank()) {
            throw new NotFoundException("The company name is required");
        }

        List<Department> departments = this.dl.getAllDepartment(companyName);
        if (departments.isEmpty() || !companyName.equals(BusinessConfig.COMPANY_NAME)) {
            throw new NotFoundException("No department found for company " + companyName + ".");
        }

        return departments;
    }

    /**
     * Retrieves a specific department by its ID for the given company.
     *
     * @param companyName The name of the company.
     * @param deptId The ID of the department to retrieve.
     * @return A {@link Department} object representing the department.
     * @throws NotFoundException if the department is not found for the given
     * company and department ID.
     */
    public Department get(String companyName, int deptId) {
        Department department = this.dl.getDepartment(companyName, deptId);
        if (department == null) {
            throw new NotFoundException("Department: " + deptId + " not found for company: " + companyName);
        }
        return department;
    }

    /**
     * Inserts a new department for the specified company.
     *
     * @param companyName The name of the company.
     * @param deptName The name of the new department.
     * @param deptNo The department number.
     * @param location The location of the new department.
     * @return A {@link Department} object representing the newly created
     * department.
     * @throws BadRequestException if a department with the same department
     * number already exists.
     */
    public Department insert(String companyName, String deptName, String deptNo, String location) {
        if (this.dl.getDepartmentNo(companyName, deptNo) != null) {
            throw new BadRequestException("Department number " + deptNo + " already exists.");
        }

        Department department = new Department();
        department.setCompany(companyName);
        department.setDeptName(deptName);
        department.setDeptNo(deptNo);
        department.setLocation(location);

        Department newDepartment = this.dl.insertDepartment(department);
        return newDepartment;
    }

    /**
     * Updates an existing department with the data provided in JSON format.
     *
     * @param departmentJson A JSON string representing the department data to
     * be updated.
     * @return A {@link Department} object representing the updated department.
     * @throws NotFoundException if the department ID does not exist.
     * @throws IllegalStateException if the department number is not unique
     * within the company.
     */
    public Department update(String departmentJson) {
        Department department = this.gson.fromJson(departmentJson, Department.class);
        Department oldDepartment = this.dl.getDepartment(BusinessConfig.COMPANY_NAME, department.getId());
        if (oldDepartment == null) {
            throw new NotFoundException("dept_id must be an existing record number for a department.");
        }

        Department departmentWithSameNo = this.dl.getDepartmentNo(BusinessConfig.COMPANY_NAME, department.getDeptNo());
        if (departmentWithSameNo != null && departmentWithSameNo.getId() != department.getId()) {
            throw new IllegalStateException("dept_no must be unique within your company.");
        }

        oldDepartment.setDeptName(department.getDeptName());
        oldDepartment.setDeptNo(department.getDeptNo());
        oldDepartment.setLocation(department.getLocation());

        Department updatedDepartment = this.dl.updateDepartment(oldDepartment);
        return updatedDepartment;
    }

    /**
     * Deletes a department by its ID, ensuring that no employees are associated
     * with the department.
     *
     * @param companyName The name of the company.
     * @param deptId The ID of the department to be deleted.
     * @return The number of rows affected by the delete operation.
     * @throws IllegalStateException if the department has employees associated
     * with it.
     */
    public int delete(String companyName, int deptId) {
        List<Employee> employees = this.dl.getAllEmployee(companyName);
        for (Employee employee : employees) {
            if (employee.getDeptId() == deptId) {
                throw new IllegalStateException("Department has employees associated with it.");
            }
        }

        int rowsAffected = this.dl.deleteDepartment(companyName, deptId);
        return rowsAffected;
    }
}
