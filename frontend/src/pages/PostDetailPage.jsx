import { useParams, useNavigate, Link } from 'react-router-dom';

function PostDetailPage({ posts, onDeletePost }) {
    const { id } = useParams();
    const navigate = useNavigate();

    // Mock API(문자열 ID)와 Spring Boot(숫자 ID) 모두 호환되도록 문자열로 비교
    const post = posts.find((item) => String(item.id) === String(id));

    if (!post) {
        return (
            <div className="empty-state">
                <p>존재하지 않거나 삭제된 게시글입니다.</p>
                <Link to="/main" className="btn-secondary" style={{ marginTop: '12px' }}>
                    목록으로 돌아가기
                </Link>
            </div>
        );
    }

    const handleDelete = async () => {
        const confirmed = window.confirm(`'${post.title}' 글을 삭제할까요?`);
        if (confirmed) {
            await onDeletePost(post.id);
            navigate('/main');
        }
    };

    return (
        <article className="detail-card">
            <div className="detail-header">
                <div>
                    <div className="post-card-top">
                        <span className="category-badge">{post.category}</span>
                        <span
                            className={
                                post.isRecruiting
                                    ? 'status-badge recruiting'
                                    : 'status-badge closed'
                            }
                        >
              {post.isRecruiting ? '진행중' : '마감'}
            </span>
                    </div>
                    <h1 className="detail-title">{post.title}</h1>
                    <p className="detail-subtitle">{post.clubName}</p>
                </div>

                <div className="detail-actions">
                    <Link to="/main" className="btn-secondary">
                        목록으로
                    </Link>
                    <button type="button" className="btn-danger" onClick={handleDelete}>
                        삭제
                    </button>
                </div>
            </div>

            <div className="detail-info-grid">
                <div className="info-box">
                    <strong>메뉴 구분</strong>
                    <span>{post.menuType || '볼거리'}</span>
                </div>
                <div className="info-box">
                    <strong>일정 / 마감일</strong>
                    <span>{post.date || '추후 공지'}</span>
                </div>
                <div className="info-box">
                    <strong>장소</strong>
                    <span>{post.location || '교내'}</span>
                </div>
                <div className="info-box">
                    <strong>문의처</strong>
                    <span>{post.contact || '문의처 미입력'}</span>
                </div>
            </div>

            <div className="detail-section">
                <h2>한 줄 요약</h2>
                <p className="detail-description">{post.summary}</p>
            </div>

            <div className="detail-section">
                <h2>상세 내용</h2>
                <p className="detail-description">{post.description}</p>
            </div>
        </article>
    );
}

export default PostDetailPage;