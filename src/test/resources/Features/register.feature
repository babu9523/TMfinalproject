Feature: User Registeration

  Scenario Outline: Customer registeration

    Given user on the register page

    When user enter the registration details "<username>","<email>","<password>" ,"<confirmPassword>"

    Then customer registration successful

    Examples:
      | username | email                  | password | confirmPassword |
      | lekshmi  | lekshmi123@yopmail.com | test@123 | test@123        |





