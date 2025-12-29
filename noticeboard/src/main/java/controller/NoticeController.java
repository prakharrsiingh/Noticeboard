package com.noticeboard.controller;


import com.noticeboard.model.Notice;                 // ✅ FIX
import com.noticeboard.repository.NoticeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notices")
public class NoticeController {

    private final NoticeRepository noticeRepository;

    public NoticeController(NoticeRepository noticeRepository) {
        this.noticeRepository = noticeRepository;
    }

    // 👉 POST /notices
    @PostMapping
    public Notice createNotice(@RequestBody Notice notice) {
        return noticeRepository.save(notice);
    }

    // 👉 GET /notices
    @GetMapping
    public List<Notice> getAllNotices() {
        return noticeRepository.findAll();
    }

    // 👉 PUT /notices/{id}
    @PutMapping("/{id}")
    public Notice updateNotice(@PathVariable Long id,
                               @RequestBody Notice updatedNotice) {

        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found"));

        notice.setTitle(updatedNotice.getTitle());
        notice.setDescription(updatedNotice.getDescription());

        return noticeRepository.save(notice);
    }

    // 👉 DELETE /notices/{id}
    @DeleteMapping("/{id}")
    public String deleteNotice(@PathVariable Long id) {
        noticeRepository.deleteById(id);
        return "Notice deleted successfully";
    }
}
