package truong.com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

import truong.com.dto.SinhVienForm;
import truong.com.entity.CongViec;
import truong.com.entity.SinhVien;
import truong.com.entity.TotNghiep;
import truong.com.entity.TotNghiepId;

import truong.com.repository.CongViecRepository;
import truong.com.repository.NganhRepository;
import truong.com.repository.SinhVienRepository;
import truong.com.repository.TotNghiepRepository;
import truong.com.repository.TruongRepository;

import truong.com.service.SinhVienService;

@Controller
public class SinhVienController {

    @Autowired
    private SinhVienRepository sinhVienRepository;

    @Autowired
    private TruongRepository truongRepository;

    @Autowired
    private NganhRepository nganhRepository;

    @Autowired
    private TotNghiepRepository totNghiepRepository;

    @Autowired
    private CongViecRepository congViecRepository;

    @Autowired
    private SinhVienService sinhVienService;

    // ====================== FORM ======================
    @GetMapping("/form")
    public String showForm(Model model) {

        model.addAttribute("sinhVienForm", new SinhVienForm());

        model.addAttribute("dsTruong",
                truongRepository.findAll());

        model.addAttribute("dsNganh",
                nganhRepository.findAll());

        return "form";
    }

    // ====================== SAVE ======================
    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("sinhVienForm") SinhVienForm form,
            BindingResult result,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (result.hasErrors()) {

            model.addAttribute("dsTruong",
                    truongRepository.findAll());

            model.addAttribute("dsNganh",
                    nganhRepository.findAll());

            return "form";
        }

        // ====================== 1. LƯU SINH VIÊN ======================

        SinhVien sv = sinhVienRepository
                .findById(form.getSoCMND())
                .orElse(new SinhVien());

        sv.setSoCMND(form.getSoCMND());
        sv.setHoTen(form.getHoTen());
        sv.setEmail(form.getEmail());
        sv.setSoDT(form.getSoDT());
        sv.setDiaChi(form.getDiaChi());

        sinhVienRepository.save(sv);

        // ====================== 2. LƯU TỐT NGHIỆP ======================

        TotNghiepId id = new TotNghiepId(
                form.getSoCMND(),
                form.getMaTruong(),
                form.getMaNganh());

        TotNghiep tn = totNghiepRepository
                .findById(id)
                .orElse(new TotNghiep());

        tn.setSinhVien(form.getSoCMND());
        tn.setTruong(form.getMaTruong());
        tn.setNganh(form.getMaNganh());

        tn.setHeTN(form.getHeTN());
        tn.setNgayTN(form.getNgayTN());
        tn.setLoaiTN(form.getLoaiTN());

        totNghiepRepository.save(tn);

        // ====================== 3. LƯU CÔNG VIỆC ======================

        if (form.getNgayVaoCongTy() != null
                && form.getTenCongTy() != null
                && !form.getTenCongTy().trim().isEmpty()) {

            CongViec cv = new CongViec();

            cv.setSoCMND(form.getSoCMND());
            cv.setNgayVaoCongTy(form.getNgayVaoCongTy());

            cv.setMaNganh(form.getMaNganhCongViec());
            cv.setTenCongViec(form.getTenCongViec());
            cv.setTenCongTy(form.getTenCongTy());
            cv.setDiaChiCongTy(form.getDiaChiCongTy());

            cv.setThoiGianLamViec(
                    form.getThoiGianLamViec());

            congViecRepository.save(cv);
        }

        redirectAttributes.addFlashAttribute(
                "success",
                "Lưu thông tin sinh viên thành công!"
        );

        return "redirect:/form";
    }

    // ====================== SEARCH BASIC ======================

    @GetMapping("/search-basic")
    public String searchBasic(
            @RequestParam(required = false) String keyword,
            Model model) {

        List<SinhVien> list =
                sinhVienService.searchSinhVienBasic(keyword);

        model.addAttribute("dsSinhVien", list);

        model.addAttribute("keyword", keyword);

        return "search-basic";
    }

    // ====================== SEARCH TOT NGHIEP ======================

    @GetMapping("/search-totnghiep")
    public String searchTotNghiep(
            @RequestParam(required = false) String keyword,
            Model model) {

        List<Object[]> list =
                sinhVienService.searchTotNghiepVaCongViec(keyword);

        model.addAttribute("dsKetQua", list);

        model.addAttribute("keyword", keyword);

        return "search-totnghiep";
    }
}