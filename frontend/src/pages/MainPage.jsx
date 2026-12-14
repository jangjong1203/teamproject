import { useState } from 'react';
import PostCard from '../components/PostCard';

const CATEGORIES = ['전체', '공연', '체험', '스트릿공연', '먹거리', '예배'];

function MainPage({ posts, clubs, selectedMenu, isLoading, resolvePosterUrl }) {
    const [selectedCategory, setSelectedCategory] = useState('전체');
    const [searchKeyword, setSearchKeyword] = useState('');

    function findClubPoster(clubId) {
        if (!clubs || !clubId) {
            return '';
        }
        for (let i = 0; i < clubs.length; i++) {
            if (String(clubs[i].clubId) === String(clubId)) {
                return resolvePosterUrl(clubs[i].posterUrl);
            }
        }
        return '';
    }

    const filteredPosts = posts.filter((post) => {
        const matchesMenu = !post.menuType || post.menuType === selectedMenu;
        const matchesCategory =
            selectedCategory === '전체' || post.category === selectedCategory;

        const keyword = searchKeyword.trim().toLowerCase();
        const matchesKeyword =
            keyword === '' ||
            (post.title && post.title.toLowerCase().includes(keyword)) ||
            (post.clubName && post.clubName.toLowerCase().includes(keyword)) ||
            (post.summary && post.summary.toLowerCase().includes(keyword));

        return matchesMenu && matchesCategory && matchesKeyword;
    });

    return (
        <section>
            <div className="hero-banner">
                <h1>한동대 캠퍼스 소식, 한눈에 모보까</h1>
                <p>공연, 체험, 리크루팅, 동아리 정보를 카테고리별로 확인해 보세요.</p>
            </div>

            <div className="category-section">
                <div className="category-header">
                    <h2>카테고리</h2>
                    <input
                        type="text"
                        className="search-input"
                        placeholder="제목, 동아리명, 키워드 검색..."
                        value={searchKeyword}
                        onChange={(e) => setSearchKeyword(e.target.value)}
                    />
                </div>

                <div className="category-tabs">
                    {CATEGORIES.map((category) => (
                        <button
                            key={category}
                            type="button"
                            className={
                                selectedCategory === category
                                    ? 'category-tab active'
                                    : 'category-tab'
                            }
                            onClick={() => setSelectedCategory(category)}
                        >
                            {category}
                        </button>
                    ))}
                </div>
            </div>

            {isLoading ? (
                <div className="empty-state">데이터를 불러오는 중입니다...</div>
            ) : filteredPosts.length === 0 ? (
                <div className="empty-state">
                    현재 진행중인 {selectedMenu} 항목이 없습니다.
                </div>
            ) : (
                <div className="post-grid">
                    {filteredPosts.map((post) => (
                        <PostCard
                            key={post.id}
                            post={post}
                            posterUrl={findClubPoster(post.clubId)}
                        />
                    ))}
                </div>
            )}
        </section>
    );
}

export default MainPage;