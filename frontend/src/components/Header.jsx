import { Link } from 'react-router-dom';

const MENU_TABS = ['볼거리', '리크루팅', '동아리'];

function Header({ selectedMenu, onSelectMenu }) {
    return (
        <header className="header">
            <div className="header-inner">
                <Link to="/main" className="logo" onClick={() => onSelectMenu('볼거리')}>
                    모보까
                </Link>

                <nav className="nav-menu">
                    {MENU_TABS.map((menu) => (
                        <Link
                            key={menu}
                            to="/main"
                            className={selectedMenu === menu ? 'nav-tab active' : 'nav-tab'}
                            onClick={() => onSelectMenu(menu)}
                        >
                            {menu}
                        </Link>
                    ))}
                </nav>

                <div className="header-actions">
                    <Link to="/posts/new" className="btn-write">
                        + 글쓰기
                    </Link>
                    <button
                        type="button"
                        className="btn-login"
                        onClick={() => alert('로그인 기능은 14주차 Spring Security 연동 시 구현됩니다.')}
                    >
                        로그인
                    </button>
                </div>
            </div>
        </header>
    );
}

export default Header;