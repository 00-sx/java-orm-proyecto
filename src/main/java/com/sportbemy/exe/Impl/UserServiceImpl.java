package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.UserDTO;
import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Entity.Role;
import com.sportbemy.exe.Entity.Team;
import com.sportbemy.exe.Entity.Category;
import com.sportbemy.exe.Repository.UserRepository;
import com.sportbemy.exe.Repository.RoleRepository;
import com.sportbemy.exe.Repository.TeamRepository;
import com.sportbemy.exe.Repository.CategoryRepository;
import com.sportbemy.exe.Service.UserService;
import com.sportbemy.exe.spec.UserSpecification;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final TeamRepository teamRepository;
    private final CategoryRepository categoryRepository;

    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           TeamRepository teamRepository,
                           CategoryRepository categoryRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.teamRepository = teamRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<UserDTO> listAll() {
        return userRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO getById(Long id) {
        Optional<User> opt = userRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public UserDTO create(UserDTO dto) {
        User entity = toEntity(dto);
        User saved = userRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public UserDTO update(Long id, UserDTO dto) {
        Optional<User> opt = userRepository.findById(id);
        if (opt.isEmpty()) return null;

        User user = opt.get();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setDocument(dto.getDocument());
        user.setPhone(dto.getPhone());
        user.setPosition(dto.getPosition());
        user.setPlayerStatus(dto.getPlayerStatus());

        if (dto.getRoleId() != null) {
            Role role = roleRepository.findById(dto.getRoleId()).orElse(null);
            user.setRole(role);
        }
        if (dto.getTeamId() != null) {
            Team team = teamRepository.findById(dto.getTeamId()).orElse(null);
            user.setTeam(team);
        }
        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId()).orElse(null);
            user.setCategory(category);
        }

        User updated = userRepository.save(user);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }


    @Override
    public List<UserDTO> findUsersByCriteria(UserSpecification.UserSearchCriteria criteria) {
        Specification<User> spec = Specification
                .where(UserSpecification.hasName(criteria.getName()))
                .and(UserSpecification.hasEmail(criteria.getEmail()))
                .and(UserSpecification.hasRole(criteria.getRole()));

        return userRepository.findAll(spec)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public long count() {
        return userRepository.count();
    }

    @Override
    public long countByPlayerStatus(String status) {
        return userRepository.countByPlayerStatus(status);
    }

    @Override
    public long countByRole(Role role) {
        return userRepository.countByRole(role);
    }

    @Override
    public List<UserDTO> findAll() {
        return listAll();
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }


    // ------------------ Mapeos ------------------

    private UserDTO toDTO(User u) {
        if (u == null) return null;
        UserDTO dto = new UserDTO();
        dto.setId(u.getId());
        dto.setName(u.getName());
        dto.setEmail(u.getEmail());
        dto.setDocument(u.getDocument());
        dto.setPhone(u.getPhone());
        dto.setPosition(u.getPosition());
        dto.setPlayerStatus(u.getPlayerStatus());
        dto.setRoleId(u.getRole() != null ? u.getRole().getId() : null);
        dto.setTeamId(u.getTeam() != null ? u.getTeam().getId() : null);
        dto.setCategoryId(u.getCategory() != null ? u.getCategory().getId() : null);
        return dto;
    }

    private User toEntity(UserDTO dto) {
        if (dto == null) return null;
        User u = new User();
        u.setId(dto.getId());
        u.setName(dto.getName());
        u.setEmail(dto.getEmail());
        u.setDocument(dto.getDocument());
        u.setPhone(dto.getPhone());
        u.setPosition(dto.getPosition());
        u.setPlayerStatus(dto.getPlayerStatus());

        if (dto.getRoleId() != null) {
            Role role = roleRepository.findById(dto.getRoleId()).orElse(null);
            u.setRole(role);
        }
        if (dto.getTeamId() != null) {
            Team team = teamRepository.findById(dto.getTeamId()).orElse(null);
            u.setTeam(team);
        }
        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId()).orElse(null);
            u.setCategory(category);
        }
        return u;
    }
}
