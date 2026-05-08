package com.victor.ethos.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.victor.ethos.ui.screens.achievement.AchievementScreen
import com.victor.ethos.ui.screens.auth.LogInScreen
import com.victor.ethos.ui.screens.auth.SignUpScreen
import com.victor.ethos.ui.screens.tribecreator.Tribe_creatorScreen
import com.victor.ethos.ui.screens.tribecreator.Tribe_creatorScreenPreview
import com.victor.ethos.ui.screens.tribes.TribesScreen
import com.victor.ethos.ui.screens.contributionsubmission.ContributionSubmissionScreen
import com.victor.ethos.ui.screens.donation.DonationScreen
import com.victor.ethos.ui.screens.donationreceipt.DonationReceiptScreen
import com.victor.ethos.ui.screens.help.HelpScreen
import com.victor.ethos.ui.screens.siteprofile.SiteProfileScreen
import com.victor.ethos.ui.screens.impactcategory.ImpactCategoryScreen
import com.victor.ethos.ui.screens.impacthistory.ImpactHistoryScreen
import com.victor.ethos.ui.screens.impactsuccess.ImpactSuccessScreen
import com.victor.ethos.ui.screens.impactledger.ImpactLedgerScreen
import com.victor.ethos.ui.screens.maindashboard.Main_dashboardScreen
import com.victor.ethos.ui.screens.shadowmap.ShadowMapScreen
import com.victor.ethos.ui.screens.memberdiscovery.MemberDiscoveryScreen
import com.victor.ethos.ui.screens.notificationcentre.NotificationScreen
import com.victor.ethos.ui.screens.onboarding.OnboardingScreen1
import com.victor.ethos.ui.screens.onboarding.OnboardingScreen2
import com.victor.ethos.ui.screens.onboarding.OnboardingScreen3
import com.victor.ethos.ui.screens.onboarding.OnboardingScreen4
import com.victor.ethos.ui.screens.onboarding.OnboardingScreen5
import com.victor.ethos.ui.screens.profile.ProfileScreen
import com.victor.ethos.ui.screens.profilesetting.ProfileSettingsScreen
import com.victor.ethos.ui.screens.settings.SettingsScreen
import com.victor.ethos.ui.screens.leaderboardscreen.LeaderboardScreen
import com.victor.ethos.ui.screens.splash.SplashScreen
import com.victor.ethos.ui.screens.stkpush.StkPushScreen
import com.victor.ethos.ui.screens.tribes.TribeChatScreen


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUT_SPLASH
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUT_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUT_ONBOARDING1) {
            OnboardingScreen1(navController)
        }
        composable(ROUT_ONBOARDING2) {
            OnboardingScreen2(navController)
        }

        composable(ROUT_ONBOARDING3) {
            OnboardingScreen3(navController)
        }

        composable(ROUT_ONBOARDING4) {
            OnboardingScreen4(navController)
        }

        composable(ROUT_ONBOARDING5) {
            OnboardingScreen5(navController)
        }

        composable(ROUT_MAIN_DASHBOARD) {
            Main_dashboardScreen(navController)
        }

        composable(ROUT_SHADOW_MAP) {
            ShadowMapScreen(navController)
        }

        composable(ROUT_IMPACT_LEDGER) {
            ImpactLedgerScreen(navController)
        }

        composable(ROUT_TRIBES) {
            TribesScreen(navController)
        }

        composable(ROUT_TRIBE_CREATOR) {
            Tribe_creatorScreen(navController)
        }

        composable(ROUT_SITE_PROFILE) {
            SiteProfileScreen(navController)

        }

        composable(ROUT_LEADERBOARD) {
            LeaderboardScreen(navController)
        }

        composable(ROUT_PROFILE_SETTINGS) {
            ProfileSettingsScreen(navController)
        }

        composable(ROUT_NOTIFICATION_CENTRE) {
            NotificationScreen(navController)
        }

        composable(ROUT_ACHIEVEMENT) {
            AchievementScreen(navController)
        }

        composable(ROUT_TRIBE_CHAT) {
            TribeChatScreen(navController)
        }

        composable(ROUT_CONTRIBUTION_SUBMISSION) {
            ContributionSubmissionScreen(navController)
        }

        composable(ROUT_IMPACT_SUCCESS) {
            ImpactSuccessScreen(navController)
        }

        composable(ROUT_IMPACT_HISTORY){
            ImpactHistoryScreen(navController)
        }

        composable(ROUT_MEMBER_DISCOVERY){
            MemberDiscoveryScreen(navController)
        }

        composable(ROUT_IMPACT_CATEGORY) {
            ImpactCategoryScreen(navController)
        }

        composable(ROUT_DONATION) {
            DonationScreen(navController)
        }

        composable(ROUT_STK_PUSH) {
            StkPushScreen(navController)
        }

        composable(ROUT_DONATION_RECEIPT) {
            DonationReceiptScreen(navController)
        }

        composable(ROUT_SIGN_UP) {
            SignUpScreen(navController)
        }

        composable(ROUT_LOGIN) {
            LogInScreen(navController)
        }

        composable(ROUT_PROFILE) {
            ProfileScreen(navController)
        }

        composable(ROUT_SETTINGS) {
            SettingsScreen(navController)
        }

        composable(ROUT_HELP) {
            HelpScreen(navController)
        }














    }
}