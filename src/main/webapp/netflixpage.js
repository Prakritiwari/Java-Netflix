// Star rating
const stars = document.querySelectorAll('.star');
const ratingText = document.getElementById('rating-text');
let currentRating = 0;

stars.forEach(star => {
  star.addEventListener('click', () => {
    currentRating = star.getAttribute('data-value');
    stars.forEach(s => s.classList.remove('active'));
    for (let i = 0; i < currentRating; i++) {
      stars[i].classList.add('active');
    }
    ratingText.textContent = `You rated this ${currentRating} / 5`;
  });
});

// Comment system
const commentInput = document.getElementById('commentInput');
const submitComment = document.getElementById('submitComment');
const commentList = document.getElementById('commentList');

submitComment.addEventListener('click', () => {
  const text = commentInput.value.trim();
  if (text !== '') {
    const li = document.createElement('li');
    li.textContent = text;
    commentList.appendChild(li);
    commentInput.value = '';
  }
});