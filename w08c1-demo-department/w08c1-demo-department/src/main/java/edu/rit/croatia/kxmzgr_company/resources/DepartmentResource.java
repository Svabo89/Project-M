package edu.rit.croatia.kxmzgr_company.resources;

import companydata.Department;
import edu.rit.croatia.kxmzgr_company.business.DepartmentBusiness;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.*;
import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * REST Web Service for managing department resources in the company. This
 * service provides endpoints to retrieve, create, update, and delete department
 * data.
 * 
 * RequestScoped means that a new instance of the DepartmentResource class is 
 * created for each HTTP request and is destroyed once the request is completed.
 *
 * @author Kristina Marasovic [kristina.marasovic@croatia.rit.edu]
 */
@Path("department")
@RequestScoped
public class DepartmentResource {

    @Context
    private UriInfo context;
    private DepartmentBusiness department = null;

    /**
     * Creates a new instance of DepartmentResource
     */
    public DepartmentResource() {
        department = new DepartmentBusiness();
    }

    /**
     * Retrieves details of a specific department by its ID and associated
     * company.
     *
     * @param companyName The name of the company that the department belongs
     * to.
     * @param deptId The ID of the department to retrieve.
     * @return A Response object containing the department details or an error
     * message.
     */
    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    public Response get(
            @QueryParam("company") String companyName,
            @QueryParam("dept_id") int deptId) {
        try {
            return Response.ok(department.get(companyName, deptId)).build();
        } catch (NotFoundException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorResponse(e.getMessage())).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ErrorResponse(e.getMessage())).build();
        }
    }

    /**
     * Creates a new department for the specified company.
     *
     * @param companyName The name of the company to which the department
     * belongs.
     * @param deptName The name of the new department.
     * @param deptNo The department number for the new department.
     * @param location The location of the new department.
     * @return A Response object indicating the success or failure of the
     * operation.
     */
    @POST
    @Path("")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response insertDepartment(
            @FormParam("company") String companyName,
            @FormParam("dept_name") String deptName,
            @FormParam("dept_no") String deptNo,
            @FormParam("location") String location) {
        try {
            return Response.status(Response.Status.CREATED)
                    .entity(department.insert(companyName, deptName, deptNo, location)).build();
        } catch (BadRequestException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse(e.getMessage())).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ErrorResponse(e.getMessage())).build();
        }
    }

    /**
     * Updates an existing department based on the provided JSON string
     * representing the department data. The department must be specified in
     * JSON format.
     * 
     * NOTE: If you are using your own Department DTO, the JAX-RS can do the 
     * conversion for you automatically via following signature:
     * public Response update(Department department)
     *
     * @param department A JSON string representing the department to be
     * updated.
     * @return A Response object indicating the success or failure of the update
     * operation.
     */
    @PUT
    @Path("")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(String department) { // cannot use update(Department department) as Department is not alligned with the DB entity You amy use your own DTO
        try {
            return Response.ok(this.department.update(department)).build();
        } catch (NotFoundException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorResponse(e.getMessage())).build();
        } catch (BadRequestException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse(e.getMessage())).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ErrorResponse(e.getMessage())).build();
        }
    }

    /**
     * Deletes a department based on the provided company name and department
     * ID.
     *
     * @param companyName The name of the company that the department belongs
     * to.
     * @param deptId The ID of the department to be deleted.
     * @return A Response object indicating the success or failure of the delete
     * operation.
     */
    @DELETE
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteDepartment(
            @QueryParam("company") String companyName,
            @QueryParam("dept_id") int deptId) {
        try {
            if (department.delete(companyName, deptId) == 0) {
                return Response.status(Response.Status.OK)
                        .entity(new ErrorResponse("Could not delete department " + deptId + " from " + companyName)).build();
            }
            return Response.status(Response.Status.OK)
                    .entity(new SuccessResponse("Department " + deptId + " from " + companyName + " deleted.")).build();
        } catch (IllegalStateException e) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(new ErrorResponse(e.getMessage())).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ErrorResponse(e.getMessage())).build();
        }
    }

}
