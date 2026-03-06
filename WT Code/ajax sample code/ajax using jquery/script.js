$(document).ready(function() {
  $('#loadBtn').click(function() {
    $.getJSON('user.json', function(data) {
      $('#output').text(`Name: ${data.name}, Age: ${data.age}, City: ${data.city}`);
    }).fail(function() {
      $('#output').text('Error loading data');
    });
  });
});
