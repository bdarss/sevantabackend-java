package com.sevanta.backend.repository;

import com.sevanta.backend.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    // Kosong saja tidak apa-apa.
    // Anda otomatis sudah punya method seperti:
    // .findAll() -> Mengambil semua post
    // .save(post) -> Menyimpan post
    // .delete(post) -> Menghapus post
    // .findById(id) -> Mencari post berdasarkan ID
}