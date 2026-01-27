package bd.edu.seu.lms.controller;

import bd.edu.seu.lms.model.Member;
import bd.edu.seu.lms.model.Role;
import bd.edu.seu.lms.model.User;
import bd.edu.seu.lms.service.MailService;
import bd.edu.seu.lms.service.MemberService;
import bd.edu.seu.lms.service.MemberService;
import bd.edu.seu.lms.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class MemberController {
    private final MemberService memberService;
    private final UserService userService;
    private final MailService mailService;

    public MemberController(MemberService memberService, UserService userService, MailService mailService) {
        this.memberService = memberService;
        this.userService = userService;
        this.mailService = mailService;
    }

    @GetMapping("/members")
    public String getMember(Model model){
        List<Member> membersList = memberService.findAllMember();
        model.addAttribute("memberList", membersList);
        model.addAttribute("members", new Member());
        return "member";
    }

    @PostMapping("/members")
    public String submitMembers(Member members,Model model) {
        Optional<Member> clientOptional = memberService.findByEmail(members.getEmail());
        if (clientOptional.isPresent()) {
            model.addAttribute("emailError", "Email already exists.");
            model.addAttribute("memberList", memberService.findAllMember());
            model.addAttribute("members", members);
            return "member";
        }
        if (!members.getMobile().startsWith("01")||members.getMobile().chars().count()!=11) {
            model.addAttribute("error", "Invalid Phone Number");
            return "member";
        }

        String generatedPassword = generateRandomPassword();
        members.setPassword(generatedPassword);

        List<String> roleList = new ArrayList<>();
        roleList.add(Role.ROLE_MEMBER.toString());
        members.setRole(roleList);

        User user = User.fromMemberUser(members);
        userService.createUser(user);
        memberService.createMember(members);

        mailService.sendPasswordToMember(members.getEmail(), members.getName(), generatedPassword);

        return "redirect:/members";
    }


    @PostMapping("/updateMember/{id}")
    public String updateMember(@PathVariable String id, @ModelAttribute("Member")  Member Member, BindingResult result) {
        if (result.hasErrors()) {
            return "member";
        }
        memberService.update(Member,id);
        return "redirect:/Members";
    }

    @GetMapping("/editMember/{id}")
    public String editMemberForm(@PathVariable("id") String id, Model model) {
        Member member = memberService.findMemberById(id);
        model.addAttribute("Members", member);
        model.addAttribute("MemberList",memberService.findAllMember());
        model.addAttribute("showUpdateModal", true);
        return "member";
    }

    @PostMapping("/deleteMember/{id}")
    public String deleteMember(@PathVariable String id) {
        memberService.deleteMemberById(id);
        return "redirect:/members";
    }

    private String generateRandomPassword() {
        int length = 8;
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int idx = (int) (Math.random() * chars.length());
            sb.append(chars.charAt(idx));
        }
        return sb.toString();
    }
}
