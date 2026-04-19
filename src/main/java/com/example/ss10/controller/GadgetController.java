package com.example.ss10.controller;

import com.example.ss10.model.Gadget;
import com.example.ss10.service.GadgetService;
import com.example.ss10.validator.GadgetFormValidator;
import com.example.ss10.web.form.GadgetForm;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/gadgets")
public class GadgetController {
    private final GadgetService gadgetService;
    private final GadgetFormValidator gadgetFormValidator;

    public GadgetController(GadgetService gadgetService, GadgetFormValidator gadgetFormValidator) {
        this.gadgetService = gadgetService;
        this.gadgetFormValidator = gadgetFormValidator;
    }

    @InitBinder("gadgetForm")
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(String.class, new StringTrimmerEditor(true));
        binder.addValidators(gadgetFormValidator);
    }

    @GetMapping
    public String showList(Model model) {
        model.addAttribute("gadgets", gadgetService.findAll());
        return "gadgets/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        prepareForm(model, new GadgetForm(), "/gadgets/create", "Thêm thiết bị", "Lưu thiết bị");
        return "gadgets/form";
    }

    @PostMapping("/create")
    public String createGadget(@Validated @ModelAttribute("gadgetForm") GadgetForm gadgetForm,
                               BindingResult bindingResult,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            prepareForm(model, gadgetForm, "/gadgets/create", "Thêm thiết bị", "Lưu thiết bị");
            return "gadgets/form";
        }

        gadgetService.create(gadgetForm);
        redirectAttributes.addFlashAttribute("message", "Thêm thiết bị thành công.");
        return "redirect:/gadgets";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Gadget gadget = gadgetService.findById(id);
            prepareForm(model, GadgetForm.fromGadget(gadget), "/gadgets/" + id + "/edit", "Cập nhật thiết bị", "Lưu thay đổi");
            return "gadgets/form";
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("errorMessage", exception.getMessage());
            return "redirect:/gadgets";
        }
    }

    @PostMapping("/{id}/edit")
    public String updateGadget(@PathVariable Long id,
                               @Validated @ModelAttribute("gadgetForm") GadgetForm gadgetForm,
                               BindingResult bindingResult,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        gadgetForm.setId(id);
        if (bindingResult.hasErrors()) {
            prepareForm(model, gadgetForm, "/gadgets/" + id + "/edit", "Cập nhật thiết bị", "Lưu thay đổi");
            return "gadgets/form";
        }

        try {
            gadgetService.update(id, gadgetForm);
            redirectAttributes.addFlashAttribute("message", "Cập nhật thiết bị thành công.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("errorMessage", exception.getMessage());
        }
        return "redirect:/gadgets";
    }

    @PostMapping("/{id}/delete")
    public String deleteGadget(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            gadgetService.deleteById(id);
            redirectAttributes.addFlashAttribute("message", "Xóa thiết bị thành công.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("errorMessage", exception.getMessage());
        }
        return "redirect:/gadgets";
    }

    private void prepareForm(Model model, GadgetForm gadgetForm, String formAction, String pageTitle, String submitLabel) {
        model.addAttribute("gadgetForm", gadgetForm);
        model.addAttribute("formAction", formAction);
        model.addAttribute("pageTitle", pageTitle);
        model.addAttribute("submitLabel", submitLabel);
    }
}
