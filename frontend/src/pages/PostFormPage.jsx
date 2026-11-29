import { useState } from 'react';
import { useNavigate } from 'react-router-dom';

const MENU_TABS = ['볼거리', '리크루팅', '동아리'];
const CATEGORIES = ['공연', '체험', '스트릿공연', '먹거리', '예배'];

function PostFormPage({ onAddPost }) {
    const navigate = useNavigate();

    const [formData, setFormData] = useState({
        menuType: '볼거리',
        category: '공연',
        title: '',
        clubName: '',
        summary: '',
        description: '',
        date: '',
        location: '',
        contact: '',
        isRecruiting: true,
    });

    const handleChange = (e) => {
        const { name, value, type, checked } = e.target;
        setFormData((prev) => ({
            ...prev,
            [name]: type === 'checkbox' ? checked : value,
        }));
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        const createdId = await onAddPost({
            ...formData,
            date: formData.date || '추후 공지',
            location: formData.location || '교내',
            contact: formData.contact || '문의처 미입력',
        });

        if (createdId) {
            navigate(`/posts/${createdId}`);
        } else {
            navigate('/main');
        }
    };

    return (
        <section className="form-card">
            <h1>새 게시글 등록</h1>
            <p className="form-helper">
                등록한 글은 메인 화면 목록에 바로 반영됩니다.
            </p>

            <form onSubmit={handleSubmit} className="post-form">
                <div className="form-row">
                    <div className="form-group">
                        <label htmlFor="menuType">메뉴 구분 *</label>
                        <select
                            id="menuType"
                            name="menuType"
                            value={formData.menuType}
                            onChange={handleChange}
                        >
                            {MENU_TABS.map((menu) => (
                                <option key={menu} value={menu}>
                                    {menu}
                                </option>
                            ))}
                        </select>
                    </div>

                    <div className="form-group">
                        <label htmlFor="category">카테고리 *</label>
                        <select
                            id="category"
                            name="category"
                            value={formData.category}
                            onChange={handleChange}
                        >
                            {CATEGORIES.map((category) => (
                                <option key={category} value={category}>
                                    {category}
                                </option>
                            ))}
                        </select>
                    </div>
                </div>

                <div className="form-row">
                    <div className="form-group">
                        <label htmlFor="title">제목 *</label>
                        <input
                            id="title"
                            name="title"
                            type="text"
                            required
                            value={formData.title}
                            onChange={handleChange}
                            placeholder="예: 하향 가을 정기 공연"
                        />
                    </div>

                    <div className="form-group">
                        <label htmlFor="clubName">동아리 / 주최명 *</label>
                        <input
                            id="clubName"
                            name="clubName"
                            type="text"
                            required
                            value={formData.clubName}
                            onChange={handleChange}
                            placeholder="예: 하향(HAHYANG)"
                        />
                    </div>
                </div>

                <div className="form-group">
                    <label htmlFor="summary">한 줄 요약 *</label>
                    <input
                        id="summary"
                        name="summary"
                        type="text"
                        required
                        value={formData.summary}
                        onChange={handleChange}
                        placeholder="카드 목록에 표시될 짧은 소개를 입력하세요."
                    />
                </div>

                <div className="form-group">
                    <label htmlFor="description">상세 내용 *</label>
                    <textarea
                        id="description"
                        name="description"
                        rows="4"
                        required
                        value={formData.description}
                        onChange={handleChange}
                        placeholder="행사 일정, 지원 방법, 안내 사항 등을 입력하세요."
                    />
                </div>

                <div className="form-row">
                    <div className="form-group">
                        <label htmlFor="date">일정 / 마감일</label>
                        <input
                            id="date"
                            name="date"
                            type="text"
                            value={formData.date}
                            onChange={handleChange}
                            placeholder="예: 2026-12-05 19:00"
                        />
                    </div>

                    <div className="form-group">
                        <label htmlFor="location">장소</label>
                        <input
                            id="location"
                            name="location"
                            type="text"
                            value={formData.location}
                            onChange={handleChange}
                            placeholder="예: 학생회관 1층 대강당"
                        />
                    </div>
                </div>

                <div className="form-group">
                    <label htmlFor="contact">문의처 (인스타/이메일)</label>
                    <input
                        id="contact"
                        name="contact"
                        type="text"
                        value={formData.contact}
                        onChange={handleChange}
                        placeholder="예: @club_official"
                    />
                </div>

                <label className="checkbox-label">
                    <input
                        type="checkbox"
                        name="isRecruiting"
                        checked={formData.isRecruiting}
                        onChange={handleChange}
                    />
                    현재 진행중 / 모집중으로 표시
                </label>

                <div className="form-actions">
                    <button
                        type="button"
                        className="btn-secondary"
                        onClick={() => navigate('/main')}
                    >
                        취소
                    </button>
                    <button type="submit" className="btn-primary">
                        등록하기
                    </button>
                </div>
            </form>
        </section>
    );
}

export default PostFormPage;
