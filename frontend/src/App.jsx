import { useState, useEffect } from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import Header from './components/Header';
import MainPage from './pages/MainPage';
import PostDetailPage from './pages/PostDetailPage';
import PostFormPage from './pages/PostFormPage';

// 나중에 Mock API 사이트(예: MockAPI.io) 또는 Spring Boot 주소를 여기에 입력하면 됩니다.
const API_URL = 'https://6adea6d84e88f1bba4a53a01.mockapi.io/mobokka';

function App() {
  const [posts, setPosts] = useState([]);
  const [selectedMenu, setSelectedMenu] = useState('볼거리');
  const [isLoading, setIsLoading] = useState(false);

  // API_URL이 설정되어 있으면 초기 데이터 불러오기
  useEffect(() => {
    if (!API_URL) return;

    const fetchPosts = async () => {
      setIsLoading(true);
      try {
        const response = await fetch(API_URL);
        if (!response.ok) throw new Error('데이터 조회 실패');
        const data = await response.json();
        setPosts(data);
      } catch (error) {
        console.error('목록 조회 오류:', error);
      } finally {
        setIsLoading(false);
      }
    };

    fetchPosts();
  }, []);

  // 게시글 등록 (API_URL이 없으면 현재 화면 상태에 임시 추가)
  const handleAddPost = async (newPostData) => {
    if (API_URL) {
      try {
        const response = await fetch(API_URL, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(newPostData),
        });
        const created = await response.json();
        setPosts((prev) => [created, ...prev]);
        return created.id;
      } catch (error) {
        console.error('등록 오류:', error);
        return null;
      }
    }

    const tempPost = {
      ...newPostData,
      id: Date.now(),
    };
    setPosts((prev) => [tempPost, ...prev]);
    return tempPost.id;
  };

  // 게시글 삭제
  const handleDeletePost = async (postId) => {
    if (API_URL) {
      try {
        await fetch(`${API_URL}/${postId}`, { method: 'DELETE' });
      } catch (error) {
        console.error('삭제 오류:', error);
      }
    }

    setPosts((prev) => prev.filter((post) => String(post.id) !== String(postId)));
  };

  return (
      <div className="app-wrapper">
        <Header selectedMenu={selectedMenu} onSelectMenu={setSelectedMenu} />

        <main className="main-container">
          <Routes>
            <Route path="/" element={<Navigate to="/main" replace />} />
            <Route
                path="/main"
                element={
                  <MainPage
                      posts={posts}
                      selectedMenu={selectedMenu}
                      isLoading={isLoading}
                  />
                }
            />
            <Route
                path="/posts/:id"
                element={
                  <PostDetailPage posts={posts} onDeletePost={handleDeletePost} />
                }
            />
            <Route
                path="/posts/new"
                element={<PostFormPage onAddPost={handleAddPost} />}
            />
          </Routes>
        </main>

        <footer className="footer">
          <div className="footer-inner">
            <span className="footer-logo">모보까</span>
            <span className="footer-divider">|</span>
            <span>한동대학교 캠퍼스 볼거리·동아리 플랫폼</span>
          </div>
        </footer>
      </div>
  );
}

export default App;