//
// Created by saad on 4/12/26.
//

import Foundation
import Shared
import KMPNativeCoroutinesCombine
import Combine

final class ProfileViewModelWrapper: ObservableObject {
    @Published var lastUpdated = Date()

    let viewModel: ProfileViewModel = KoinHelper().profileViewModel()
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

