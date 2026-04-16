//
// Created by saad on 3/30/26.
//

import Foundation
import Shared
import KMPNativeCoroutinesCombine
import Combine


final class ProductViewModelWrapper: ObservableObject {
    @Published var lastUpdated = Date()

    let viewModel: ProductViewModel = KoinHelper().productsViewModel()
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