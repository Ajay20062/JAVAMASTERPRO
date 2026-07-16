document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('.choices button').forEach((button) => {
    button.addEventListener('click', () => {
      document.querySelectorAll('.choices button').forEach((b) => b.style.background = '#2196f3');
      button.style.background = '#2e7d32';
    });
  });

  const statusBox = document.getElementById('apiStatus');
  const adminStatus = document.getElementById('adminStatus');
  const loginForm = document.getElementById('loginForm');
  const courseForm = document.getElementById('courseForm');
  const tokenField = document.getElementById('token');
  const progressBox = document.getElementById('progressBox');
  const quizBox = document.getElementById('quizBox');
  const certificateBox = document.getElementById('certificateBox');
  const courseDetailsBox = document.getElementById('courseDetailsBox');
  const profileBox = document.getElementById('profileBox');
  const courseListBox = document.getElementById('courseListBox');

  async function loadDashboard() {
    try {
      const response = await fetch('http://localhost:8080/api/dashboard');
      const data = await response.json();
      if (statusBox) {
        statusBox.textContent = `Dashboard loaded: ${data.modulesCompleted} modules completed`;
      }
      if (progressBox) {
        const progressResponse = await fetch('http://localhost:8080/api/progress/student');
        const progressData = await progressResponse.json();
        progressBox.textContent = progressData.length ? `Progress: ${progressData[0].completedTopics}/${progressData[0].totalTopics} topics • Quiz ${progressData[0].quizScore}%` : 'No progress yet';
      }
      if (quizBox) {
        const quizResponse = await fetch('http://localhost:8080/api/quiz-results/student');
        const quizData = await quizResponse.json();
        quizBox.textContent = quizData.length ? `Latest quiz score: ${quizData[0].score}/${quizData[0].totalQuestions}` : 'No quiz results yet';
      }
      if (certificateBox) {
        const certificateResponse = await fetch('http://localhost:8080/api/certificate/student');
        const certData = await certificateResponse.json();
        certificateBox.textContent = certData.message || 'Certificate unavailable';
      }
      if (courseDetailsBox) {
        const courseResponse = await fetch('http://localhost:8080/api/courses/1');
        const courseData = await courseResponse.json();
        courseDetailsBox.textContent = `${courseData.title}: ${courseData.description}`;
      }
      if (profileBox) {
        const profileResponse = await fetch('http://localhost:8080/api/profile/student');
        const profileData = await profileResponse.json();
        profileBox.textContent = `${profileData.username} • ${profileData.track} • ${profileData.role}`;
      }
      if (courseListBox) {
        courseListBox.innerHTML = '<li>Java Full Stack Mastery</li><li>Spring Boot Advanced</li><li>Java OCP Prep</li>';
      }
    } catch (error) {
      if (statusBox) {
        statusBox.textContent = 'Backend not running yet';
      }
    }
  }

  if (loginForm) {
    loginForm.addEventListener('submit', async (event) => {
      event.preventDefault();
      const username = document.getElementById('username').value;
      const password = document.getElementById('password').value;

      const result = await fetch('http://localhost:8080/api/auth/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password })
      });

      const data = await result.json();
      if (tokenField) {
        tokenField.value = data.token || 'Login failed';
      }
      if (statusBox) {
        statusBox.textContent = data.role ? `Logged in as ${data.role}` : 'Login failed';
      }
    });
  }

  if (courseForm) {
    courseForm.addEventListener('submit', async (event) => {
      event.preventDefault();
      const title = document.getElementById('courseTitle').value;
      const description = document.getElementById('courseDescription').value;

      const result = await fetch('http://localhost:8080/api/admin/courses', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ title, description })
      });

      const data = await result.json();
      if (adminStatus) {
        adminStatus.textContent = data.message || 'Course created';
      }
    });
  }

  loadDashboard();
});
