package edu.rit.croatia.kxmzgr_company.resources;

/**
 * SuccessResponse class represents a success message that is returned in
 * response to successful operations. It encapsulates the success message in a
 * simple object that can be serialized to JSON and sent to the client.
 *
 * @author Kristina Marasovic [kristina.marasovic@croatia.rit.edu]
 */
public class SuccessResponse {

    private String success;

    /**
     * Constructs a SuccessResponse with the specified success message.
     *
     * @param success A string representing the success message.
     */
    public SuccessResponse(String success) {
        this.success = success;
    }

    /**
     * Retrieves the success message.
     *
     * @return A string representing the success message.
     */
    public String getSuccess() {
        return success;
    }

    /**
     * Sets a new success message.
     *
     * @param success A string representing the new success message to be set.
     */
    public void setSuccess(String success) {
        this.success = success;
    }
}
