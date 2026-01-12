let todos = [];

function add() {
  let task = document.getElementById("taskInput");
  todos.push(task.value);
  task.value = "";
  render();
}

function render() {
  const todoContainer = document.getElementById("res");
  const newParagraph = document.createElement("p");
  newParagraph.innerText = ` ${todos.length}. ${todos[todos.length - 1]}`;
  todoContainer.appendChild(newParagraph);
}

function clearTodo() {
  todos = [];
  const todoContainer = document.getElementById("res");
  todoContainer.innerHTML = "";
}
