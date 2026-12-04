
import { NavLink, Outlet } from "react-router-dom";

function MainLayout() {
    return (
        <div className="app-layout">
            <aside className="sidebar">
                <div className="brand">
                    <h2>TRIURG</h2>
                    <span>Emergency Management</span>
                </div>

                <nav className="sidebar-nav">
                    <NavLink to="/" end>
                        Dashboard
                    </NavLink>

                    <NavLink to="/attentions/new">
                        Nueva atención
                    </NavLink>

                    <NavLink to="/attentions/waiting">
                        Cola de espera
                    </NavLink>
                </nav>

                <div className="sidebar-footer">
                    Sistema de gestión de urgencias
                </div>
            </aside>

            <main className="main-content">
                <header className="topbar">
                    <span>Gestión de urgencias</span>
                    <span>Panel administrativo</span>
                </header>

                <div className="content-area">
                    <Outlet />
                </div>
            </main>
        </div>
    );
}

export default MainLayout;
