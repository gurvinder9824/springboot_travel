I have Implemented the requirement as mentioned in the assignment sheet.

So basically have used simple web API structure with Repository including the queries logic or JPA queries.
Service class having the business logic.
Controller handing routing.

Tests have also been written for all layers: repository, service and controller layer.

Global exception handler is used to handle exceptions.

Swagger is used for open-api specifications


What could be improved-
So basically regarding cancel booking api, I implemented as mentioned but it could be simple delete API like: (Delete /bookings/{id})
So request type may be delete.
Also it should be noted here that I have taken cancel booking as delete booking but it should be status change only and in that case we can use PATCH type instead of PUT type like (PATCH /bookings/{id}/cancel)
