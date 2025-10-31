package edu.rit.croatia.kxmzgr_company.resources;

/**
 * ErrorResponse class represents an error message that is returned in response to failed operations.
 * It encapsulates the error message in a simple object that can be serialized to JSON and sent to the client.
 * 
 * @author Kristina Marasovic [kristina.marasovic@croatia.rit.edu]
 */
public class ErrorResponse {

    private String error;

    /**
     * Constructs an ErrorResponse with the specified error message.
     * 
     * @param error A string representing the error message.
     */
    public ErrorResponse(String error) {
        this.error = error;
    }

    /**
     * Retrieves the error message.
     * 
     * @return A string representing the error message.
     */
    public String getError() {
        return error;
    }

    /**
     * Sets a new error message.
     * 
     * @param error A string representing the new error message to be set.
     */
    public void setError(String error) {
        this.error = error;
    }
}

