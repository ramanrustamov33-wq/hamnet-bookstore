/* ==========================================================================
   HAMNET - GLOBAL SCRIPT (FIXED VERSION)
   ========================================================================== */

// 1. SLIDER FUNKSİYALARI
let slideIndex = 0;
let slideInterval;

window.showSlide = function(n) {
    const slides = document.querySelectorAll('.slide');
    const dots = document.querySelectorAll('.dot');

    if (slides.length === 0) return;

    if (n >= slides.length) {
        slideIndex = 0;
    } else if (n < 0) {
        slideIndex = slides.length - 1;
    } else {
        slideIndex = n;
    }

    slides.forEach(slide => {
        slide.style.display = "none";
        slide.classList.remove('active');
    });

    dots.forEach(dot => {
        dot.classList.remove('active');
    });

    if (slides[slideIndex]) {
        slides[slideIndex].style.display = "block";
        slides[slideIndex].classList.add('active');
    }

    if (dots[slideIndex]) {
        dots[slideIndex].classList.add('active');
    }
};

window.moveSlide = function(n) {
    showSlide(slideIndex + n);
    resetTimer();
};

window.currentSlide = function(n) {
    showSlide(n);
    resetTimer();
};

function resetTimer() {
    clearInterval(slideInterval);
    slideInterval = setInterval(() => {
        moveSlide(1);
    }, 5000);
}

// 2. SƏBƏT HESABLAMALARI
function updateCartTotals() {
    const items = document.querySelectorAll('.cart-item');
    let subtotal = 0;

    items.forEach(item => {
        const priceEl = item.querySelector('.item-price');
        const inputEl = item.querySelector('input');
        if (priceEl && inputEl) {
            const price = parseFloat(priceEl.dataset.price);
            const quantity = parseInt(inputEl.value);
            const lineTotal = price * quantity;

            const lineTotalEl = item.querySelector('.line-total');
            if (lineTotalEl) lineTotalEl.textContent = lineTotal.toFixed(2);

            subtotal += lineTotal;
        }
    });

    // 1. Çatdırılma hesabı (Səbət boşdursa 0, 30-dan azsa 4)
    const deliveryPrice = (subtotal > 0 && subtotal < 30) ? 4.0 : 0.0;
    const finalTotal = subtotal + deliveryPrice;

    // 2. Elementləri yenilə
    document.getElementById('subtotal').textContent = subtotal.toFixed(2) + " ₼";
    document.getElementById('final-total').textContent = finalTotal.toFixed(2) + " ₼";

    const deliveryEl = document.getElementById('delivery-cost');
    if (deliveryEl) {
        deliveryEl.textContent = (deliveryPrice === 0) ? "Pulsuz" : deliveryPrice.toFixed(2) + " ₼";
    }
}
// 3. DOMContentLoaded
document.addEventListener('DOMContentLoaded', () => {

    // Slider
    if (document.querySelector('.slide')) {
        showSlide(0);
        resetTimer();
    }

    // Sticky Header
    const header = document.querySelector('.nav-menu');

    if (header) {

        const sticky = header.offsetTop;

        window.onscroll = () => {

            if (window.pageYOffset > sticky) {
                header.classList.add("sticky");
            } else {
                header.classList.remove("sticky");
            }
        };
    }

    // Səbətə əlavə et
    document.querySelectorAll('.add-to-cart').forEach(btn => {

        btn.addEventListener('click', () => {

            const cartCount = document.querySelector('.cart-count');

            if (cartCount) {

                let current = parseInt(cartCount.textContent) || 0;

                cartCount.textContent = current + 1;
            }

            btn.textContent = "Əlavə edildi!";
            btn.style.background = "#2ecc71";
            btn.style.color = "white";

            setTimeout(() => {

                btn.textContent = "Səbətə at";
                btn.style.background = "none";
                btn.style.color = "#008489";

            }, 2000);
        });
    });

   document.querySelectorAll('.qty-btn').forEach(btn => {
       btn.addEventListener('click', async (e) => {
           const item = e.target.closest('.cart-item');
           const input = item.querySelector('input');
           const productId = item.getAttribute('data-id');

           // 1. Öncə vizualı dəyiş
           let val = parseInt(input.value);
           if (e.target.classList.contains('plus')) val++;
           else if (e.target.classList.contains('minus') && val > 1) val--;
           input.value = val;

           // 2. İNDİ BAZAYA GÖNDƏR (Bu hissə çatışmırdı)
           await fetch('/basket/update', {
               method: 'POST',
               headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
               body: `productId=${productId}&quantity=${val}`
           });

           // 3. Cəmi hesabla
           updateCartTotals();
       });
   });
    // Katalog Menyu
    const katalogBtn = document.getElementById('katalogBtn');
    const katalogMenu = document.getElementById('katalogMenu');
    const wrapper = document.getElementById('katalogWrapper');

    if (katalogBtn && katalogMenu) {

        katalogBtn.addEventListener('click', (e) => {

            e.stopPropagation();

            katalogMenu.classList.toggle('active');
        });

        document.addEventListener('click', (e) => {

            if (wrapper && !wrapper.contains(e.target)) {
                katalogMenu.classList.remove('active');
            }
        });
    }

    // Author Search FIX
    const authorSearch = document.getElementById('authorSearch');

    if (authorSearch) {

        authorSearch.addEventListener('input', function(e) {

            let searchValue = e.target.value.toLowerCase();

            let authors = document.querySelectorAll('.author-item');

            authors.forEach(author => {

                let name = author
                    .querySelector('h3')
                    .textContent
                    .toLowerCase();

                if (name.includes(searchValue)) {
                    author.style.display = 'flex';
                } else {
                    author.style.display = 'none';
                }
            });
        });
    }

    // Product Detail Tabs
    const tabLinks = document.querySelectorAll('.tab-link');
    const tabContents = document.querySelectorAll('.tab-content');

    if (tabLinks.length > 0) {

        tabLinks.forEach(link => {

            link.addEventListener('click', function() {

                // Active sil
                tabLinks.forEach(btn => {
                    btn.classList.remove('active');
                });

                tabContents.forEach(content => {
                    content.classList.remove('active');
                });

                // Aktiv et
                this.classList.add('active');

                const targetId =
                    this.getAttribute('data-target');

                const activeContent =
                    document.getElementById(targetId);

                if (activeContent) {
                    activeContent.classList.add('active');
                }
            });
        });
    }

    // İlk səbət hesabı
    updateCartTotals();
});

// Şifrə görünürlüğü
const togglePassword =
    document.querySelector('.toggle-password');

if (togglePassword) {

    togglePassword.addEventListener('click', function() {

        const passwordInput =
            document.querySelector('#password');

        const type =
            passwordInput.getAttribute('type') === 'password'
                ? 'text'
                : 'password';

        passwordInput.setAttribute('type', type);

        this.querySelector('i')
            .classList.toggle('fa-eye');

        this.querySelector('i')
            .classList.toggle('fa-eye-slash');
    });
}
//ABOUT JS
document.addEventListener('DOMContentLoaded', () => {
    // Sayğac animasiyası
    const counters = document.querySelectorAll('.counter');
    const speed = 100;

    const startCounters = () => {
        counters.forEach(counter => {
            const updateCount = () => {
                const target = +counter.getAttribute('data-target');
                const count = +counter.innerText;
                const inc = target / speed;

                if (count < target) {
                    counter.innerText = Math.ceil(count + inc);
                    setTimeout(updateCount, 20);
                } else {
                    counter.innerText = target.toLocaleString() + "+";
                }
            };
            updateCount();
        });
    };

    // Scroll izləmə (yalnız görünəndə başlasın)
    const observer = new IntersectionObserver((entries) => {
        if(entries[0].isIntersecting) {
            startCounters();
        }
    }, { threshold: 0.5 });

    if(document.querySelector('.stats-row')) {
        observer.observe(document.querySelector('.stats-row'));
    }
});
//WISHLIST
document.querySelectorAll('.wishlist-btn').forEach(button => {
    button.addEventListener('click', function() {
        let productId = this.getAttribute('data-id');
        let icon = this.querySelector('i');

        fetch('/addToWishlist', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            },
            body: 'productId=' + productId
        })
        .then(response => {
            if (response.ok) {
                // Uğurlu olduqda ürəyin içini doldur
                icon.classList.remove('fa-regular');
                icon.classList.add('fa-solid');
                icon.style.color = '#e74c3c'; // Qırmızı rəng
            } else {
                alert('Zəhmət olmasa daxil olun!');
            }
        });
    });
});
//ULDUZLAR//
document.addEventListener('DOMContentLoaded', function() {
    const stars = document.querySelectorAll('#star-rating i');
    const ratingSelect = document.getElementById('rating-select');

    stars.forEach(star => {
        star.addEventListener('click', function() {
            const value = parseInt(this.getAttribute('data-value'));
            ratingSelect.value = value;

            // Bütün ulduzları əvvəlcə boşalt (fa-regular)
            stars.forEach(s => {
                s.classList.remove('fa-solid');
                s.classList.add('fa-regular');
            });

            // Seçilən ulduza qədər olanları doldur (fa-solid)
            for (let i = 0; i < value; i++) {
                stars[i].classList.remove('fa-regular');
                stars[i].classList.add('fa-solid');
            }
        });
    });
});
//KART NOMRESI QAYDALARI

function formatExpiryDate(input) {
    let value = input.value.replace(/\D/g, ''); // Rəqəm olmayanları sil
    if (value.length >= 2) {
        input.value = value.substring(0, 2) + '/' + value.substring(2, 4);
    } else {
        input.value = value;
    }
}

// Yalnız rəqəmlərə icazə ver, hərf və simvolları avtomatik sil
function onlyDigits(inputElement) {
    inputElement.addEventListener('input', function () {
        this.value = this.value.replace(/\D/g, '');
    });

    // Copy-paste zamanı da yoxlama
    inputElement.addEventListener('paste', function (e) {
        e.preventDefault();
        const pastedText = (e.clipboardData || window.clipboardData).getData('text');
        const digitsOnly = pastedText.replace(/\D/g, '').slice(0, this.maxLength);
        this.value = digitsOnly;
    });
}

document.addEventListener('DOMContentLoaded', function () {
    onlyDigits(document.getElementById('cardNumber'));
    onlyDigits(document.getElementById('cvc'));
});


// ==================== Sifariş izləmə (Order Tracking) ====================

function toggleTracking(orderId) {
    const panel = document.getElementById('tracking-' + orderId);
    const card = document.getElementById('order-card-' + orderId);
    if (!panel || !card) return;

    const isOpen = panel.classList.contains('is-open');

    if (isOpen) {
        panel.classList.remove('is-open');
        card.classList.remove('is-open');
    } else {
        panel.classList.add('is-open');
        card.classList.add('is-open');
    }
}