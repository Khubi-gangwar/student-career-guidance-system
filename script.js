const educationType = document.getElementById("educationType");
const classSection = document.getElementById("classSection");
const graduateSection = document.getElementById("graduateSection");

educationType.addEventListener("change", function () {

    if (this.value === "class") {
        classSection.style.display = "block";
        graduateSection.style.display = "none";
    }
    else if (this.value === "graduate") {
        graduateSection.style.display = "block";
        classSection.style.display = "none";
    }
    else {
        classSection.style.display = "none";
        graduateSection.style.display = "none";
    }

});

document.getElementById("careerBtn").addEventListener("click", function () {

    const educationType = document.getElementById("educationType").value;
    const stream = document.getElementById("stream").value;
    const course = document.getElementById("course").value;

    fetch("http://localhost:8080/api/suggest", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            educationType: educationType,
            stream: stream,
            course: course
        })
    })
    .then(res => res.text())
    .then(data => {
        document.getElementById("careerResult").innerText = "👉 " + data;
    })
    .catch(() => {
        document.getElementById("careerResult").innerText = "Backend connection error";
    });

});