import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";

function EditBook() {
  const { id } = useParams();
  const [book, setBook] = useState({ bookName: "", bookAuthor: "" });
  const navigate = useNavigate();

  useEffect(() => {
    fetch(`/api/books/${id}`)
      .then(res => res.json())
      .then(data => setBook(data));
  }, [id]);

  const handleSubmit = (e) => {
    e.preventDefault();
    fetch(`/api/books/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(book),
    }).then(() => navigate("/"));
  };

  return (
    <div>
      <h2>✏️ Edit Book</h2>
      <form onSubmit={handleSubmit}>
        Book Name: <input value={book.bookName} onChange={e => setBook({ ...book, bookName: e.target.value })} required /><br /><br />
        Author: <input value={book.bookAuthor} onChange={e => setBook({ ...book, bookAuthor: e.target.value })} required /><br /><br />
        <button type="submit">Update</button>
      </form>
      <br />
      <button onClick={() => navigate("/")}>⬅ Back to List</button>
    </div>
  );
}

export default EditBook;
