import { useState } from "react";
import { useNavigate } from "react-router-dom";

function AddBook() {
  const [bookName, setBookName] = useState("");
  const [bookAuthor, setBookAuthor] = useState("");
  const navigate = useNavigate();

  const handleSubmit = (e) => {
    e.preventDefault();
    fetch("/api/books", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ bookName, bookAuthor }),
    }).then(() => navigate("/"));
  };

  return (
    <div>
      <h2>➕ Add Book</h2>
      <form onSubmit={handleSubmit}>
        Book Name: <input value={bookName} onChange={e => setBookName(e.target.value)} required /><br /><br />
        Author: <input value={bookAuthor} onChange={e => setBookAuthor(e.target.value)} required /><br /><br />
        <button type="submit">Save</button>
      </form>
      <br />
      <button onClick={() => navigate("/")}>⬅ Back to List</button>
    </div>
  );
}

export default AddBook;
