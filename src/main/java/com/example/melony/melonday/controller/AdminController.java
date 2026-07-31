package com.example.melony.melonday.controller;

import com.example.melony.melonday.common.Result;
import com.example.melony.melonday.dto.MelonDTO;
import com.example.melony.melonday.service.MelonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final MelonService melonService;

    /**
     * 添加瓜类
     * 请求方式：POST /api/admin/melons
     * @param dto
     * @return
     */
    @PostMapping("/melons")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<?> addMelon(@Valid @RequestBody MelonDTO dto){
        melonService.save(dto);
        return Result.success("添加成功");
    }

    /**
     * 更新瓜类
     * 请求方式：PUT /api/admin/melons/{id}
     * @param id
     * @param dto
     * @return
     */
    @PutMapping("/melons/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<?> updateMelon(@PathVariable Integer id, @Valid @RequestBody MelonDTO dto){
        melonService.update(id,dto);
        return Result.success("更新成功");
    }

    /**
     * 删除瓜类
     * 请求方式：DELETE /api/admin/melons/{id}
     * @param id
     * @return
     */
    @DeleteMapping("/melons/{id}")
    @PreAuthorize("hasRole('ADMIN')")  //检验是否为管理员
    public Result<?> deleteMelon(@PathVariable Integer id){
        melonService.delete(id);
        return Result.success("删除成功");
    }
}
