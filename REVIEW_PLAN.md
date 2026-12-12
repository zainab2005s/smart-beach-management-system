# Individual Code Review Plan — Hanin

## 1. Review Target & GitHub Flow Scope
- **Reviewed File:** `reserve-umbrella/business/ReservationServiceTest.java` (latest version in teammate's branch/PR targeting `main`)
- **My Own Code Under Review:** My branch/PR targeting `main` (layered classes, JUnit tests, and Randoop tests under my subpackage)
- **Workflow:** Branch -> Pull Request (PR) to `main` -> Line comments -> Teammate review/update -> Reviewer confirmation

## 2. Review Criteria & Final 3 Comments Left
- **Review Criteria:** Clear single-case test scope, readable setup/assertion separation, clear pass/failure distinction, and package/folder consistency without hyphens (`-`).
- **Comments Left on `ReservationServiceTest.java`:**
  1. **Validation Test Scope (`testValidateRequestBlankName` / `testValidateRequestInvalidDateFormat`):**
     - **Comment:** `Clear test scope: each validateRequest test already checks one specific case well—please keep each test focused on a single input condition and its expected result.`
     - **Status:** Posted / Confirmed
  2. **Setup & Assertion Clarity (`testCreateReservation`):**
     - **Comment:** `Readability note: keeping the setup inputs and the resulting assertions clearly separated here makes the test easy to scan as-is.`
     - **Status:** Posted / Confirmed
  3. **Pass vs. Failure Distinction (`testConfirmReservationFailedPayment`):**
     - **Comment:** `Clarity note: keeping testConfirmReservationSuccess and testConfirmReservationFailedPayment clearly separated makes it easy to tell the pass and failure paths apart.`
     - **Status:** Posted / Confirmed

## 3. Confirmation & Submission Video
1. Open `REVIEW_PLAN.md` and the PR's **Files changed** tab showing the three comments on `ReservationServiceTest.java`.
2. Post the confirmation note (`Looks good now — all three review comments are reviewed and confirmed. Approved!`).
3. Record the review walkthrough and confirmation in your submission video.
