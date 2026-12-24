package com.my.pharmacy_back.api;

import com.my.pharmacy_back.dto.MemberDto;
import com.my.pharmacy_back.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // 리엑트에 데이터를 json으로 보낼 때
// @Controller + @ResponseBody : 결합
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberApiController {
    private final MemberService memberService;

    //    1. GET : 조회	/api/members	200
    @GetMapping
    public List<MemberDto> findAll() {
        return memberService.findAll();
    }
    //    2. POST : 생성 	/api/members	201
    @PostMapping
    // 상태코드 : 201
    @ResponseStatus(HttpStatus.CREATED)
    public MemberDto create(@RequestBody MemberDto dto){
        return memberService.save(dto);
    }
    //    3. PUT : 전체수정	/api/members/1	200
    //    4. PATCH:일부수정	/api/members/1	200
    //    5. DELETE: 삭제	/api/members/1  204
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        memberService.deleteById(id);
    }

}
