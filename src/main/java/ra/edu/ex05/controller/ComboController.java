package ra.edu.ex05.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import ra.edu.ex05.model.Combo;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/merchant/combo")
public class ComboController {

    private static List<Combo> comboList = new ArrayList<>();
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    @GetMapping("/add")
    public String showAddComboForm(Model model) {
        // Mock dữ liệu danh sách món ăn để hiển thị ra các checkbox trên form
        List<String> availableItems = List.of("Trà sữa trân châu", "Hồng trà", "Sữa tươi trân châu đường đen", "Gà rán", "Khoai tây chiên");
        model.addAttribute("availableItems", availableItems);
        return "combo-add-form";
    }

    @PostMapping("/add")
    public String handleAddCombo(
            @RequestParam("name") String name,
            @RequestParam("price") double price,
            @RequestParam(value = "itemList", required = false) List<String> itemList,
            @RequestParam("banner") MultipartFile file,
            Model model) {

        // Lấy lại danh sách món để fill lại form nếu có lỗi
        List<String> availableItems = List.of("Trà sữa trân châu", "Hồng trà", "Sữa tươi trân châu đường đen", "Gà rán", "Khoai tây chiên");
        model.addAttribute("availableItems", availableItems);

        // Bẫy dữ liệu: Phải chọn ít nhất 2 món
        if (itemList == null || itemList.size() < 2) {
            model.addAttribute("error", "Lỗi: Một Siêu Combo phải bao gồm ít nhất 2 món ăn.");
            return "combo-add-form";
        }

        if (file.isEmpty()) {
            model.addAttribute("error", "Lỗi: Vui lòng tải lên Banner cho Combo.");
            return "combo-add-form";
        }

        try {
            File directory = new File(UPLOAD_DIR);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String originalFilename = file.getOriginalFilename();
            String uniqueFilename = System.currentTimeMillis() + "_" + originalFilename;
            File destinationFile = new File(UPLOAD_DIR + uniqueFilename);
            file.transferTo(destinationFile);

            Combo newCombo = new Combo(name, price, itemList, uniqueFilename);
            comboList.add(newCombo);

            // In kết quả ra console dưới định dạng JSON
            System.out.println("----- DỮ LIỆU COMBO MỚI (JSON) -----");
            System.out.println("{");
            System.out.println("  \"id\": \"" + newCombo.getId() + "\",");
            System.out.println("  \"name\": \"" + newCombo.getName() + "\",");
            System.out.println("  \"price\": " + newCombo.getPrice() + ",");

            // Xử lý in mảng JSON cho chuỗi itemList
            System.out.print("  \"itemList\": [");
            for (int i = 0; i < itemList.size(); i++) {
                System.out.print("\"" + itemList.get(i) + "\"");
                if (i < itemList.size() - 1) System.out.print(", ");
            }
            System.out.println("],");

            System.out.println("  \"bannerName\": \"" + newCombo.getBannerName() + "\"");
            System.out.println("}");
            System.out.println("------------------------------------");

            model.addAttribute("message", "Thêm Siêu Combo thành công!");
            return "combo-add-form";

        } catch (IOException e) {
            model.addAttribute("error", "Lỗi ghi file: " + e.getMessage());
            return "combo-add-form";
        }
    }
}
