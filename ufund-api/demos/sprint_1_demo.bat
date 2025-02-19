@echo off
setlocal enabledelayedexpansion

:: Set colors (only affects the entire console, not per-line)
color 0F

:: Define commands
set commands[0]=curl -i -X POST http://localhost:8080/needs -H "Content-Type: application/json" -d "{\"id\": 5, \"name\": \"Helicopters\", \"quantity\": 4, \"cost\": 100000}"
set commands[1]=curl -i -X GET http://localhost:8080/needs
set commands[2]=curl -i -X GET http://localhost:8080/needs/5
set commands[3]=curl -i -X GET "http://localhost:8080/needs/search/Heli"
set commands[4]=curl -i -X PUT http://localhost:8080/needs -H "Content-Type: application/json" -d "{\"id\": 5, \"name\": \"Fancy Helicopters\", \"quantity\": 4, \"cost\": 250000}"
set commands[5]=curl -i -X DELETE http://localhost:8080/needs/5
set commands[6]=curl -i -X GET http://localhost:8080/needs/5
set commands[7]=curl -i -X GET http://localhost:8080/needs

:: Define explanatory text
set text[0]=Creating a new 'need' using the next id
set text[1]=Getting all needs
set text[2]=Getting 'need' with id 5
set text[3]=Searching for needs with 'Heli' in the name
set text[4]=Updating 'need' with id 5
set text[5]=Deleting 'need' with id 5
set text[6]=Getting need with id 5 (should show nothing)
set text[7]=Getting all needs

:: Display welcome message
echo.
echo [93mWelcome to our sprint 1 demo![0m
echo.

:: Loop through commands
for /L %%i in (0,1,7) do (
    echo [0mPress any key to continue...[0m
    pause >nul
    echo.
    
    :: Display explanatory text in green
    echo [92m!text[%%i]![0m
    echo.

    :: Display command in cyan
    echo [96mRunning: !commands[%%i]![0m
    echo =====================================

    :: Execute the command and format JSON response
    for /f "delims=" %%j in ('!commands[%%i]!') do (
        echo %%j
    )

    echo.
    echo =====================================
    echo.
)

echo.
echo [93mDemo complete! Press any key to exit...[0m
pause >nul
exit
