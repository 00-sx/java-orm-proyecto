package com.sportbemy.exe.controller;

import com.sportbemy.exe.DTO.TeamDTO;
import com.sportbemy.exe.Service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/teams")
public class TeamController {

    @Autowired
    private TeamService teamService;

    @GetMapping
    public String listTeams(@RequestParam(required = false) String name,
                            @RequestParam(required = false) Long categoryId,
                            @RequestParam(required = false) Long trainerId,
                            @RequestParam(required = false) Integer status,
                            Model model) {

        List<TeamDTO> teams = (name != null || categoryId != null || trainerId != null || status != null) ?
                teamService.findByCriteria(name, categoryId, trainerId, status) :
                teamService.listAll();

        model.addAttribute("teams", teams);
        model.addAttribute("name", name);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("trainerId", trainerId);
        model.addAttribute("status", status);
        return "teams/list";
    }

    @GetMapping("/new")
    public String newTeamForm(Model model) {
        model.addAttribute("teamDTO", new TeamDTO());
        return "teams/form";
    }

    @PostMapping
    public String saveTeam(@Valid @ModelAttribute("teamDTO") TeamDTO teamDTO,
                           BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "teams/form";
        }
        teamService.create(teamDTO);
        return "redirect:/teams";
    }

    @GetMapping("/{id}/edit")
    public String editTeamForm(@PathVariable Long id, Model model) {
        TeamDTO teamDTO = teamService.getById(id);
        model.addAttribute("teamDTO", teamDTO);
        return "teams/form";
    }

    @PostMapping("/{id}")
    public String updateTeam(@PathVariable Long id,
                             @Valid @ModelAttribute("teamDTO") TeamDTO teamDTO,
                             BindingResult result) {
        if (result.hasErrors()) {
            return "teams/form";
        }
        teamService.update(id, teamDTO);
        return "redirect:/teams";
    }

    @PostMapping("/{id}/delete")
    public String deleteTeam(@PathVariable Long id) {
        teamService.delete(id);
        return "redirect:/teams";
    }
}
