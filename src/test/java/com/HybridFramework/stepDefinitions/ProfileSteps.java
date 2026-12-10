package com.HybridFramework.stepDefinitions;

import com.HybridFramework.pages.AccountPage;
import com.HybridFramework.pages.ProfilePage;
import io.cucumber.java.en.And;

public class ProfileSteps {

    ProfilePage profilePage = new ProfilePage();
    AccountPage accountPage=new AccountPage();
    @And("User clicks on profile page")
    public void Userclicksonprofilepage()
    {
        accountPage.clickonProfileIcon();
        accountPage.clickonprofileLink();

    }

    @And("User should enter current password")
    public void enterCurrentPassword() {
        profilePage.enterCurrentpass();
    }

    @And("User should enter new password")
    public void enterNewPassword() {
        profilePage.enterNewpass();
    }

    @And("User should enter confirm new password")
    public void enterConfirmPassword() {
        profilePage.enterConfirmpass();
    }

    @And("clicks on change password")
    public void clickChangePassword() {
        profilePage.clickonChangeBtn();
    }


}
