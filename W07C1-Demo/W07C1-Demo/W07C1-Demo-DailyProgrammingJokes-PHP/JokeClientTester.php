<?php

header('Content-Type: application/json');

require_once './JokeClient.php';
$joke = JokeClient::get();
print($joke);