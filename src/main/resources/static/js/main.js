// =============================================
// EduPortal - Main JavaScript
// =============================================

document.addEventListener('DOMContentLoaded', function () {

    // ---- Auto-dismiss flash messages ----
    const flashMessages = document.querySelectorAll('.flash-message');
    flashMessages.forEach(function (msg) {
        setTimeout(function () {
            msg.style.opacity = '0';
            msg.style.transform = 'translateX(30px)';
            msg.style.transition = 'all 0.5s ease';
            setTimeout(() => msg.remove(), 500);
        }, 5000);
    });

    // ---- User Menu Dropdown Toggle ----
    const userMenu = document.getElementById('user-menu-toggle');
    if (userMenu) {
        userMenu.addEventListener('click', function (e) {
            e.stopPropagation();
            this.classList.toggle('open');
        });
        document.addEventListener('click', function () {
            userMenu.classList.remove('open');
        });
    }

    // ---- Staggered Card Animation ----
    const cards = document.querySelectorAll('.course-card');
    cards.forEach(function (card, i) {
        card.style.animationDelay = (i * 0.07) + 's';
    });

    const tableRows = document.querySelectorAll('.table-row-animate');
    tableRows.forEach(function (row, i) {
        row.style.animationDelay = (i * 0.05) + 's';
    });

    // ---- Form submit loading state ----
    const authForm = document.querySelector('.auth-form');
    if (authForm) {
        authForm.addEventListener('submit', function () {
            const submitBtn = this.querySelector('button[type="submit"]');
            if (submitBtn) {
                submitBtn.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Đang xử lý...';
                submitBtn.disabled = true;
            }
        });
    }

    // ---- Smooth scroll for anchors ----
    document.querySelectorAll('a[href^="#"]').forEach(anchor => {
        anchor.addEventListener('click', function (e) {
            const target = document.querySelector(this.getAttribute('href'));
            if (target) {
                e.preventDefault();
                target.scrollIntoView({ behavior: 'smooth' });
            }
        });
    });

    // ---- Navbar scroll effect ----
    const navbar = document.querySelector('.navbar');
    if (navbar) {
        window.addEventListener('scroll', function () {
            if (window.scrollY > 20) {
                navbar.style.boxShadow = '0 4px 20px rgba(0,0,0,0.4)';
            } else {
                navbar.style.boxShadow = 'none';
            }
        });
    }
});

// ---- Password Toggle ----
function togglePassword(inputId, btn) {
    const input = document.getElementById(inputId);
    if (!input) return;
    const isPassword = input.type === 'password';
    input.type = isPassword ? 'text' : 'password';
    const icon = btn.querySelector('i');
    if (icon) {
        icon.className = isPassword ? 'fas fa-eye-slash' : 'fas fa-eye';
    }
}

// ---- Image Preview ----
function previewImage(url) {
    const preview = document.getElementById('img-preview');
    const placeholder = document.getElementById('img-placeholder');
    if (!preview) return;

    if (url && url.trim()) {
        preview.src = url;
        preview.style.display = 'block';
        if (placeholder) placeholder.style.display = 'none';
        preview.onerror = function () {
            this.style.display = 'none';
            if (placeholder) placeholder.style.display = 'flex';
        };
    } else {
        preview.style.display = 'none';
        if (placeholder) placeholder.style.display = 'flex';
    }
}
