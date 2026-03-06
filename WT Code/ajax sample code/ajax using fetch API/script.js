function loadData() {
  fetch('user.json')
    .then(response => {
      if (!response.ok) {
        throw new Error("Network response was not ok");
      }
      return response.json();
    })
    .then(data => {
      document.getElementById('output').innerText =
        `Name: ${data.name}, Age: ${data.age}, City: ${data.city}`;
    })
    .catch(error => {
      document.getElementById('output').innerText = "Error loading data";
      console.error('Error:', error);
    });
}
