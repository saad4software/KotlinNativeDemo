//
// Created by saad on 3/29/26.
//

import SwiftUI
import Shared

struct ProfileScreen: View {

    @StateObject private var wrapper = ProfileViewModelWrapper()
    @State private var showErrorAlert = false
    @State private var errorAlertText = ""
    @State private var lastErrorMessage: String?

    var body: some View {
        let state = wrapper.viewModel.state

        ZStack {
            VStack(alignment: .leading, spacing: 8) {
                Text("Profile Screen")
                Text(state.profileResponse?.username ?? "...")
                Text("\(state.profileResponse?.id ?? 0)")
                Text(state.profileResponse?.email ?? "...")
                Text(state.profileResponse?.firstName ?? "...")
                Text(state.profileResponse?.lastName ?? "...")
                Text(state.profileResponse?.gender ?? "...")
                Text(state.profileResponse?.image ?? "...")
            }

            if state.isLoading {
                Color.black.opacity(0.5)
                    .ignoresSafeArea()
                ProgressView()
                    .scaleEffect(1.4)
                    .tint(.white)
            }
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity)
        .onAppear {
            wrapper.viewModel.onAction(action: ProfileActionsGetProfile())
        }
        .onChange(of: wrapper.lastUpdated) { _, _ in
            let current = wrapper.viewModel.state
            if let message = current.errorMessage,
               !message.isEmpty,
               message != lastErrorMessage {
                lastErrorMessage = message
                errorAlertText = message
                showErrorAlert = true
            }
        }
        .alert("Error", isPresented: $showErrorAlert) {
            Button("OK", role: .cancel) {}
        } message: {
            Text(errorAlertText)
        }
    }
}
