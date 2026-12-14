import { Link, useNavigate } from 'react-router-dom';

const MENU_TABS = ['볼거리', '리크루팅', '동아리'];

function Header({ selectedMenu, onSelectMenu, currentUser, onLogout }) {
    const navigate = useNavigate();

    function handleWriteClick(e) {
        if (!currentUser) {
            e.preventDefault();
            alert('로그인 후 이용해 주세요.');
            navigate('/login');
        }
    }

    const isClubAdmin =
        currentUser &&
        currentUser.role === 'CLUB_ADMIN' &&
        currentUser.clubId;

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
                    <Link to="/posts/new" className="btn-write" onClick={handleWriteClick}>
                        + 글쓰기
                    </Link>

                    {isClubAdmin && (
                        <Link to="/club/poster" className="btn-poster">
                            포스터 관리
                        </Link>
                    )}

                    {currentUser ? (
                        <>
              <span style={{ fontSize: '14px', color: '#475569' }}>
                {currentUser.email}
              </span>
                            <button
                                type="button"
                                className="btn-login"
                                onClick={onLogout}
                            >
                                로그아웃
                            </button>
                        </>
                    ) : (
                        <Link to="/login" className="btn-login">
                            로그인
                        </Link>
                    )}
                </div>
            </div>
        </header>
    );
}

export default Header;