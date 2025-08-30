function showCourses(){
    fetch("http://localhost:8080/courses")
    .then((response) =>  response.json())
    .then((courses) => {
        const dataTable = document.getElementById("courseTable")

        courses.forEach(courses => {
            const durationColor = courses.courseDurationHrs < 20 ? "red" : "black";
            var row =`<tr>
                      <td>${courses.courseId}</td>
                      <td style="color: ${durationColor};">${courses.courseDurationHrs}</td>
                      <td>${courses.courseName}</td>
                      <td>${courses.traineeName}</td>
                      </tr>
                      `
                      dataTable.innerHTML+=row;
        });
    });
    }
    function showStudents(){
    fetch("http://localhost:8080/admin/courses/studentsEnrolled")
    .then((response) =>  response.json())
    .then((courses) => {
        const dataTable = document.getElementById("studentsTable")

        courses.forEach(courses => {
            var row =`<tr>
                      <td>${student.name}</td>
                      <td>${student.email}</td>
                      <td>${student.courseEnrolled}</td>
                      </tr>
                      `
                      dataTable.innerHTML+=row;
        });
    });
    .catch(error => {
        console.error("Error loading students:", error);
        dataTable.innerHTML = `<tr><td colspan="3">Failed to load data</td></tr>`;
    });

    }
     function showLearners(){
    fetch("http://localhost:8080/public/courses/log_in")
    .then((response) =>  response.json())
    .then((visitors) => {
        const dataTable = document.getElementById("learnersTable")

        visitors.forEach(visitors => {
            var row =`<tr>
                      <td>${visitors.name}</td>
                      <td>${visitors.age}</td>
                      <td>${visitors.category}</td>
                      <td>${visitors.email}</td>
                      <td>${visitors.gender}</td>
                      <td>${visitors.mobile}</td>
                      </tr>
                      `
                      dataTable.innerHTML+=row;
        });
    });
    }
