//
// Created by saad on 3/21/26.
//

import Foundation
import Shared
import KMPNativeCoroutinesCombine
import Combine


class HomeViewModelWrapper : ObservableObject {
    @Published var lastUpdated = Date()

    let viewModel: HomeViewModel = KoinHelper().homeViewModel()
    private var cancellables = Set<AnyCancellable>()

    init() {
        // Observe the flow, but we don't need to manually copy every field to Swift anymore
        createPublisher(for: viewModel.stateFlow)
        .receive(on: DispatchQueue.main)
        .sink { _ in } receiveValue: { [weak self] _ in
            // Just trigger a refresh; the View will read from viewModel.state directly
            self?.lastUpdated = Date()
        }
        .store(in: &cancellables)
    }

}