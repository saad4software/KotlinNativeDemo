//
// Created by saad on 3/29/26.
//

import SwiftUI
import Shared

struct AppNavigation: View {
    @State private var path = NavigationPath()

    var body: some View {
        NavigationStack(path: $path) {
            LoginView(
                onLoginSuccess: {
                    path.append(AppRoutes.home)
                }
            )
            .navigationTitle("Login")
            .navigationBarTitleDisplayMode(.inline)
            .navigationDestination(for: AppRoutes.self) { route in
                switch route {
                case .home:
                    HomeView(
                        onProfile: {
                            path.append(AppRoutes.profile)
                        },
                        onProducts: {
                            path.append(AppRoutes.products)
                        }
                    )
                    .navigationTitle("Home")
                    .navigationBarTitleDisplayMode(.inline)
                    .navigationBarBackButtonHidden(true)

                case .login:
                    LoginView(
                        onLoginSuccess: {
                            path.append(AppRoutes.home)
                        }
                    )
                    .navigationTitle("Login")
                    .navigationBarTitleDisplayMode(.inline)
                    .navigationBarBackButtonHidden(true)


                case .profile:
                    ProfileScreen()
                        .navigationTitle("Profile")
                        .navigationBarTitleDisplayMode(.inline)

                case .products:
                    ProductScreen()
                        .navigationTitle("Products")
                        .navigationBarTitleDisplayMode(.inline)
                }

            }
        }
    }
}