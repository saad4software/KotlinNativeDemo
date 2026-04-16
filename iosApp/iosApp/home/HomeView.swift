//
// Created by saad on 3/29/26.
//

import SwiftUI
import Shared

struct HomeView: View {

    var onProfile: () -> Void = {}
    var onProducts: () -> Void = {}

    var body: some View {
        VStack {

            Text("Home Screen")

            Button("Profile") {
                onProfile()
            }

            Button("Products") {
                onProducts()
            }

        }
        .frame(
            maxWidth: .infinity,
            maxHeight: .infinity,
            alignment: .top,
        )
        .padding()
    }
}