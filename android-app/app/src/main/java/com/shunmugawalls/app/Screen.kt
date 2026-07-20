package com.shunmugawalls.app

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("home", "Home")
    object Services : Screen("services", "Services")
    object Projects : Screen("projects", "Projects")
    object Reviews : Screen("reviews", "Reviews")
    object Calculator : Screen("calculator", "Calculator")
    object Booking : Screen("booking", "Book Now")
}
