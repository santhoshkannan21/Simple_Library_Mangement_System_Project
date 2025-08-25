import { useEffect, useState } from "react";
import { Link } from "react-router-dom";

function BookList() {
  const [books, setBooks] = useState([]);

  useEffect(() => {
    fetch("/api/books")
      .then(res => res.json())
      .then(data => {
        const sorted = data.sort((a, b) => a.id - b.id);
        setBooks(sorted);
      })
      .catch(err => console.error("FETCH ERROR:", err));
  }, []);

  const deleteBook = (id) => {
    fetch(`/api/books/${id}`, { method: "DELETE" })
      .then(() => setBooks(books.filter(book => book.id !== id)));
  };

  return (

    <div>
        <h1>LIBRARY MANAGEMENT SYSTEM</h1>
      <h2>📚 Book List</h2>
      <Link to="/add">➕ Add New Book</Link>
      <table border="1">
        <thead>
          <tr><th>ID</th><th>Name</th><th>Author</th><th>Actions</th></tr>
        </thead>
        <tbody>
          {books.map(book => (
            <tr key={book.id}>
              <td>{book.id}</td>
              <td>{book.bookName}</td>
              <td>{book.bookAuthor}</td>
              <td>
                <Link to={`/edit/${book.id}`}>Edit</Link> |{" "}
                <button onClick={() => deleteBook(book.id)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default BookList;
