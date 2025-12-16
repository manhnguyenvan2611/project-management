/**
 * display sidebar
 */
let menuBtn = document.querySelector('.menuBtn');
let sidebar = document.querySelector('.sidebar');

menuBtn.onclick = function() {
  sidebar.classList.toggle('display-sidebar');
}