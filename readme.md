# Test Teknikal

## System Requirement

1. OS : Windows 10/11
2. Java version 8 or higher is required
3. Katalon Studio version 8.0.0 or higher is required
4. Newman version 6.2.1 or higher is required
5. Newman-Reporter-html 1.0.5 or higher


## Execute Test Suite in Katalon Studio
1. Buka Project Test_Teknikal menggunakan Katalon Studio
2. Buka direktori Test Suites
3. Buka file test suite Practice_Demo
4. Klik tombol Play pada navbar Katalon Studio
5. Tunggu hingga selesai

## Execute API Testing using Newman
1. Buka command prompt
2. Masuk ke direktori testing API postman berada
3. Eksekusi perintah dengan format

    ```sh
    newman run path/to/your/collection.json --reporters html --reporter-html-export path/to/output/report.html
    ```

    Contoh

    ```sh
    newman run PET_API.postman_collection.json --reporters html --reporter-html-export report/report.html
    ```