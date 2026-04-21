# CS320-portfolio

How can I ensure that my code, program, or software is functional and secure?

To ensure that my code is functional and secure, I rely on testing and validation at every step. In Project One, I used unit tests to verify that each part of the system behaves correctly under normal and edge cases. Writing tests forced me to think about failure conditions, not just expected behavior. For example, I validated input constraints like maximum string lengths and null values to prevent invalid data from entering the system. Security at this level mostly comes down to strict input validation and avoiding assumptions about user input. If the program rejects bad data early, it reduces the risk of bugs and vulnerabilities later.

How do I interpret user needs and incorporate them into a program?

Interpreting user needs starts with translating vague requirements into specific rules the program can enforce. For example, a requirement like “contact IDs must be unique and not too long” becomes exact constraints in code, such as limiting the ID length and checking for duplicates before insertion. I treat requirements as rules that must be enforced programmatically, not just described. Unit tests also help here because they act as a second layer of requirements verification. If a test fails, it usually means the requirement was either misunderstood or not fully implemented.

How do I approach designing software?

When designing software, I break the problem into small, focused components. In Project One, I separated the data model (Contact) from the service layer (ContactService). This keeps responsibilities clear. The Contact class handles data validation and storage, while the service manages operations like adding and deleting contacts. This approach makes the system easier to test and modify because each part has a single responsibility. I also design with testing in mind, meaning I structure code so that it can be easily verified through unit tests without needing complex setup.
