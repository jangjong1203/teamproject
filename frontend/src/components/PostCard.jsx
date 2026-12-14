import { Link } from 'react-router-dom';

function PostCard({ post, posterUrl }) {
    return (
        <Link to={`/posts/${post.id}`} className="post-card">
            {posterUrl && (
                <div className="post-card-poster">
                    <img src={posterUrl} alt={`${post.clubName} 포스터`} />
                </div>
            )}

            <div className="post-card-top">
                <span className="category-badge">{post.category}</span>
                <span
                    className={
                        post.isRecruiting ? 'status-badge recruiting' : 'status-badge closed'
                    }
                >
          {post.isRecruiting ? '진행중' : '마감'}
        </span>
            </div>

            <h3 className="post-title">{post.title}</h3>
            <p className="post-club">{post.clubName}</p>
            <p className="post-summary">{post.summary}</p>

            <div className="post-card-footer">
                <span>{post.date}</span>
                <span>{post.location}</span>
            </div>
        </Link>
    );
}

export default PostCard;