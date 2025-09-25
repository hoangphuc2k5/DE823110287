package bai7.Controller;

import bai7.entity.*;
import bai7.service.CategoryService;
import bai7.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/videos")
public class VideoController {

    @Autowired
    private VideoService videoService;

    @Autowired
    private CategoryService categoryService;

    // Danh sách
    @GetMapping
    public String list(@RequestParam(value = "page", defaultValue = "0") int page,
                       @RequestParam(value = "size", defaultValue = "6") int size,
                       Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Video> videoPage = videoService.findAll(pageable);

        model.addAttribute("title", "Quản lý Video");
        model.addAttribute("videos", videoPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", videoPage.getTotalPages());
        model.addAttribute("totalElements", videoPage.getTotalElements());
        model.addAttribute("size", size);
        return "admin/videos/listvideos";
    }

    // Form thêm
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("title", "Thêm Video");
        model.addAttribute("video", new Video());
        model.addAttribute("categories", categoryService.findAll());
        return "admin/videos/addvideos";
    }

    // Lưu hoặc cập nhật
    @PostMapping("/saveOrUpdate")
    public String saveOrUpdate(@ModelAttribute Video video, 
                              @RequestParam(value = "categoryId", required = false) Integer categoryId,
                              RedirectAttributes redirect) {
        if (categoryId != null) {
            Category category = categoryService.findById(categoryId).orElse(null);
            video.setCategory(category);
        }
        if (video.getViews() == null) video.setViews(0);
        if (video.getActive() == null) video.setActive(true);
        videoService.save(video);
        redirect.addFlashAttribute("message", "Video saved successfully!");
        return "redirect:/admin/videos";
    }

    // Sửa
    @GetMapping("/edit/{videoId}")
    public String edit(@PathVariable("videoId") String videoId, Model model) {
        Video video = videoService.findById(videoId).orElse(new Video());
        model.addAttribute("title", "Sửa Video");
        model.addAttribute("video", video);
        model.addAttribute("categories", categoryService.findAll());
        return "admin/videos/addvideos";
    }

    // Form chỉnh sửa
    @GetMapping("/edit")
    public String edit(@RequestParam(value = "id", required = false) String id, Model model) {
        model.addAttribute("title", "Chỉnh sửa Video");
        if (id != null) {
            Video video = videoService.findById(id).orElse(new Video());
            model.addAttribute("video", video);
        } else {
            model.addAttribute("video", new Video());
        }
        model.addAttribute("categories", categoryService.findAll());
        return "admin/videos/edit";
    }

    // Fallback for /edit with no ID
    @GetMapping("/edit")
    public String editNoId(RedirectAttributes redirect) {
        redirect.addFlashAttribute("message", "No video selected for editing.");
        return "redirect:/admin/videos";
    }

    // Fallback for POST /edit with no ID
    @PostMapping("/edit")
    public String editNoIdPost(RedirectAttributes redirect) {
        redirect.addFlashAttribute("message", "No video selected for editing.");
        return "redirect:/admin/videos";
    }

    // Xóa
    @GetMapping("/delete/{videoId}")
    public String delete(@PathVariable("videoId") String videoId, RedirectAttributes redirect) {
        videoService.deleteById(videoId);
        redirect.addFlashAttribute("message", "Video deleted successfully!");
        return "redirect:/admin/videos";
    }

    // Tìm kiếm
    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, 
                        @RequestParam(value = "type", defaultValue = "title") String type,
                        @RequestParam(value = "categoryId", required = false) Integer categoryId,
                        @RequestParam(value = "page", defaultValue = "0") int page,
                        @RequestParam(value = "size", defaultValue = "6") int size,
                        Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Video> videoPage;
        model.addAttribute("title", "Kết quả tìm kiếm Video");
        model.addAttribute("keyword", keyword);
        model.addAttribute("searchType", type);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("selectedCategoryId", categoryId);
        switch (type.toLowerCase()) {
            case "title":
                videoPage = videoService.findByTitleContaining(keyword, pageable);
                break;
            case "description":
                videoPage = videoService.findByDescriptionContaining(keyword, pageable);
                break;
            case "category":
                if (categoryId != null) {
                    videoPage = videoService.findByCategoryId(categoryId, pageable);
                } else {
                    videoPage = videoService.findAll(pageable);
                }
                break;
            default:
                videoPage = videoService.findByTitleContaining(keyword, pageable);
                break;
        }
        model.addAttribute("videos", videoPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", videoPage.getTotalPages());
        model.addAttribute("totalElements", videoPage.getTotalElements());
        model.addAttribute("size", size);
        return "admin/videos/listvideos";
    }
}