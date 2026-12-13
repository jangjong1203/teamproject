import { useState } from 'react';
import { useNavigate } from 'react-router-dom';

const BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080';
const AUTH_API_URL = `${BASE_URL}/api/auth`;

function LoginPage({ onLoginSuccess }) {
    const navigate = useNavigate();

    const [isSignup, setIsSignup] = useState(false);
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [passwordConfirm, setPasswordConfirm] = useState('');
    const [errorMessage, setErrorMessage] = useState('');

    function handleToggleMode() {
        setIsSignup(!isSignup);
        setErrorMessage('');
        setPassword('');
        setPasswordConfirm('');
    }

    async function handleSubmit(e) {
        e.preventDefault();
        setErrorMessage('');

        if (isSignup && password !== passwordConfirm) {
            setErrorMessage('비밀번호가 일치하지 않습니다.');
            return;
        }

        const endpoint = isSignup ? `${AUTH_API_URL}/signup` : `${AUTH_API_URL}/login`;

        try {
            const response = await fetch(endpoint, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                credentials: 'include',
                body: JSON.stringify({
                    email: email,
                    password: password,
                }),
            });

            if (!response.ok) {
                let message = isSignup ? '회원가입에 실패했습니다.' : '로그인에 실패했습니다.';
                try {
                    const errorData = await response.json();
                    if (errorData && errorData.message) {
                        message = errorData.message;
                    }
                } catch (err) {
                    // 기본 메시지 유지
                }
                setErrorMessage(message);
                return;
            }

            if (isSignup) {
                alert('회원가입이 완료되었습니다. 로그인해 주세요.');
                setIsSignup(false);
                setPassword('');
                setPasswordConfirm('');
                return;
            }

            const userData = await response.json();
            onLoginSuccess(userData);
            navigate('/main');
        } catch (error) {
            console.error('인증 요청 오류:', error);
            setErrorMessage('서버와 연결할 수 없습니다. 백엔드 실행 상태를 확인해 주세요.');
        }
    }

    return (
        <section className="form-card" style={{ maxWidth: '460px', margin: '40px auto' }}>
            <h1>{isSignup ? '회원가입' : '로그인'}</h1>
            <p className="form-helper">
                {isSignup
                    ? '모보까 계정을 만들어 주세요. (비밀번호 4자 이상)'
                    : '모보까 계정으로 로그인해 주세요. (동아리 글쓰기 테스트: club@handong.ac.kr / club1234)'}
            </p>

            <form onSubmit={handleSubmit} className="post-form">
                <div className="form-group">
                    <label htmlFor="email">이메일 *</label>
                    <input
                        id="email"
                        type="email"
                        required
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                        placeholder="example@handong.ac.kr"
                    />
                </div>

                <div className="form-group">
                    <label htmlFor="password">비밀번호 *</label>
                    <input
                        id="password"
                        type="password"
                        required
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        placeholder="비밀번호를 입력하세요"
                    />
                </div>

                {isSignup && (
                    <div className="form-group">
                        <label htmlFor="passwordConfirm">비밀번호 확인 *</label>
                        <input
                            id="passwordConfirm"
                            type="password"
                            required
                            value={passwordConfirm}
                            onChange={(e) => setPasswordConfirm(e.target.value)}
                            placeholder="비밀번호를 한 번 더 입력하세요"
                        />
                    </div>
                )}

                {errorMessage && (
                    <p style={{ color: '#e11d48', fontSize: '14px', margin: '0' }}>
                        {errorMessage}
                    </p>
                )}

                <div className="form-actions">
                    <button
                        type="button"
                        className="btn-secondary"
                        onClick={handleToggleMode}
                    >
                        {isSignup ? '로그인으로 돌아가기' : '회원가입'}
                    </button>
                    <button type="submit" className="btn-primary">
                        {isSignup ? '가입하기' : '로그인'}
                    </button>
                </div>
            </form>
        </section>
    );
}

export default LoginPage;