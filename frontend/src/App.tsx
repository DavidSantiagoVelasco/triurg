
import { Navigate, Route, Routes } from "react-router-dom";
import MainLayout from "./components/layout/MainLayout";
import RegisterAttentionPage from "./pages/RegisterAttentionPage";

function App() {
    return (
        <Routes>
            <Route element={<MainLayout />}>
                <Route path="/" element={<Navigate to="/attentions/new" replace />} />
                <Route
                    path="/attentions/new"
                    element={<RegisterAttentionPage />}
                />
            </Route>
        </Routes>
    );
}

export default App;
