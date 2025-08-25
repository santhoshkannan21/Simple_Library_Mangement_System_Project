import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import BookList from "./BookList";
import AddBook from "./AddBook";
import EditBook from "./EditBook";
import './App.css';

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<BookList />} />
        <Route path="/add" element={<AddBook />} />
        <Route path="/edit/:id" element={<EditBook />} />
      </Routes>
    </Router>
  );
}

export default App;
