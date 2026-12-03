# Design-pattern---Facade_DI_Factory_Strategy_Decorator

| Pattern / Concept | Assessment | Feedback |
|----------|------------|----------|
| Facade | ✅ Good | `OrderFacade` provides a simplified entry point and coordinates multiple services. |
| Dependency Injection | ✅ Good | Constructor injection avoids creating service dependencies inside the Facade. |
| Factory | ✅ Good | `PaymentFactory` encapsulates payment object creation. |
| Strategy | ✅ Good | `Payment` interface allows interchangeable payment implementations. |
| Decorator | ✅ Good | `FestiveDiscount` wraps another `Discount` and adds behavior. |
| Separation of Concerns | ⚠️ Needs Improvement | `DiscountService` is injected but currently unused. Discount calculation logic lives inside the Facade instead of the dedicated service. |

## Summary

This project demonstrates the combined usage of multiple design patterns:

- **Facade Pattern** through `OrderFacade`
- **Dependency Injection** via constructor-based dependency injection
- **Factory Pattern** through `PaymentFactory`
- **Strategy Pattern** via interchangeable payment implementations (`UPI`, `Card`, `Cash`)
- **Decorator Pattern** through `Discount`, `BasicDiscount`, and `FestiveDiscount`

### Suggested Improvement

Move discount-related logic from `OrderFacade` to `DiscountService` to achieve better separation of concerns and adhere more closely to the Single Responsibility Principle (SRP).
