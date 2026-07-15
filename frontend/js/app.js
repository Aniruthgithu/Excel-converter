// Utility functions for the frontend

function showToast(message, type = 'success') {
    let container = document.getElementById('toast-container');
    if (!container) {
        container = document.createElement('div');
        container.id = 'toast-container';
        document.body.appendChild(container);
    }

    const toast = document.createElement('div');
    toast.className = `toast ${type} animate__animated animate__slideInRight`;
    
    const icon = type === 'success' ? 'fa-check-circle' : 'fa-exclamation-circle';
    toast.innerHTML = `<i class="fas ${icon}"></i> <span>${message}</span>`;
    
    container.appendChild(toast);
    
    setTimeout(() => {
        toast.classList.remove('animate__slideInRight');
        toast.classList.add('animate__fadeOutRight');
        setTimeout(() => toast.remove(), 1000);
    }, 3000);
}

const API_BASE = API_BASE_URL + '/api';

async function apiCall(endpoint, method = 'GET', body = null) {
    const headers = {};
    
    // Check if body is not FormData, then set content type
    if (body && !(body instanceof FormData)) {
        headers['Content-Type'] = 'application/json';
    }

    const token = localStorage.getItem('token');
    if (token) headers['Authorization'] = `Bearer ${token}`;

    const config = { method, headers };
    
    if (body) {
        config.body = body instanceof FormData ? body : JSON.stringify(body);
    }

    try {
        const response = await fetch(API_BASE + endpoint, config);
        
        // Handle non-JSON responses like file downloads
        const contentType = response.headers.get("content-type");
        if (contentType && contentType.includes("application/json")) {
            const data = await response.json();
            if (!response.ok) throw new Error(data.message || data.error || 'API Request Failed');
            return data;
        } else {
            if (!response.ok) throw new Error('API Request Failed');
            return response.blob();
        }
    } catch (error) {
        console.error('API Error:', error);
        if (error.message === 'Failed to fetch' || error.message.includes('ERR_CONNECTION_REFUSED')) {
            throw new Error('Cannot connect to Spring Boot server. Please start the backend.');
        }
        throw error;
    }
}

function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('role');
    localStorage.removeItem('name');
    window.location.href = 'login.html';
}

// Highlight active link in sidebar
document.addEventListener('DOMContentLoaded', () => {
    const currentPath = window.location.pathname;
    const navLinks = document.querySelectorAll('.sidebar .nav-links a');
    navLinks.forEach(link => {
        if (link.getAttribute('href') === currentPath.split('/').pop()) {
            link.classList.add('active');
        }
    });
});
