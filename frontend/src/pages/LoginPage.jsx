import { useState } from 'react';
import { useNavigate } from 'react-router-dom';

function LoginPage({ onLoginSuccess }) {
    const navigate = useNavigate();

    const [isSignup, setIsSignup] = useState(false);
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [passwordConfirm, setPasswordConfirm] = useState('');
    const [role, setRole] = useState('USER');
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

        // TODO: 백엔드 Spring Security 연동 시 /api/auth/signup 또는 /api/auth/login 호출로 변경
        if (isSignup) {
            alert('회원가입 완료! (임시) 이제 로그인해 주세요.');
            setIsSignup(false);
            setPassword('');
            setPasswordConfirm('');
            return;
        }

        onLoginSuccess({
            email: email,
            role: role,
        });
        navigate('/main');
    }

    return (
        <section className="form-card" style={{ maxWidth: '460px', margin: '40px auto' }}>
            <h1>{isSignup ? '회원가입' : '로그인'}</h1>
            <p className="form-helper">
                {isSignup
                    ? '동아리 정보를 등록·관리하려면 계정을 만들어 주세요.'
                    : '모보까 계정으로 로그인해 주세요.'}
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
                    <>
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

                        <div className="form-group">
                            <label htmlFor="role">계정 유형 *</label>
                            <select
                                id="role"
                                value={role}
                                onChange={(e) => setRole(e.target.value)}
                            >
                                <option value="USER">일반 학생 (USER)</option>
                                <option value="ADMIN">동아리 운영자 (ADMIN)</option>
                            </select>
                        </div>
                    </>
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