<?php

class JokeClient {

    public static function get() {
        try {
            $url = "https://official-joke-api.appspot.com/jokes/programming/random";

            $response = file_get_contents($url);

            if ($response === false) {
                throw new Exception("Failed to fetch data from API.");
            }

            return $response;
        } catch (Exception $ex) {
            error_log("Error fetching joke: " . $ex->getMessage());
        }
    }
}
