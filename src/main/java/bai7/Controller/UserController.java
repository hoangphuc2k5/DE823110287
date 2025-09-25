package bai7.Controller;

import bai7.entity.*;
import bai7.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Danh sách
    @GetMapping
    public String list(@RequestParam(value = "page", defaultValue = "0") int page,
                       @RequestParam(value = "size", defaultValue = "5") int size,
                       Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<User> userPage = userService.findAll(pageable);

        model.addAttribute("title", "Quản lý User");
        model.addAttribute("users", userPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", userPage.getTotalPages());
        model.addAttribute("totalElements", userPage.getTotalElements());
        model.addAttribute("size", size);
        return "admin/users/listuser"; // -> templates/admin/users/listuser.html
    }

    // Form thêm
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("title", "Thêm User");
        model.addAttribute("user", new User());
        return "admin/users/addusers"; // -> templates/admin/users/addusers.html
    }

    // Lưu hoặc cập nhật
    @PostMapping("/saveOrUpdate")
    public String saveOrUpdate(@ModelAttribute User user, RedirectAttributes redirect) {
        // Set default values nếu null
        if (user.getAdmin() == null) user.setAdmin(false);
        if (user.getActive() == null) user.setActive(true);
        userService.save(user);
        redirect.addFlashAttribute("message", "User saved successfully!");
        return "redirect:/admin/users";
    }

    // Sửa
    @GetMapping("/edit/{username}")
    public String edit(@PathVariable("username") String username, Model model) {
        User user = userService.findById(username).orElse(new User());
        model.addAttribute("title", "Sửa User");
        model.addAttribute("user", user);
        return "admin/users/addusers"; // Dùng lại form thêm để sửa
    }

    // Xóa
    @GetMapping("/delete/{username}")
    public String delete(@PathVariable("username") String username, RedirectAttributes redirect) {
        userService.deleteById(username);
        redirect.addFlashAttribute("message", "User deleted successfully!");
        return "redirect:/admin/users";
    }

    // Tìm kiếm theo username
    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, 
                        @RequestParam(value = "type", defaultValue = "username") String type,
                        @RequestParam(value = "page", defaultValue = "0") int page,
                        @RequestParam(value = "size", defaultValue = "5") int size,
                        Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<User> userPage;
        model.addAttribute("title", "Kết quả tìm kiếm User");
        model.addAttribute("keyword", keyword);
        model.addAttribute("searchType", type);
        switch (type.toLowerCase()) {
            case "username":
                userPage = userService.findByUsernameContaining(keyword, pageable);
                break;
            case "fullname":
                userPage = userService.findByFullnameContaining(keyword, pageable);
                break;
            case "email":
                userPage = userService.findByEmailContaining(keyword, pageable);
                break;
            default:
                userPage = userService.findByUsernameContaining(keyword, pageable);
                break;
        }
        model.addAttribute("users", userPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", userPage.getTotalPages());
        model.addAttribute("totalElements", userPage.getTotalElements());
        model.addAttribute("size", size);
        return "admin/users/listuser";
    }
}