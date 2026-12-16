/*
 * Copyright 2023 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.perftests.vapingduty

import uk.gov.hmrc.performance.simulation.PerformanceTestRunner
import uk.gov.hmrc.perftests.vapingduty.VapingDutyRequests._
import uk.gov.hmrc.perftests.vapingduty.models.AuthUser

class VapingDutySimulation extends PerformanceTestRunner {

  setup(
    "vaping-duty-journey-user-with-enrolment-to-claim",
    "Vaping Duty Journey User With Enrolment To Claim"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation()),
    getEnrolmentDoYouHaveAnApprovalIdPage,
    postEnrolmentDoYouHaveAnApprovalIdPage(true)
  )

  setup(
    "vaping-duty-journey-user-without-enrolment-to-claim",
    "Vaping Duty Journey User Without Enrolment To Claim"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation()),
    getEnrolmentDoYouHaveAnApprovalIdPage,
    postEnrolmentDoYouHaveAnApprovalIdPage(false),
    getYouNeedAnApprovalIDPage
  )

  setup(
    "vaping-duty-journey-user-with-enrolment-already-claimed",
    "Vaping Duty Journey User With Enrolment Already Claimed"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation(enrolled = true)),
    getAlreadyEnrolledPage
  )

  setup(
    "vaping-duty-journey-user-with-agent-account",
    "Vaping Duty Journey User With Agent account"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.agent()),
    getOrganisationAdministratorRequiredPage
  )

  setup(
    "vaping-duty-journey-user-with-individual-account",
    "Vaping Duty Journey User With Individual account"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.individual()),
    getOrganisationAdministratorRequiredPage
  )

  setup(
    "vaping-duty-journey-user-with-insolvent-account",
    "Vaping Duty Journey User With Insolvent account"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation(enrolled = true), idSuffix = "300"),
    getInsolvencyServiceUnavailablePage
  )

  setup(
    "Vaping-Duty-Journey-User-updates-contact-preference-from-post-to-post",
    "Vaping Duty Journey User updates contact preference from post to post"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation(enrolled = true), howShouldWeContactYouUrl, emailFlag = "1"),
    getHowShouldWeContactYouPage,
    postHowShouldWeContactYouPage("post"),
    getChangeYourPostalAddressPage
  )

  setup(
    "Vaping-Duty-Journey-User-updates-contact-preference-from-email-to-post",
    "Vaping Duty Journey User updates contact preference from email to post"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation(enrolled = true), howShouldWeContactYouUrl),
    getHowShouldWeContactYouPage,
    postHowShouldWeContactYouPage("post"),
    getCheckYourPostalAddressPage,
    getContactPreferenceUpdatedPage
  )

  setup(
    "Vaping-Duty-Journey-User-updates-contact-preference-to-email",
    "Vaping Duty Journey User updates contact preference to email"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation(enrolled = true), howShouldWeContactYouUrl),
    getAuthSession,
    getHowShouldWeContactYouPage,
    postHowShouldWeContactYouPage("email"),
    getWhatEmailAddressToBeContactedPage,
    postWhatEmailAddressToBeContactedPage(emailAddressToVerify),
    getConfirmEmailAddressPage,
    getHowShouldWeContactYouPage,
    postHowShouldWeContactYouPage("email"),
    getWhatEmailAddressToBeContactedPage,
    postWhatEmailAddressToBeContactedPage(emailAddressToVerify),
    getConfirmEmailAddressPage,
    postConfirmEmailAddressPage()
  )

  setup(
    "Vaping-Duty-Journey-User-Email-Account-Lock-Out",
    "Vaping Duty Journey User Email Account Lock Out"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation(enrolled = true), howShouldWeContactYouUrl),
    getAuthSession,
    getHowShouldWeContactYouPage,
    postHowShouldWeContactYouPage("email"),
    getWhatEmailAddressToBeContactedPage,
    postWhatEmailAddressToBeContactedPage(emailAddressToVerify),
    getTooManyAttemptsPage
  )

  setup(
    "Vaping-Duty-BTA-Summary",
    "Vaping Duty BTA Summary"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation(enrolled = true)),
    getAuthSession,
    getVpdSummary(AuthUser.randomOrganisation().taxIdentifierValue),
    getVpdSummary(AuthUser.contactPreferencePostToPost.taxIdentifierValue)
  )

  setup(
    "Vaping-Duty-Journey-user-without-duty-to-declare",
    "Vaping Duty Journey user without duty to declare"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation(enrolled = true), VapingDutyRequests.ViewYourReturnsUrl),
    getViewYourReturnsPage,
    getCompleteReturnStartPage,
    getCompleteReturnTaskListPage,
    getDeclareDutyPage,
    postDeclareDutyPage(false),
    getDeclareDutySuspendedPage,
    postDeclareDutySuspendedPage(false),
    getCompleteReturnTaskListPage,
    getDeclareSpoiltProductsPage,
    postDeclareSpoiltProductsPage(false),
    getSpoiltAdjustmentCYAPage,
    getCompleteReturnTaskListPage,
    getDeclareAdjustmentsPage,
    postDeclareAdjustmentsPage(false),
    getCompleteReturnTaskListPage
  )

  setup(
    "Vaping-Duty-Journey-submit-return",
    "Vaping Duty Journey Submit Return"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation(enrolled = true), VapingDutyRequests.ViewYourReturnsUrl),
    getViewYourReturnsPage,
    getCompleteReturnStartPage,
    getCompleteReturnTaskListPage,
    getDeclareDutyPage,
    postDeclareDutyPage(true),
    getAmountOfVapingProductsReleasedPage,
    postAmountOfVapingProductsReleasedPage("1000"),
    getDeclareDutyCYAPage,
    getCompleteReturnTaskListPage,
    getDeclareDutySuspendedPage,
    postDeclareDutySuspendedPage(true),
    getAmountOfVapingProductsMovedOrReceivedPage,
    postAmountOfVapingProductsMovedOrReceivedPage("1000", "1000"),
    getDutySuspendedCYAPage,
    getCompleteReturnTaskListPage,
    getDeclareSpoiltProductsPage,
    postDeclareSpoiltProductsPage(true),
    getSelectSpoiltPeriodPage,
    getEnterSpoiltAmountPage,
    postEnterSpoiltAmountPage("5"),
    getSpoiltAdjustmentCYAPage,
    postSpoiltAdjustmentCYAPage(true),
    getSelectSpoiltPeriodPage,
    getEnterSpoiltAmountPage,
    postEnterSpoiltAmountPage("100"),
    getSpoiltCYAWithRemoveLink,
    getRemoveSpoiltAdjustmentPage,
    postRemoveSpoiltAdjustmentPage(true),
    getSpoiltAdjustmentCYAPage,
    postSpoiltAdjustmentCYAPage(false),
    getCompleteReturnTaskListPage,
    getDeclareAdjustmentsPage,
    postDeclareAdjustmentsPage(true),
    getSelectAdjustmentPeriodPage,
    getEnterOverOrUnderDeclarationAmountPage,
    postEnterOverOrUnderDeclarationAmountPage("underDeclared", "5000"),
    getAdjustmentCheckYourAnswersPage,
    postAdjustmentCheckYourAnswersPage(true),
    getSelectAdjustmentPeriodPage,
    getEnterOverOrUnderDeclarationAmountPage,
    postEnterOverOrUnderDeclarationAmountPage("overDeclared", "1000"),
    getAdjustmentCYAWithRemoveLink,
    getRemoveAdjustmentPage,
    postRemoveAdjustmentPage(true),
    getAdjustmentCheckYourAnswersPage,
    postAdjustmentCheckYourAnswersPage(false),
    getAdjustmentReasonPage,
    postAdjustmentReasonPage("Testing"),
    getCompleteReturnTaskListPage,
    getCheckYourAnswersPage,
    postCheckYourAnswersPage(),
    getYourDetailsFullNamePage,
    postYourDetailsFullNamePage("John Smith"),
    getYourDetailsRolePage,
    postYourDetailsRolePage("CEO"),
    getYourDetailsEmailPage,
    postYourDetailsEmailPage("Test@vpd.com"),
    getYourDetailsMiniCyaPage,
    postYourDetailsMiniCyaPage(),
    getReturnDeclarationPage,
    postReturnDeclarationPage(),
    getReturnSubmittedPage
  )

  setup(
    "Vaping-Duty-Journey-View-Your-Returns",
    "Vaping Duty Journey View Your Returns"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation(enrolled = true), VapingDutyRequests.ViewYourReturnsUrl),
    getViewYourReturnsPage,
    getViewIndividualReturnsPage
  )

  setup(
    "Vaping-Duty-Journey-View-Payments",
    "Vaping Duty Journey View Payments"
  ).withRequests(
    getAuthLoginPage,
    postAuthLoginPage(AuthUser.organisation(enrolled = true), VapingDutyRequests.viewPaymentsUrl),
    getViewPaymentsPage
  )

  setup(
    "Vaping-Duty-Journey-Central-Assessment-Pay-Charge",
    "Vaping Duty Journey Central Assessment Pay Charge"
  ).withRequests(
    getAuthLoginPageWithRandomVpdId,
    postAuthLoginPageWithSessionVpdId(AuthUser.organisation(enrolled = true), VapingDutyRequests.viewPaymentsUrl),
    setObligationsScenario("single-due-multiple-overdue"),
    setFinancialDataScenario("central-assessment-from-obligations"),
    getViewPaymentsPageWithCentralAssessment,
    getManageCentralAssessmentPage,
    postManageCentralAssessmentPage("payCharge"),
    getPayCentralAssessmentPage,
    getStartCentralAssessmentPayment
  )

  setup(
    "Vaping-Duty-Journey-Central-Assessment-Submit-Return",
    "Vaping Duty Journey Central Assessment Submit Return"
  ).withRequests(
    getAuthLoginPageWithRandomVpdId,
    postAuthLoginPageWithSessionVpdId(AuthUser.organisation(enrolled = true), VapingDutyRequests.viewPaymentsUrl),
    setObligationsScenario("single-due-multiple-overdue"),
    setFinancialDataScenario("central-assessment-from-obligations"),
    getViewPaymentsPageWithCentralAssessment,
    getManageCentralAssessmentPage,
    postManageCentralAssessmentPage("submitReturn"),
    getCentralAssessmentBeforeYouStartPage,
    getCompleteReturnTaskListPage
  )

  setup(
    "Vaping-Duty-Journey-Central-Assessment-Interest",
    "Vaping Duty Journey Central Assessment Interest"
  ).withRequests(
    getAuthLoginPageWithRandomVpdId,
    postAuthLoginPageWithSessionVpdId(AuthUser.organisation(enrolled = true), VapingDutyRequests.viewPaymentsUrl),
    setFinancialDataScenario("central-assessment-interest"),
    getViewPaymentsPageWithCentralAssessmentInterest
  )

  runSimulation()
}
