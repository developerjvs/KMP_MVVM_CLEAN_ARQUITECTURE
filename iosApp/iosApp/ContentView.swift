import SwiftUI
import SharedLogic

// Pantalla provisional de iOS.
// La interfaz SwiftUI de la plantilla (lista, detalle y favoritos) es una fase futura:
// reutilizará los casos de uso y ViewModels del framework SharedLogic.
struct ContentView: View {
    var body: some View {
        VStack(spacing: 16) {
            Image(systemName: "swift")
                .font(.system(size: 80))
                .foregroundColor(.accentColor)
            Text("Rick and Morty")
                .font(.title)
            Text("Interfaz SwiftUI pendiente")
                .foregroundColor(.secondary)
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity)
        .padding()
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
