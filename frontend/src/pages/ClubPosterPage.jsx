import { useState, useEffect, useRef } from 'react';
import { Link } from 'react-router-dom';

const MAX_FILE_SIZE = 5 * 1024 * 1024;
const ALLOWED_EXTENSIONS = ['jpg', 'jpeg', 'png', 'webp'];

function ClubPosterPage({ clubs, currentUser, onUploadPoster, resolvePosterUrl }) {
    const fileInputRef = useRef(null);
    const [selectedFile, setSelectedFile] = useState(null);
    const [previewUrl, setPreviewUrl] = useState('');
    const [errorMessage, setErrorMessage] = useState('');
    const [isUploading, setIsUploading] = useState(false);

    useEffect(() => {
        return () => {
            if (previewUrl) {
                URL.revokeObjectURL(previewUrl);
            }
        };
    }, [previewUrl]);

    if (!currentUser || currentUser.role !== 'CLUB_ADMIN' || !currentUser.clubId) {
        return (
            <div className="empty-state">
                <p>동아리 운영자(CLUB_ADMIN) 계정으로 로그인해야 포스터를 관리할 수 있습니다.</p>
                <Link to="/main" className="btn-secondary" style={{ marginTop: '12px' }}>
                    목록으로 돌아가기
                </Link>
            </div>
        );
    }

    let myClub = null;
    for (let i = 0; i < clubs.length; i++) {
        if (String(clubs[i].clubId) === String(currentUser.clubId)) {
            myClub = clubs[i];
            break;
        }
    }

    const currentPosterUrl = myClub ? resolvePosterUrl(myClub.posterUrl) : '';

    function handleFileChange(e) {
        setErrorMessage('');
        const file = e.target.files && e.target.files[0];

        if (previewUrl) {
            URL.revokeObjectURL(previewUrl);
            setPreviewUrl('');
        }

        if (!file) {
            setSelectedFile(null);
            return;
        }

        if (file.size > MAX_FILE_SIZE) {
            setSelectedFile(null);
            setErrorMessage('파일 크기는 5MB 이하여야 합니다.');
            return;
        }

        const parts = file.name.split('.');
        const ext = parts.length > 1 ? parts[parts.length - 1].toLowerCase() : '';
        if (!ALLOWED_EXTENSIONS.includes(ext)) {
            setSelectedFile(null);
            setErrorMessage('JPG, JPEG, PNG, WEBP 파일만 업로드할 수 있습니다.');
            return;
        }

        setSelectedFile(file);
        setPreviewUrl(URL.createObjectURL(file));
    }

    async function handleSubmit(e) {
        e.preventDefault();
        setErrorMessage('');

        if (!selectedFile) {
            setErrorMessage('포스터 파일을 선택해 주세요.');
            return;
        }

        setIsUploading(true);
        const updated = await onUploadPoster(currentUser.clubId, selectedFile);
        setIsUploading(false);

        if (updated) {
            alert('포스터가 업로드되었습니다.');
            setSelectedFile(null);
            if (previewUrl) {
                URL.revokeObjectURL(previewUrl);
                setPreviewUrl('');
            }
            if (fileInputRef.current) {
                fileInputRef.current.value = '';
            }
        }
    }

    return (
        <section className="form-card" style={{ maxWidth: '640px', margin: '0 auto' }}>
            <h1>동아리 포스터 관리</h1>
            <p className="form-helper">
                동아리: <strong>{currentUser.clubName || (myClub && myClub.name) || '내 동아리'}</strong> (JPG, JPEG, PNG, WEBP / 최대 5MB)
            </p>

            <div className="poster-section">
                <h2>현재 등록된 포스터</h2>
                {currentPosterUrl ? (
                    <div className="poster-preview-box">
                        <img
                            src={currentPosterUrl}
                            alt="현재 등록된 동아리 포스터"
                            className="poster-preview-img"
                        />
                        <div style={{ marginTop: '12px' }}>
                            <a href={currentPosterUrl} download className="btn-secondary">
                                포스터 다운로드
                            </a>
                        </div>
                    </div>
                ) : (
                    <div className="empty-state" style={{ padding: '32px 16px' }}>
                        아직 등록된 포스터가 없습니다.
                    </div>
                )}
            </div>

            <form onSubmit={handleSubmit} className="post-form" style={{ marginTop: '24px' }}>
                <div className="form-group">
                    <label htmlFor="posterFile">새 포스터 이미지 선택</label>
                    <input
                        ref={fileInputRef}
                        id="posterFile"
                        type="file"
                        accept=".jpg,.jpeg,.png,.webp"
                        onChange={handleFileChange}
                    />
                </div>

                {previewUrl && (
                    <div className="poster-preview-box">
                        <p className="form-helper" style={{ marginTop: 0 }}>업로드 미리보기</p>
                        <img
                            src={previewUrl}
                            alt="업로드 미리보기"
                            className="poster-preview-img"
                        />
                    </div>
                )}

                {errorMessage && (
                    <p style={{ color: '#e11d48', fontSize: '14px', margin: 0 }}>
                        {errorMessage}
                    </p>
                )}

                <div className="form-actions">
                    <Link to="/main" className="btn-secondary">
                        목록으로
                    </Link>
                    <button type="submit" className="btn-primary" disabled={isUploading}>
                        {isUploading ? '업로드 중...' : '포스터 업로드'}
                    </button>
                </div>
            </form>
        </section>
    );
}

export default ClubPosterPage;