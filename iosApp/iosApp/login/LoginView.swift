//
// Created by saad on 3/28/26.
//

import SwiftUI
import Shared

struct LoginView: View {
    var onLoginSuccess: () -> Void = {}

    @StateObject private var wrapper = LoginViewModelWrapper()
    @State private var validate = false
    @State private var showErrorAlert = false
    @State private var errorAlertText = ""
    @State private var lastErrorMessage: String?
    @State private var didCompleteLogin = false

    var body: some View {
        let state = wrapper.viewModel.state

        ZStack {
            VStack(spacing: 0) {
                Spacer(minLength: 0)

                Image(systemName: "person.crop.square.fill")
                    .font(.system(size: 72))
                    .foregroundStyle(.blue.gradient)
                    .accessibilityLabel("Logo")

                Text("Login")
                    .font(.title2)
                    .fontWeight(.semibold)
                    .padding(.top, 12)

                Spacer()
                    .frame(height: 20)

                VStack(alignment: .leading, spacing: 8) {
                    TextField("Username", text: Binding(
                        get: { state.username },
                        set: { wrapper.viewModel.onAction(action: LoginActionsOnUsernameUpdate(username: $0)) }
                    ))
                    .textFieldStyle(.roundedBorder)
                    .textInputAutocapitalization(.never)
                    .autocorrectionDisabled()

                    if validate && state.username.trimmingCharacters(in: .whitespacesAndNewlines).isEmpty {
                        Text("Username is required")
                            .font(.caption)
                            .foregroundStyle(.red)
                    }
                }

                VStack(alignment: .leading, spacing: 8) {
                    SecureField("Password", text: Binding(
                        get: { state.password },
                        set: { wrapper.viewModel.onAction(action: LoginActionsOnPasswordUpdate(password: $0)) }
                    ))
                    .textFieldStyle(.roundedBorder)

                    if validate && state.password.trimmingCharacters(in: .whitespacesAndNewlines).isEmpty {
                        Text("Password is required")
                            .font(.caption)
                            .foregroundStyle(.red)
                    }
                }
                .padding(.top, 12)

                Spacer()
                    .frame(height: 20)

                HStack(spacing: 20) {
                    Button("Cancel") {
                        wrapper.viewModel.onCancel()
                    }
                    .buttonStyle(.bordered)

                    Button("Login") {
                        validate = true
                        let username = state.username.trimmingCharacters(in: .whitespacesAndNewlines)
                        let password = state.password.trimmingCharacters(in: .whitespacesAndNewlines)
                        if username.isEmpty {
                            errorAlertText = "Username is required"
                            showErrorAlert = true
                            return
                        }
                        if password.isEmpty {
                            errorAlertText = "Password is required"
                            showErrorAlert = true
                            return
                        }
                        lastErrorMessage = nil
                        wrapper.viewModel.onAction(
                            action: LoginActionsLogin()
                        )
                    }
                    .buttonStyle(.borderedProminent)
                }

                Spacer(minLength: 0)
            }
            .frame(maxWidth: .infinity, maxHeight: .infinity)
            .padding(.horizontal, 24)

            if state.isLoading {
                Color.black.opacity(0.5)
                    .ignoresSafeArea()
                ProgressView()
                    .scaleEffect(1.5)
                    .tint(.white)
            }
        }
        .onChange(of: wrapper.lastUpdated) { _, _ in
            let current = wrapper.viewModel.state

            // Success: navigate to home; ViewModel clears errorMessage on success.
            if !didCompleteLogin, current.loginResponse != nil {
                didCompleteLogin = true
                onLoginSuccess()
                return
            }

            // Failure: show server / network message only when there is no success token.
            if current.loginResponse == nil,
               let message = current.errorMessage,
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

struct LoginView_Previews: PreviewProvider {
    static var previews: some View {
        LoginView()
    }
}
