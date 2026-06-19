import { Navigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

function ProtectedRoute({ children }) {
    const { user, loading } = useAuth();

    if (loading) {
        return <div>로딩 중...</div>;
    }

    if (!user) {
        return <Navigate to="/login" replace />;
    }

    return children;
}

// App.js
function App() {
    return (
        <AuthProvider>
            <Routes>
                <Route path="/login" element={<LoginPage />} />
                <Route path="/posts" element={<PostListPage />} />
                <Route
                    path="/posts/new"
                    element={
                        <ProtectedRoute>
                            <PostWritePage />
                        </ProtectedRoute>
                    }
                />
            </Routes>
        </AuthProvider>
    );
}
