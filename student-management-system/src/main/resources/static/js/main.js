// /js/main.js

/*fetch("http://localhost:8080/performance")
  .then(res => res.json())
  .then(data => {
    const tbody = document.getElementById("reportTableBody");
    const names = [];
    const marks = [];

    data.forEach(perf => {
      const row = document.createElement("tr");
      row.innerHTML = `
        <td>${perf.studentId}</td>
        <td>${perf.name}</td>
        <td>${perf.subject}</td>
        <td>${perf.marks}</td>
      `;
      tbody.appendChild(row);

      names.push(perf.name + " (" + perf.subject + ")");
      marks.push(perf.marks);
    });

    // Chart rendering
    const ctx = document.getElementById("marksChart").getContext("2d");
    new Chart(ctx, {
      type: "bar",
      data: {
        labels: names,
        datasets: [{
          label: "Marks",
          data: marks,
          backgroundColor: "rgba(54, 162, 235, 0.6)",
          borderColor: "rgba(54, 162, 235, 1)",
          borderWidth: 1
        }]
      },
      options: {
        scales: {
          y: {
            beginAtZero: true,
            max: 100
          }
        }
      }
    });
  })
  .catch(err => console.error("Error fetching report data:", err));
*/
// Dummy student data for frontend testing
const dummyData = [
  { studentId: 101, name: "Sanchit", subject: "Math", marks: 85 },
  { studentId: 102, name: "Rohit", subject: "English", marks: 75 },
  { studentId: 103, name: "Sana", subject: "Science", marks: 92 },
];

const tbody = document.getElementById("reportTableBody");
const names = [];
const marks = [];

dummyData.forEach(perf => {
  const row = document.createElement("tr");
  row.innerHTML = `
    <td>${perf.studentId}</td>
    <td>${perf.name}</td>
    <td>${perf.subject}</td>
    <td>${perf.marks}</td>
  `;
  tbody.appendChild(row);

  names.push(perf.name + " (" + perf.subject + ")");
  marks.push(perf.marks);
});

// Render chart
const ctx = document.getElementById("marksChart").getContext("2d");
new Chart(ctx, {
  type: "bar",
  data: {
    labels: names,
    datasets: [{
      label: "Marks",
      data: marks,
      backgroundColor: "rgba(75, 192, 192, 0.6)",
      borderColor: "rgba(75, 192, 192, 1)",
      borderWidth: 1
    }]
  },
  options: {
    scales: {
      y: {
        beginAtZero: true,
        max: 100
      }
    }
  }
});
