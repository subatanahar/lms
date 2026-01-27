package bd.edu.seu.lms.service;

import bd.edu.seu.lms.model.Member;
import bd.edu.seu.lms.repository.MemberRepository;
import bd.edu.seu.lms.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }
    public Member createMember(Member member){
        return memberRepository.save(member);
    }
    public List<Member> findAllMember(){
        return memberRepository.findAll();
    }

    public Member findMemberById(String id){
        return memberRepository.findById(id).orElse(null);
    }
    public void deleteMemberById(String id){
        memberRepository.deleteById(id);
    }
    public Optional<Member> findByEmail(String email) {
        return memberRepository.findByEmail(email);
    }

    public void update(Member updatedMember,String id){
        Member member = memberRepository.findById(id).orElse(null);
        if(member!=null){

        }
    }
}
