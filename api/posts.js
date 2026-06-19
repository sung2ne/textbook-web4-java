import api from './axios';

export const postApi = {
    // 게시글 목록
    getPosts: (page = 0, size = 10) =>
        api.get('/posts', { params: { page, size } }),

    // 게시글 상세
    getPost: (id) =>
        api.get(`/posts/${id}`),

    // 게시글 작성
    createPost: (data) =>
        api.post('/posts', data),

    // 게시글 수정
    updatePost: (id, data) =>
        api.put(`/posts/${id}`, data),

    // 게시글 삭제
    deletePost: (id) =>
        api.delete(`/posts/${id}`),

    // 검색
    searchPosts: (keyword, page = 0, size = 10) =>
        api.get('/posts/search', { params: { keyword, page, size } }),
};

// api/users.js
export const userApi = {
    // 회원가입
    signUp: (data) =>
        api.post('/users/signup', data),

    // 로그인
    login: (data) =>
        api.post('/users/login', data),

    // 로그아웃
    logout: () =>
        api.post('/users/logout'),

    // 내 정보
    getMe: () =>
        api.get('/users/me'),
};
