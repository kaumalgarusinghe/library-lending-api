# Development Log

## 2026-12-15 (covers 11-15 Dec)
- Did: Created the Library Lending project (domain 0, variant A for w2181800), added Swagger, wrote the seven model classes, a generic in-memory repository base class with sample data, the exception handling, and the Member, LibraryItem and Reservation services and controllers.
- Problem: I first built a Veterinary Clinic project because I misread my student ID.
- Decision:  so I started again in a new repository and kept the old one untouched.

## 2027-01-02 (covers 16-20 Dec, written late)
- Did: Added the loan service with borrow and return, the loan controller, and the Variant A fine rule with a standard rule and a by-type rule chosen in application.properties. Added search by type, the loan summary using streams, and my first unit tests.
- Problem: MemberController stopped compiling because I had added the loan endpoints without the loanService field and constructor parameter.
- Decision: Kept the fine rate values in application.properties so I can change them without touching the code.

## 2027-01-02 (covers 21-27 Dec, written late)
- Did: Added Mockito tests for the library item service, a WebMvcTest for the member controller, and not-found tests for the loan service. Started my extension, most popular items, with the PopularItem class, the service method, the endpoint and its tests.
- Problem: The Mockito warning about JDK 25 showed up in red text when I ran the tests.
- Decision: The warning is harmless, so I left it alone and kept the tests passing.

## 2027-01-02 (covers 28 Dec - 2 Jan, written late)
- Did: Added the last popular-items test, the README, the UML class diagram and the AI_USAGE.md table with commit hashes. Ran the full test suite: 24 tests passing.
- Problem: My commit messages don't have the [AI] tag even where Claude helped with the code.
- Decision: Didn't rewrite history. I declared it in AI_USAGE.md instead.