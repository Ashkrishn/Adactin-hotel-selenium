# Adactin Hotel Automation Testing

End-to-end UI test automation project for the [Adactin Hotel](https://adactinhotelapp.com/) practice web application using **Java**, **Selenium WebDriver**, **TestNG**, and **Maven**.

## Automated Test Flow
1. **Login:** Authenticates into the Adactin Hotel portal.
2. **Search Hotel:** Selects location, hotel, room type, dates, and guest count.
3. **Select Hotel:** Chooses the matching hotel listing.
4. **Book Hotel:** Fills in guest and payment details and submits the reservation.
5. **Booking Confirmation:** Verifies the `BookingConfirm.php` URL using TestNG assertions, captures a confirmation screenshot, and logs out.

## Tech Stack
- **Language:** Java
- **Automation Tool:** Selenium WebDriver
- **Test Framework:** TestNG
- **Build Tool:** Maven
