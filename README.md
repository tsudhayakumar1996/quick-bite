# quick-bite
methods:
navController.navigate(ItemDetailRoute(3))
[Menu]  →  [Menu, ItemDetail(3)]

navController.navigate(CartRoute) { launchSingleTop = true }
[Menu, Cart]  →  [Menu, Cart]   ← already on top: so nothing added

navController.navigate(OrderPlacedRoute(total)) {
    popUpTo(MenuRoute)  // inclusive = false by default
}
[Menu, ItemDetail, Cart]  →  pop to Menu → [Menu]  →  push → [Menu, OrderPlaced]

navController.popBackStack()
[Menu, ItemDetail, Cart]  →  [Menu, ItemDetail]

navController.popBackStack(MenuRoute, inclusive = true)
[Menu, ItemDetail, Cart]  →  [] // app doesn't close, but it's empty

navController.navigateUp() 
.it removes the top screen, the same as popBackStack()
.How it differs from popBackStack()
.this app can open from any other parent app deep link
.so the stack only see the current top screen
[ItemDetail(3)]

popBackStack() → []   ← blank screen
navigateUp() → opens this app's parent screen (Menu)