package com.knowledge.back.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.knowledge.back.common.Result;
import com.knowledge.back.entity.Role;
import com.knowledge.back.repository.RoleRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleRepository roleRepository;

    public RoleController(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @GetMapping
    public Result<PageInfo<Role>> getRoleList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Role> roles = roleRepository.findByIsdeleteIsFalse();
        PageInfo<Role> pageInfo = new PageInfo<>(roles);
        return Result.success(pageInfo);
    }

    @GetMapping("/{id}")
    public Result<Role> getRoleById(@PathVariable String id) {
        return roleRepository.findById(id)
                .map(Result::success)
                .orElse(Result.error(404, "角色不存在"));
    }

    @PostMapping
    public Result<Role> createRole(@RequestBody Role role) {
        return Result.success(roleRepository.save(role));
    }

    @PutMapping("/{id}")
    public Result<Role> updateRole(@PathVariable String id, @RequestBody Role role) {
        if (!roleRepository.existsById(id)) {
            return Result.error(404, "角色不存在");
        }
        role.setId(id);
        return Result.success(roleRepository.save(role));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteRole(@PathVariable String id) {
        if (!roleRepository.existsById(id)) {
            return Result.error(404, "角色不存在");
        }
        roleRepository.deleteById(id);
        return Result.success();
    }
}
