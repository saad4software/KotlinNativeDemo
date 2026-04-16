//
// Created by saad on 3/28/26.
//

import Foundation
import Shared
import KMPNativeCoroutinesCombine
import Combine

final class LoginViewModelWrapper: ObservableObject {
    @Published var lastUpdated = Date()

    let viewModel: LoginViewModel = KoinHelper().loginViewModel()
    private var cancellables = Set<AnyCancellable>()

    init() {
        createPublisher(for: viewModel.stateFlow)
            .receive(on: DispatchQueue.main)
            .sink { _ in } receiveValue: { [weak self] _ in
                self?.lastUpdated = Date()
            }
            .store(in: &cancellables)
    }
}
