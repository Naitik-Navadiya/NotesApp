getAllNotes();
const createEditBtn = document.getElementById("create-note-btn");
let editingId = null;
createEditBtn.addEventListener("click", event => {
    if (editingId == null){
        createNewNote();
    } else {
        updateNote();
    }
});
function createNote(title, description, id){
    const article = document.createElement("article");
    article.classList.add("note-card");
    article.dataset.id = id;
    const h3 = document.createElement("h3");
    h3.classList.add("note-card-title");
    h3.textContent = title;
    const p = document.createElement("p");
    p.classList.add("note-card-description");
    p.textContent = description;
    const div = document.createElement("div");
    div.classList.add("note-card-actions");
    const editBtn = document.createElement("button");
    editBtn.classList.add("action-btn", "edit-btn");
    editBtn.textContent = "Edit";
    editBtn.addEventListener("click", (event) => {
       editNote(event.target);
    });
    const deleteBtn = document.createElement("button");
    deleteBtn.classList.add("action-btn", "delete-btn");
    deleteBtn.textContent = "Delete";
    deleteBtn.addEventListener("click", (event) => {
        deleteNote(event.target);
    });

    const notesGrid = document.getElementById("notesGridContainer");

    notesGrid.appendChild(article);
    article.appendChild(h3);
    article.appendChild(p);
    article.appendChild(div);
    div.appendChild(editBtn);
    div.appendChild(deleteBtn);
}

async function getAllNotes(){
    try{
        let response = await fetch("http://localhost:8080/notes");
        const data = await response.json();
        for (let i = 0; i < data.length; i++) {
            createNote(data[i].title, data[i].description, data[i].id);
        }
    }
    catch (error){
        alert("Something went wrong.")
    }
}

async function createNewNote(){
    try{
        let noteTitle = document.getElementById("noteTitle").value;
        let noteDescription = document.getElementById("noteDescription").value;
        const response = await fetch("http://localhost:8080/createNote", {
            method : "POST",
            headers: {
                "Content-Type" : "application/json",
            },
            body: JSON.stringify({title : noteTitle, description : noteDescription}),
        });
        if(!response.ok){
            throw new Error("Error");
        }

        const data = await response.json();
        createNote(data.title,data.description, data.id);
        noteTitle = "";
        noteDescription = "";


    } catch (error){
        alert("Title or Description cannot be empty!");
    }
}

async function deleteNote(target){
    try{
        let noteContainer = target.closest('.note-card');
        const response = await fetch(`http://localhost:8080/deleteNote/${noteContainer.dataset.id}`, {
            method : "DELETE",
            headers: {
                "Content-Type" : "application/json",
            }
        });
        if (!response.ok){
            throw new Error();
        }

        noteContainer.remove();
    } catch (error){
        alert("Failed to delete note!")
    }
}
async function editNote(target){
    let article = target.closest('.note-card');
    editingId = article.dataset.id;
    let noteTitle = document.getElementById("noteTitle");
    let noteDescription = document.getElementById("noteDescription");
    noteTitle.value = article.querySelector('.note-card-title').textContent;
    noteDescription.value = article.querySelector('.note-card-description').textContent;
    let editBtn = document.getElementById("create-note-btn");
    editBtn.textContent = "✏️ Edit"
}


async function updateNote(){
    try {
        let title = document.getElementById("noteTitle").value;
        let description = document.getElementById("noteDescription").value;
        const request = await fetch(`http://localhost:8080/updateNote/${editingId}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({title: title, description: description}),
        });
        if (!request.ok){
            throw new Error();
        }

        window.location.reload();
        editingId = null;
    } catch (error) {
        console.error(error);
        alert("Something went wrong");
    }


}