# Camel-K API Integration

This project implements a simple integration using Apache Camel-K to retrieve data from a public API, transform the data, and log the results.

## Project Structure

- `src/main/java/org/example/routes/ApiRoute.java`: Contains the Camel-K route definition.
- `pom.xml`: Maven configuration file specifying project dependencies.
- `.kamel/settings.json`: Configuration settings for the Camel-K CLI.
- `README.md`: Documentation for the project.

## Setup Instructions

1. Ensure you have Apache Camel-K installed.
2. Clone this repository to your local machine.
3. Navigate to the project directory.
4. Run the integration using the Camel-K CLI:

   ```bash
   kamel run src/main/java/org/example/routes/ApiRoute.java
   ```

## Functionality

The integration retrieves data from the public API at `https://jsonplaceholder.typicode.com/todos/1`, extracts the "title" field, transforms it to uppercase, and logs it to the console. Basic error handling is included to log a message in case of API call failures.

## License

This project is licensed under the MIT License.