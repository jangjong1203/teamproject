import { useState, useEffect } from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import Header from './components/Header';
import MainPage from './pages/MainPage';
import PostDetailPage from './pages/PostDetailPage';
import PostFormPage from './pages/PostFormPage';
import LoginPage from './pages/LoginPage';

const BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080';
const POSTS_API_URL = `${BASE_URL}/api/posts`;
const AUTH_API_URL = `${BASE_URL}/api/auth`;

function mapPost(post) {
  return {
    id: post.postId,
    menuType: post.menuType || '볼거리',
    category: post.category || '공연',
    title: post.title || '제목 없음',
    clubName: post.clubName || '동아리 미지정',
    summary: post.summary || '',
    description: post.description || '',
    date: post.date || '추후 공지',
    location: post.location || '교내',
    contact: post.contact || '문의처 미입력',
    isRecruiting: Boolean(post.isRecruiting),
    recruitmentUrl: post.recruitmentUrl || '',
    clubId: post.clubId,
  };
}

async function extractErrorMessage(response, defaultMessage) {
  try {
    const errorData = await response.json();
    if (errorData && errorData.message) {
      return `${errorData.message} (${response.status})`;
    }
  } catch (e) {
    // JSON 본문이 없는 경우 기본 메시지 사용
  }
  return `${defaultMessage} (${response.status})`;
}

function App() {
  const [posts, setPosts] = useState([]);
  const [selectedMenu, setSelectedMenu] = useState('볼거리');
  const [isLoading, setIsLoading] = useState(false);
  const [currentUser, setCurrentUser] = useState(null);

  useEffect(() => {
    async function loadInitialData() {
      setIsLoading(true);
      try {
        const postRes = await fetch(POSTS_API_URL, {
          credentials: 'include',
        });
        if (postRes.ok) {
          const data = await postRes.json();
          const mappedList = [];
          for (let i = 0; i < data.length; i++) {
            mappedList.push(mapPost(data[i]));
          }
          setPosts(mappedList);
        }
      } catch (error) {
        console.error('목록 조회 오류:', error);
      } finally {
        setIsLoading(false);
      }

      try {
        const meRes = await fetch(`${AUTH_API_URL}/me`, {
          credentials: 'include',
        });
        if (meRes.ok) {
          const userData = await meRes.json();
          setCurrentUser(userData);
        }
      } catch (error) {
        console.error('세션 확인 오류:', error);
      }
    }

    loadInitialData();
  }, []);

  async function handleAddPost(newPostData) {
    const requestBody = {
      menuType: newPostData.menuType,
      category: newPostData.category,
      title: newPostData.title,
      summary: newPostData.summary,
      description: newPostData.description,
      date: newPostData.date ? newPostData.date : null,
      location: newPostData.location || '교내',
      contact: newPostData.contact || '문의처 미입력',
      isRecruiting: Boolean(newPostData.isRecruiting),
      recruitmentUrl: newPostData.recruitmentUrl || null,
    };

    try {
      const response = await fetch(POSTS_API_URL, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        credentials: 'include',
        body: JSON.stringify(requestBody),
      });

      if (!response.ok) {
        const msg = await extractErrorMessage(response, '등록 실패');
        alert(msg);
        return null;
      }

      const createdPost = await response.json();
      const mappedPost = mapPost(createdPost);
      setPosts((prev) => [mappedPost, ...prev]);
      return mappedPost.id;
    } catch (error) {
      console.error('등록 오류:', error);
      alert('서버와 연결할 수 없습니다. 백엔드가 켜져 있는지 확인해 주세요.');
      return null;
    }
  }

  async function handleDeletePost(postId) {
    try {
      const response = await fetch(`${POSTS_API_URL}/${postId}`, {
        method: 'DELETE',
        credentials: 'include',
      });

      if (!response.ok) {
        const msg = await extractErrorMessage(response, '삭제 실패');
        alert(msg);
        return;
      }

      const remaining = [];
      for (let i = 0; i < posts.length; i++) {
        if (String(posts[i].id) !== String(postId)) {
          remaining.push(posts[i]);
        }
      }
      setPosts(remaining);
    } catch (error) {
      console.error('삭제 오류:', error);
      alert('서버와 연결할 수 없습니다.');
    }
  }

  function handleLoginSuccess(user) {
    setCurrentUser(user);
  }

  async function handleLogout() {
    try {
      await fetch(`${AUTH_API_URL}/logout`, {
        method: 'POST',
        credentials: 'include',
      });
    } catch (error) {
      console.error('로그아웃 오류:', error);
    } finally {
      setCurrentUser(null);
    }
  }

  return (
      <div className="app-wrapper">
        <Header
            selectedMenu={selectedMenu}
            onSelectMenu={setSelectedMenu}
            currentUser={currentUser}
            onLogout={handleLogout}
        />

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
                element={
                  <PostFormPage
                      onAddPost={handleAddPost}
                      currentUser={currentUser}
                  />
                }
            />
            <Route
                path="/login"
                element={<LoginPage onLoginSuccess={handleLoginSuccess} />}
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