### Endpoints



    request:
        method: GET
        full route: http://localhost:8111/api/v1/employees
    response:
        [
            {
                "id": "98daad3c-5c85-4ee5-8978-2a490a54f998",
                "employee_name": "Benny Hills",
                "employee_salary": 428183,
                "employee_age": 66,
                "employee_title": "Legacy Government Representative",
                "employee_email": "konklux@company.com"
            },
            {
                "id": "17f7560c-c071-4b2e-be4a-bc7c6777c808",
                "employee_name": "Duane Parker Sr.",
                "employee_salary": 73948,
                "employee_age": 30,
                "employee_title": "National Specialist",
                "employee_email": "stim@company.com"
            }
        ]  
---

    request:
        method: GET
        full route: http://localhost:8111/api/v1/employees/search?name={search_name} 
    response:
        [
            {
                "id": "98daad3c-5c85-4ee5-8978-2a490a54f998",
                "employee_name": "John Duane",
                "employee_salary": 428183,
                "employee_age": 66,
                "employee_title": "Legacy Government Representative",
                "employee_email": "konklux@company.com"
            },
            {
                "id": "17f7560c-c071-4b2e-be4a-bc7c6777c808",
                "employee_name": "Duane Parker Sr.",
                "employee_salary": 73948,
                "employee_age": 30,
                "employee_title": "National Specialist",
                "employee_email": "stim@company.com"
            }
        ]

---

    request:
        method: GET
        full route: http://localhost:8111/api/v1/employees/{employee_id} 
    response:
        {
            "id": "98daad3c-5c85-4ee5-8978-2a490a54f998",
            "employee_name": "John Duane",
            "employee_salary": 428183,
            "employee_age": 66,
            "employee_title": "Legacy Government Representative",
            "employee_email": "konklux@company.com"
        }

---

    request:
        method: GET
        full route: http://localhost:8111/api/v1/employees/highest-salary
    response:
        {
            "salary": 492326,
            "currency": "EURO"
        }

---

    request:
        method: GET
        full route: http://localhost:8111/api/v1/employees/top-earners?limit={limit}
    response:
        {
            "limit": 3,
            "names": [
                "Tawny Runolfsdottir",
                "Mr. Jennine Conn",
                "Kathryne Kutch"
            ]
        }

---

    request:
        method: POST
        body:
            {
                "name": "Clarence Stiedemann",
                "salary": 360074,
                "age": 47,
                "title": "Legacy Community-Services Associate",
                "email": "asoka@company.com"
            }
        full route: http://localhost:8111/api/v1/employees
    response:
        {
            "limit": 3,
            "names": [
                "Tawny Runolfsdottir",
                "Mr. Jennine Conn",
                "Kathryne Kutch"
            ]
        }

---

    request:
        method: DELETE
        full route: http://localhost:8111/api/v1/employees/{employee_id}
    response:
        {
            "name": "Gregorio Williamson",
            "status": "DELETED"
        }