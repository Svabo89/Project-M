package edu.rit.croatia.kxmzgr_company.business;

import com.google.gson.*;
import companydata.DataLayer;

/**
 * The BusinessEntity class serves as a base class for business logic layers in
 * the application. It provides a connection to the data layer and sets up JSON
 * (Gson) serialization for handling database operations and data format
 * conversions.
 *
 * This class handles: - Instantiating a connection to the {@link DataLayer}
 * based on the company configuration. - Configuring a {@link Gson} object to
 * serialize and deserialize data with specific date formatting.
 *
 * This is part of the business logic tier and is typically extended by other
 * classes that need access to the data layer and JSON serialization
 * capabilities.
 *
 * @author Kristina Marasovic [kristina.marasovic@croatia.rit.edu]
 */
public class BusinessEntity {

    // Data layer instance used to interact with the database
    protected DataLayer dl = null;

    // Gson instance used for JSON serialization and deserialization
    protected Gson gson = null;

    /**
     * Constructs a BusinessEntity object and initializes the data layer
     * connection and Gson configuration.
     *
     * The Gson object is configured to serialize Date objects in the format
     * "yyyy-MM-dd HH:mm:ss".
     *
     * In case of any issues with connecting to the database, an error message
     * is printed to the console.
     */
    public BusinessEntity() {
        try {
            // Initializes the DataLayer object with the company name from the BusinessConfig
            this.dl = new DataLayer(BusinessConfig.COMPANY_NAME);

            // Configures Gson to serialize Date objects according to the specified pattern.
            this.gson = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").create();

        } catch (Exception ex) {
            // Logs an error message if the database connection fails
            System.out.println("Problem while connecting to the DB: " + ex.getMessage());
        }
    }
}
