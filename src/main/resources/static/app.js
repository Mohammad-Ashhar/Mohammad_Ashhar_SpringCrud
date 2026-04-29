const API = "/students";

const els = {
  form: document.getElementById("studentForm"),
  id: document.getElementById("studentId"),
  name: document.getElementById("name"),
  email: document.getElementById("email"),
  course: document.getElementById("course"),
  submitBtn: document.getElementById("submitBtn"),
  cancelBtn: document.getElementById("cancelBtn"),
  refreshBtn: document.getElementById("refreshBtn"),
  formTitle: document.getElementById("formTitle"),
  body: document.getElementById("studentsBody"),
  totalCount: document.getElementById("totalCount"),
  toast: document.getElementById("toast"),
  searchBox: document.getElementById("searchBox"),
  recentStudents: document.getElementById("recentStudents"),
  quickTotal: document.getElementById("quickTotal"),
  quickCourses: document.getElementById("quickCourses"),
  resultsCount: document.getElementById("resultsCount"),
};

let editingId = null;
let allStudents = [];
let currentFilter = "all";
let currentSort = "all";

async function apiRequest(method, url, body) {
  const opts = { method, headers: { "Content-Type": "application/json" } };
  if (body !== undefined) opts.body = JSON.stringify(body);
  const res = await fetch(url, opts);
  if (res.status === 204) return null;
  const text = await res.text();
  const data = text ? JSON.parse(text) : null;
  if (!res.ok) {
    const err = new Error((data && data.message) || `HTTP ${res.status}`);
    err.status = res.status;
    err.details = data && data.details;
    throw err;
  }
  return data;
}

const fetchAll    = ()              => apiRequest("GET",    API);
const createOne   = (s)             => apiRequest("POST",   API, s);
const updateOne   = (id, s)         => apiRequest("PUT",    `${API}/${id}`, s);
const deleteOne   = (id)            => apiRequest("DELETE", `${API}/${id}`);

function showToast(msg, type = "success") {
  els.toast.textContent = msg;
  els.toast.className = `toast ${type}`;
  els.toast.hidden = false;
  clearTimeout(showToast._t);
  showToast._t = setTimeout(() => (els.toast.hidden = true), 2500);
}

function clearFieldErrors() {
  document.querySelectorAll(".error").forEach((e) => (e.textContent = ""));
  document.querySelectorAll(".field input").forEach((i) => i.classList.remove("invalid"));
}

function showFieldErrors(details) {
  if (!details) return;
  for (const [field, msg] of Object.entries(details)) {
    const errEl = document.querySelector(`.error[data-error-for="${field}"]`);
    const input = document.getElementById(field);
    if (errEl) errEl.textContent = msg;
    if (input) input.classList.add("invalid");
  }
}

function escapeHtml(str) {
  return String(str ?? "").replace(/[&<>"']/g, (c) => (
    { "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;" }[c]
  ));
}

function getUniqueCourses(students) {
  return new Set(students.map(s => s.course)).size;
}

function updateQuickStats(students) {
  els.quickTotal.textContent = students.length;
  els.quickCourses.textContent = getUniqueCourses(students);
}

function updateRecentStudents(students) {
  const recent = students.slice().reverse().slice(0, 5);
  if (recent.length === 0) {
    els.recentStudents.innerHTML = `<p class="empty-text">No recent students</p>`;
    return;
  }
  els.recentStudents.innerHTML = recent.map(s => `
    <div class="recent-item" data-id="${s.id}">
      <div class="recent-item-name">${escapeHtml(s.name)}</div>
      <div class="recent-item-course">${escapeHtml(s.course)}</div>
    </div>
  `).join("");
}

function filterAndSortStudents(students) {
  let filtered = students;
  
  // Apply search filter
  const searchTerm = els.searchBox.value.toLowerCase().trim();
  if (searchTerm) {
    filtered = filtered.filter(s => 
      s.name.toLowerCase().includes(searchTerm) ||
      s.email.toLowerCase().includes(searchTerm) ||
      s.course.toLowerCase().includes(searchTerm)
    );
  }
  
  // Apply sorting
  if (currentSort === "name") {
    filtered = filtered.slice().sort((a, b) => a.name.localeCompare(b.name));
  } else if (currentSort === "course") {
    filtered = filtered.slice().sort((a, b) => a.course.localeCompare(b.course));
  }
  
  return filtered;
}

function renderStudents(students) {
  allStudents = students;
  els.totalCount.textContent = students.length;
  updateQuickStats(students);
  updateRecentStudents(students);
  applyFiltersAndRender();
}

function applyFiltersAndRender() {
  const filtered = filterAndSortStudents(allStudents);
  els.resultsCount.textContent = filtered.length === 1 
    ? "1 student shown" 
    : `${filtered.length} students shown`;

  if (filtered.length === 0) {
    els.body.innerHTML = `<tr><td colspan="5" class="empty">${
      els.searchBox.value ? "No results found." : "No students yet — add your first one using the form on the left."
    }</td></tr>`;
    return;
  }

  els.body.innerHTML = filtered
    .map(
      (s) => `
      <tr data-id="${s.id}">
        <td><span class="id-pill">#${s.id}</span></td>
        <td>${escapeHtml(s.name)}</td>
        <td>${escapeHtml(s.email)}</td>
        <td>${escapeHtml(s.course)}</td>
        <td>
          <div class="row-actions">
            <button class="btn btn-sm btn-edit" data-action="edit" data-id="${s.id}">Edit</button>
            <button class="btn btn-sm btn-danger" data-action="delete" data-id="${s.id}">Delete</button>
          </div>
        </td>
      </tr>`
    )
    .join("");
}

async function loadStudents() {
  try {
    const students = await fetchAll();
    renderStudents(students);
  } catch (err) {
    showToast(err.message, "error");
    els.body.innerHTML = `<tr><td colspan="5" class="empty">Failed to load students.</td></tr>`;
  }
}

function setEditMode(student) {
  editingId = student.id;
  els.id.value = student.id;
  els.name.value = student.name;
  els.email.value = student.email;
  els.course.value = student.course;
  els.formTitle.textContent = `Edit Student #${student.id}`;
  els.submitBtn.textContent = "Save Changes";
  els.cancelBtn.hidden = false;
  els.name.focus();
  window.scrollTo({ top: 0, behavior: "smooth" });
}

function resetForm() {
  editingId = null;
  els.form.reset();
  els.id.value = "";
  els.formTitle.textContent = "Add New Student";
  els.submitBtn.textContent = "Create Student";
  els.cancelBtn.hidden = true;
  clearFieldErrors();
}

els.form.addEventListener("submit", async (e) => {
  e.preventDefault();
  clearFieldErrors();

  const payload = {
    name: els.name.value.trim(),
    email: els.email.value.trim(),
    course: els.course.value.trim(),
  };

  try {
    if (editingId) {
      await updateOne(editingId, payload);
      showToast(`Updated student #${editingId}`);
    } else {
      const created = await createOne(payload);
      showToast(`Created student #${created.id}`);
    }
    resetForm();
    await loadStudents();
  } catch (err) {
    if (err.status === 400 && err.details) {
      showFieldErrors(err.details);
      showToast("Please fix the highlighted fields.", "error");
    } else {
      showToast(err.message, "error");
    }
  }
});

els.cancelBtn.addEventListener("click", resetForm);
els.refreshBtn.addEventListener("click", loadStudents);

// Search box event
els.searchBox.addEventListener("input", applyFiltersAndRender);

// Filter button events
document.querySelectorAll(".filter-btn").forEach(btn => {
  btn.addEventListener("click", (e) => {
    document.querySelectorAll(".filter-btn").forEach(b => b.classList.remove("active"));
    e.target.classList.add("active");
    currentSort = e.target.dataset.filter;
    applyFiltersAndRender();
  });
});

// Recent students click
els.body.addEventListener("click", async (e) => {
  const btn = e.target.closest("button[data-action]");
  if (!btn) return;
  const id = Number(btn.dataset.id);
  const action = btn.dataset.action;

  if (action === "edit") {
    const row = btn.closest("tr");
    const cells = row.querySelectorAll("td");
    setEditMode({
      id,
      name: cells[1].textContent,
      email: cells[2].textContent,
      course: cells[3].textContent,
    });
  } else if (action === "delete") {
    if (!confirm(`Delete student #${id}? This cannot be undone.`)) return;
    try {
      await deleteOne(id);
      showToast(`Deleted student #${id}`);
      if (editingId === id) resetForm();
      await loadStudents();
    } catch (err) {
      showToast(err.message, "error");
    }
  }
});

// Recent items click
document.addEventListener("click", (e) => {
  const recentItem = e.target.closest(".recent-item");
  if (!recentItem) return;
  const id = Number(recentItem.dataset.id);
  const student = allStudents.find(s => s.id === id);
  if (student) {
    setEditMode(student);
  }
});

loadStudents();
