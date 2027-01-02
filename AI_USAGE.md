# AI Usage Declaration

Student ID: w2181800 (Library Lending, Variant A)

I used Claude (Sonnet 5.5) as a coding helper during this project. It helped me plan the structure, gave me first drafts of much of the code, and explained errors when I got stuck. After each step I read the code, ran it, tested it in Swagger or with `./mvnw test`, and fixed what didn't work. Below is each place I got help, including the mistakes along the way.

| Date | Tool | What I got help with | What the help looked like | What I did myself | Commit hash |
|------|------|----------------------|---------------------------|-------------------|-------------|
| 2026-12-11 | Claude Sonnet 5.5 | Planning the project and Initializr settings | Suggested the domain plan, Maven, Java 21, Web and Validation, and the springdoc dependency | Chose the settings, added the dependency, checked Swagger opens | bf80ed0 |
| 2026-12-11 | Claude Sonnet 5.5 | Model classes | First draft of LibraryItem, Book, DVD, Journal, Member, Loan and Reservation | Read each class and checked the fields against the spec | 7114689, 73cb637, 7d281b9, c697150, e9d2df8, c5a4f1c, 965b080 |
| 2026-12-12 to 12-14 | Claude Sonnet 5.5 | Repository layer, sample data and the Clock bean | First draft of CrudStore, InMemoryStore, the four in-memory repositories and the Clock configuration | Adjusted sample data, started the app to check it loaded | 5a3fd08, 932c152, c12330e, 71238dc, b9be072, 3323b4b, 99cb036 |
| 2026-12-15 | Claude Sonnet 5.5 | Exception handling | First draft of the three exceptions and GlobalExceptionHandler | Checked 404, 400 and 409 responses in Swagger | f2a7ae0, 1fd38ff, 38dce07, 322733a |
| 2026-12-15 | Claude Sonnet 5.5 | Member and item services and controllers | First draft of both services and controllers, including the CRUD endpoints | Tested the endpoints in Swagger | 845d737, 4c7be07, df517e8, 26a9f81 |
| 2026-12-15 | Claude Sonnet 5.5 | Reservations | First draft of ReservationService, update and delete, and ReservationController | Tested in Swagger | 03627b4, cee125e |
| 2026-12-16 | Claude Sonnet 5.5 | Loans (borrow and return) | First draft of LoanService and LoanController | Tested both 409 rules and the 400 on a second return. Fixed the missing `loanService` field and constructor parameter in MemberController myself | e7e16a5, a122294 |
| 2026-12-16 | Claude Sonnet 5.5 | Variant A fine rule | First draft of the FineRule interface, the two rule classes, the properties keys and the change to returnItem | Chose the rates. Tested a late return: fine of 13 (by-type) and 6.5 (standard) | 1f0fd5f, fd12a70, 3bd953b, a1a369e, 2a06ec5 |
| 2026-12-17 | Claude Sonnet 5.5 | Search and summary | First draft of the item search and the loan summary with streams | Checked the totals against my sample data | 2559688, d98048e |
| 2026-12-17 to 12-26 | Claude Sonnet 5.5 | Tests | First draft of the unit and controller tests | Ran `./mvnw test` (19 passing) and fixed the imports | 721dae9, d093c5d, 8c836a5, d6c3521, ac7eaa8, ad8a8a6 |
| 2026-12-26 to 12-28 | Claude Sonnet 5.5 | My extension: most popular items | First draft of PopularItem, the LoanService method, the endpoint and the tests | Ran the tests. The design choices (default of 3, ties by title, never-borrowed items left out) are mine | 3cfd614, 35dfea7, aa80df1, a13033d, 70ecc10 |
| 2026-12-29 | Claude Sonnet 5.5 | README and UML | A README template and the PlantUML text | Checked each endpoint and rate against my code, rendered the diagram and compared it with my classes | 808e369, 1bf392f |
| 2027-01-02 | Claude Sonnet 5.5 | This file | Layout and wording | Checked every row against GitHub and changed what wasn't true | [hash after commit] |

## Notes

- I first built a Veterinary Clinic project because I used the wrong student number (20250711 instead of w2181800). I noticed later, started a new repository and left the old one alone. The patterns reused here (layers, repositories, exception handling) come from that project, which I also built with Claude's help.
- Claude also explained concepts and helped me debug errors, for example the Whitelabel page, git setup errors and the Mockito warning on JDK 25.