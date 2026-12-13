
# Individual Code Review Plan — Marwa Nabeel Salem

## 1. Review Target & GitHub Flow Scope

- **Reviewed Student:** Hanin Abdulhakeem Mohamed.
- **Reviewed Pull Request:** #6 — PhaseIV:Randoop.
- **Reviewed Code:** Beach-related JUnit test code.
- **My Own Code Under Review:** UC-2 Login functionality.
- **My Pull Request:** #5 — Test GitHub Actions Workflow.
- **Reviewer of My Code:** Zainab Mohamed Saeed.

## 2. Review Objective

The objective of this review is to check another team member's code, identify possible improvements, and make sure the code is correct, readable, and maintainable.

## 3. Review Process

The review was performed using GitHub Pull Requests.

1. Opened the teammate's Pull Request.
2. Examined the changed code.
3. Added review comments suggesting improvements.
4. The original developer updated the code based on the feedback.
5. Checked the updates and confirmed that the requested changes were addressed.

## 4. Review Made — Hanin's Code

I reviewed Hanin's Pull Request #6 and suggested four improvements:

- Replace the generic Object test with a Beach test.
- Add assertions to check the Beach object's fields.
- Check the contents of the getBeachesList() method.
- Improve the Beach constructor assertions by checking name, location, temperature, and visitor count.

Hanin implemented the requested changes, and I reviewed the updates.

## 5. Review Received — My Code

Zainab reviewed my Pull Request #5 (Test GitHub Actions Workflow).

She requested improvements to the User class:

- Make the email, passwordHash, and role fields final.
- Replace the String role with a Role enum.
- Update the related code to use the Role enum.

I implemented the requested changes and updated the related files, including User.java and Role.java.

Zainab reviewed and approved the updates and left a comment thanking me for the changes.

## 6. Expected Outcome

The review process helped improve code quality, correctness, readability, and maintainability. It also ensured that feedback was addressed through GitHub code review.
